package com.example;

import java.util.LinkedList;
import java.util.List;

public class CustimHashSet<T> {
    private static final int SIZE = 16;
    private final List<T>[] buckets;

    @SuppressWarnings("unchecked")
    public CustimHashSet() {
        buckets = new List[SIZE];
        for (int i = 0; i < SIZE; i++) {
            buckets[i] = new LinkedList<>();
        }
    }

    private int hash(T value) {
        return (value == null ? 0 : value.hashCode()) & (SIZE - 1);
    }

    public boolean insert(T value) {
        int index = hash(value);
        List<T> bucket = buckets[index];
        if (!bucket.contains(value)) {
            bucket.add(value);
            return true;
        }
        return false;
    }

    public boolean remove(T value) {
        int index = hash(value);
        return buckets[index].remove(value);
    }
}
