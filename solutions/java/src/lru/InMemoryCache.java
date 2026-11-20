package lru;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

interface EvictionPolicy<K, V> {
    K evict(Map<K, CacheEntry<V>> cache);

    Map<K, CacheEntry<V>> getMap();
}

class InMemoryCache<K, V> {

    private final int maxSize;
    private final long ttlMillis;
    private final Map<K, CacheEntry<V>> cache;
    private final ScheduledExecutorService expirationExecutor;
    private final EvictionPolicy<K, V> evictionPolicy;

    private final Map<K, V> backingStore = new HashMap<>();

    public InMemoryCache(int maxSize, long ttlMillis, EvictionPolicy<K, V> evictionPolicy) {
        this.maxSize = maxSize;
        this.ttlMillis = ttlMillis;
        this.evictionPolicy = evictionPolicy;
        this.cache = evictionPolicy.getMap();
        // new LinkedHashMap<>(maxSize, 0.75f, true);
        this.expirationExecutor = Executors.newSingleThreadScheduledExecutor();
        loadCacheFromBackingStore();
        startExpirationTask();
    }

    private void loadCacheFromBackingStore() {
        synchronized (this) {
            for (Map.Entry<K, V> entry : backingStore.entrySet()) {
                if (cache.size() >= maxSize) {
                    K evictedKey = evictionPolicy.evict(cache);
                    if (evictedKey != null) {
                        cache.remove(evictedKey);
                    }
                }
                cache.put(
                        entry.getKey(),
                        new CacheEntry<>(entry.getValue(), System.currentTimeMillis() + ttlMillis));
            }
        }
    }

    public synchronized void put(K key, V value) {
        if (cache.size() >= maxSize) {
            K evictedKey = evictionPolicy.evict(cache);
            if (evictedKey != null) {
                cache.remove(evictedKey);
            }
        }
        cache.put(key, new CacheEntry<>(value, System.currentTimeMillis() + ttlMillis));
    }

    public synchronized V get(K key) {
        CacheEntry<V> entry = cache.get(key);
        if (entry != null && !entry.isExpired()) {
            entry.updateLastAccessTime();
            return entry.getValue();
        }

        // If not found in cache or expired, try backing store
        V value = backingStore.get(key);
        if (value != null) {
            put(key, value); // add into cache
        }
        return value;
    }

    public synchronized void remove(K key) {
        cache.remove(key);
    }

    public synchronized void updateBackingStore(K key, V value) {
        backingStore.put(key, value);
    }

    public synchronized void removeFromBackingStore(K key) {
        backingStore.remove(key);
    }

    private void startExpirationTask() {
        expirationExecutor.scheduleAtFixedRate(
                () -> {
                    synchronized (this) {
                        long now = System.currentTimeMillis();
                        Iterator<Map.Entry<K, CacheEntry<V>>> iterator = cache.entrySet().iterator();
                        while (iterator.hasNext()) {
                            Map.Entry<K, CacheEntry<V>> entry = iterator.next();
                            if (entry.getValue().isExpired(now)) {
                                iterator.remove();
                            }
                        }
                    }
                },
                ttlMillis,
                ttlMillis,
                TimeUnit.MILLISECONDS);
    }

    public void shutdown() {
        expirationExecutor.shutdown();
    }
}



class LRUCacheEvictionPolicy<K, V> implements EvictionPolicy<K, V> {
    @Override
    public K evict(Map<K, CacheEntry<V>> cache) {
        Iterator<K> iterator = cache.keySet().iterator();
        if (iterator.hasNext()) {
            return iterator.next();
        }
        return null;
    }

    @Override
    public Map<K, CacheEntry<V>> getMap() {
        return null;
    }
}

class ApplicationMap {
    public static void main(String[] args) throws InterruptedException {
        EvictionPolicy<String, String> policy = new LRUCacheEvictionPolicy<>();
        InMemoryCache<String, String> cache = new InMemoryCache<>(2, 5000, policy);
        cache.updateBackingStore("key1", "value1");
        cache.updateBackingStore("key4", "value4");

        cache.put("key1", "value1");
        cache.put("key2", "value2");
        cache.put("key3", "value3");
        cache.shutdown();
    }
}
