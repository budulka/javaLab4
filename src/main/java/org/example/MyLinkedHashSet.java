package org.example;

import java.util.Iterator;

public class MyLinkedHashSet<T> implements Iterable<T> {
    static class Node<T> {
        T value;
        Node<T> next;
        Node<T> prev;
        Node<T> nextChain;
        public Node(T value) {
            this.value = value;
        }
    }

    Node<T> head;
    Node<T> tail;
    int size;
    Node<T>[] table;

    public MyLinkedHashSet(int capacity) {
        table = new Node[capacity];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public boolean add(T value) {
        int index = Math.abs(value.hashCode()) % table.length;
        if (contains(value)) {
            return false;
        }

        Node<T> newNode = new Node<T>(value);

        if (size == 0) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }

        if (table[index] == null) {
            table[index] = newNode;
        } else {
            Node<T> cur = table[index];
            while (cur.nextChain != null) {
                cur = cur.nextChain;
            }
            cur.nextChain = newNode;
        }

        size++;
        return true;
    }

    public boolean contains(Object value) {
        int index = Math.abs(value.hashCode()) % table.length;
        Node<T> cur = table[index];
        while (cur != null) {
            if (cur.value.equals(value)) {
                return true;
            }
            cur = cur.nextChain;
        }
        return false;
    }

    public boolean remove(Object value) {
        int index = Math.abs(value.hashCode()) % table.length;
        Node<T> cur = table[index];
        Node<T> prev = null;

        while (cur != null) {
            if (cur.value.equals(value)) {
                if (prev == null) {
                    table[index] = cur.nextChain;
                } else {
                    prev.nextChain = cur.nextChain;
                }

                if (cur.prev != null) {
                    cur.prev.next = cur.next;
                } else {
                    head = cur.next;
                }

                if (cur.next != null) {
                    cur.next.prev = cur.prev;
                } else {
                    tail = cur.prev;
                }

                size--;
                return true;
            }
            prev = cur;
            cur = cur.nextChain;
        }
        return false;
    }

    @Override
    public Iterator<T> iterator() {
        return new CustomIterator<T>(this);
    }

    static class CustomIterator<T> implements Iterator<T> {
        Node<T> cur;

        public CustomIterator(MyLinkedHashSet<T> set) {
            cur = set.head;
        }

        @Override
        public boolean hasNext() {
            return cur != null;
        }

        @Override
        public T next() {
            if (cur == null) {
                throw new java.util.NoSuchElementException();
            }
            T value = cur.value;
            cur = cur.next;
            return value;
        }
    }
}