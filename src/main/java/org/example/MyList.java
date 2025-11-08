package org.example;

public interface MyList<T> {
    void add(T e);
    void add(int index, T e);
    void addAll(T[] c);
    void addAll(int index, T[] c);
    T get(int index);
    T remove(int index);
    void set(int index, T e);
    int indexOf(T e);
    int size();
    T[] toArray();
}
