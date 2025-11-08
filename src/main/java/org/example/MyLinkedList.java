package org.example;

import java.util.LinkedList;

public class MyLinkedList<T> implements MyList<T> {
    Node<T> head;
    int length = 0;
    public MyLinkedList() {
        head = null;
    }

    @Override
    public void add(T e) {
        if (head == null) {
            this.head = new Node<T>(e);
            this.length++;
            return;
        }
        Node<T> cur = head;
        while (cur.next != null) {
            cur = cur.next;
        }
        cur.next = new Node<T>(e);
        this.length++;
    }

    @Override
    public void add(int index, T e) {
        Node<T> cur = head;
        for (int i = 0; i < index - 1; i++) {
            cur = cur.next;
            if (cur == null) {
                throw new IndexOutOfBoundsException();
            }
        }
        Node<T> newNode = new Node<T>(e);
        newNode.next = cur.next;
        cur.next = newNode;
        this.length++;
    }
    @Override
    public void addAll(T[] e) {
        Node<T> cur = head;
        while (cur.next != null) {
            cur = cur.next;
        }
        for (T o : e) {
            cur.next = new Node<>(o);
            this.length++;
            cur = cur.next;
        }
    }

    @Override
    public void addAll(int index, T[] e) {
        Node<T> tail = head;
        Node<T> prev = head;
        for (int i = 0; i < index; i++) {
            prev = tail;
            tail = tail.next;
        }
        for (T o : e) {
            prev.next = new Node<T>(o);
            prev = prev.next;
            this.length++;
        }
        prev.next = tail;
    }

    @Override
    public T get(int index) {
        Node<T> cur = head;
        for (int i = 0; i < index; i++) {
            cur = cur.next;
        }
        return cur.data;
    }

    @Override
    public T remove(int index) {
        Node<T> cur = head;
        for (int i = 0; i < index - 1; i++) {
            cur = cur.next;
        }
        T ret = cur.next.data;
        cur.next = cur.next.next;
        this.length--;
        return ret;
    }

    @Override
    public void set(int index, T e) {
        Node<T> cur = head;
        for (int i = 0; i < index; i++) {
            cur = cur.next;
        }
        cur.data = e;
    }


    @Override
    public int size() {
        return length;
    }


    @Override
    public int indexOf(T e) {
        Node<T> cur = head;
        for (int i = 0; i < length; i++) {
            if (cur.data.equals(e)) {
                return i;
            }
            cur = cur.next;
        }
        return -1;
    }

    @Override
    public T[] toArray() {
        Object[] result = new Object[length];
        Node<T> cur = head;
        for (int i = 0; i < length; i++) {
            result[i] = cur.data;
            cur = cur.next;
        }
        return (T[])result;
    }


    public void print() {
        Node<T> cur = head;
        while (cur != null) {
            System.out.print(cur.data + " ");
            cur = cur.next;
        }
    }
}


class Node<T> {
    T data;
    Node<T> next;
    public Node(T data) {
        this.data = data;
    }
}