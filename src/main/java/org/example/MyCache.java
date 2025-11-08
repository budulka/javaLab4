package org.example;

import java.util.HashMap;

public class MyCache<K, V>  {

    HashMap<K, V> cache = new HashMap<>();
    MyArrayList<K> insertionOrder;
    int capacity;

    public MyCache(int capacity) {
        this.capacity = capacity;
        insertionOrder = new MyArrayList<>(capacity);
    }


    public V get(K key) {
        int index = insertionOrder.indexOf(key);
        if (index == -1) {
            return null;
        }
        K keyValue = insertionOrder.remove(index);
        insertionOrder.add(keyValue);
        return cache.get(key);
    }

    public void put(K key, V value) {
        cache.put(key, value);
        if  (insertionOrder.size() >= capacity) {
            insertionOrder.remove(0);
        }
        insertionOrder.add(key);

    }

    public void remove(K key) {
        cache.remove(key);
        int index = insertionOrder.indexOf(key);
        insertionOrder.remove(index);
    }



    public void clear() {
        cache.clear();
    }
}
