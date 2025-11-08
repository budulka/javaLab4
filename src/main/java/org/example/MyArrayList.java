package org.example;

import java.util.Arrays;
import java.util.RandomAccess;

public class MyArrayList<T> implements MyList<T>, RandomAccess {
    private T[] array;
    private int size;

    public MyArrayList(int size) {
        this.array = (T[]) new Object[size];
        this.size = 0;
    }

    public void checkSize() {
        if (size >= array.length) {
            array = Arrays.copyOf(array, Math.max(array.length * 2, size + 1));
        }
    }


    @Override
    public T get(int index) {
        return array[index];
    }

    @Override
    public int size() {
        return this.size;
    }

    @Override
    public void add(T value) {
        checkSize();
        array[size++] = value;
    }

    @Override
    public void add(int index, T value) {
        if (0 >= index || index > size) {
            throw new IndexOutOfBoundsException();
        }
        size++;
        checkSize();
        for (int i = size; i > index; i--) {
            array[i] = array[i - 1];
        }
        array[index] = value;
    }

    @Override
    public void addAll(T[] value) {
        for (T o : value) {
            add(o);
        }
    }

    @Override
    public void addAll(int index, T[] value) {
        if  (0 >= index || index > size) {
            throw new IndexOutOfBoundsException();
        }
        int addedSize = value.length;
        this.size += addedSize;
        checkSize();


        for (int i = index; i < index + addedSize; i++) {
            array[i + addedSize] = array[i];
            array[i] = value[i -  index];
        }
    }

    @Override
    public T remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }
        checkSize();
        T ret =  array[index];
        for  (int i = index; i < this.size - 1; i++) {
            array[i] = array[i + 1];
        }
        array[size - 1] = null;
        this.size--;
        return ret;
    }

    @Override
    public void set(int index, T value) {
        array[index] = value;
    }

    @Override
    public int indexOf(T value) {
        for (int i = 0; i < this.size; i++) {
            if (array[i].equals(value)) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public T[] toArray() {
        Object[] ret = new Object[this.size];
        for (int i = 0; i < this.size; i++) {
            ret[i] = array[i];
        }
        return (T[])ret;
    }

    public void print() {
        for (int i = 0; i < this.size; i++) {
            System.out.print(array[i] + " ");
        }
    }





}
