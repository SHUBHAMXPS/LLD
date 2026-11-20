package lru;

import java.util.HashMap;
import java.util.Map;

class LRUCache {

    private final int capacity;
    private final Map<Integer, Node> map;

    private final Node head;
    private final Node tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();

        head = new Node(-1, -1);
        tail = new Node(-1, -1);

        head.next = tail;
        tail.prev = head;
    }

    public synchronized int get(int key) {

        Node node = map.get(key);

        if (node == null) {
            return -1;
        }

        // Move accessed node to head
        remove(node);
        addToHead(node);

        return node.value;
    }

    public synchronized void put(int key, int value) {

        if (capacity <= 0) {
            return;
        }

        Node node = map.get(key);

        // Update existing key
        if (node != null) {
            node.value = value;
            remove(node);
            addToHead(node);
            return;
        }

        // Insert new node
        Node newNode = new Node(key, value);

        map.put(key, newNode);
        addToHead(newNode);

        // Remove least recently used
        if (map.size() > capacity) {

            Node lru = tail.prev;

            remove(lru);
            map.remove(lru.key);
        }
    }

    private void remove(Node node) {

        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void addToHead(Node node) {

        node.next = head.next;
        node.prev = head;

        head.next.prev = node;
        head.next = node;
    }

    public static void main(String[] args) {

        LRUCache cache = new LRUCache(2);

        cache.put(1, 100);
        cache.put(2, 200);

        System.out.println(cache.get(1)); // 100

        cache.put(3, 300); // Evicts key 2

        System.out.println(cache.get(2)); // -1
        System.out.println(cache.get(3)); // 300
        System.out.println(cache.get(1)); // 100
    }
}
