package lru;

class CacheEntry<V> {
    private final V value;
    private long expiryTime;
    private int frequency;

    public CacheEntry(V value, long expiryTime) {
        this.value = value;
        this.expiryTime = expiryTime;
    }

    public CacheEntry(V value, long expiryTime, int frequency) {
        this.value = value;
        this.expiryTime = expiryTime;
        this.frequency = frequency;
    }

    public int getFrequency() {
        return frequency;
    }

    public void setFrequency(int frequency) {
        this.frequency = frequency;
    }

    public V getValue() {
        return value;
    }

    public long getExpiryTime() {
        return expiryTime;
    }

    public boolean isExpired() {
        return System.currentTimeMillis() > expiryTime;
    }

    public boolean isExpired(long now) {
        return now > expiryTime;
    }

    public void updateLastAccessTime() {
        expiryTime = System.currentTimeMillis();
    }
}