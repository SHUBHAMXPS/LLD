package lru;

import java.util.HashMap;
import java.util.Map;

class LFUCache {

    class Node {
        int key;
        int value;
        int freq;

        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
            this.freq = 1;
        }
    }

    class DoublyLinkedList {

        Node head;
        Node tail;
        int size;

        DoublyLinkedList() {
            head = new Node(-1, -1);
            tail = new Node(-1, -1);

            head.next = tail;
            tail.prev = head;
        }

        void add(Node node) {

            node.next = head.next;
            node.prev = head;

            head.next.prev = node;
            head.next = node;

            size++;
        }

        void remove(Node node) {

            node.prev.next = node.next;
            node.next.prev = node.prev;

            size--;
        }

        Node removeLRU() {

            if (size == 0) {
                return null;
            }

            Node lru = tail.prev;
            remove(lru);

            return lru;
        }

        boolean isEmpty() {
            return size == 0;
        }
    }

    private final int capacity;

    private int minFreq;

    private final Map<Integer, Node> keyMap;

    private final Map<Integer, DoublyLinkedList> freqMap;

    public LFUCache(int capacity) {

        this.capacity = capacity;

        keyMap = new HashMap<>();
        freqMap = new HashMap<>();

        minFreq = 0;
    }

    public synchronized int get(int key) {

        Node node = keyMap.get(key);

        if (node == null) {
            return -1;
        }

        updateFrequency(node);

        return node.value;
    }

    public synchronized void put(int key, int value) {

        if (capacity <= 0) {
            return;
        }

        // Update existing key
        if (keyMap.containsKey(key)) {

            Node node = keyMap.get(key);

            node.value = value;

            updateFrequency(node);

            return;
        }

        // Evict LFU node when capacity is full
        if (keyMap.size() >= capacity) {

            DoublyLinkedList list = freqMap.get(minFreq);

            Node lru = list.removeLRU();

            keyMap.remove(lru.key);
        }

        // Insert new node with frequency 1
        Node newNode = new Node(key, value);

        keyMap.put(key, newNode);

        freqMap.computeIfAbsent(
            1, k -> new DoublyLinkedList()
        ).add(newNode);

        minFreq = 1;
    }

    private void updateFrequency(Node node) {

        int oldFreq = node.freq;

        DoublyLinkedList oldList = freqMap.get(oldFreq);

        oldList.remove(node);

        // If old minimum frequency list becomes empty
        if (oldFreq == minFreq && oldList.isEmpty()) {
            minFreq++;
        }

        node.freq++;

        freqMap.computeIfAbsent(
            node.freq, k -> new DoublyLinkedList()
        ).add(node);
    }

    public static void main(String[] args) {

        LFUCache cache = new LFUCache(2);

        cache.put(1, 100);
        cache.put(2, 200);

        System.out.println(cache.get(1)); // 100

        cache.put(3, 300); // Evicts key 2

        System.out.println(cache.get(2)); // -1
        System.out.println(cache.get(3)); // 300
        System.out.println(cache.get(1)); // 100

        cache.put(4, 400); // Evicts key 3

        System.out.println(cache.get(3)); // -1
        System.out.println(cache.get(4)); // 400
        System.out.println(cache.get(1)); // 100
    }
}
