package com.example;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class CustomArrayList<T> {
    private final List<T> internal;

    public CustomArrayList() {
        internal = new ArrayList<>();
    }

    public void add(T value) {
        internal.add(value);
    }

    public T get(int index) {
        return internal.get(index);
    }

    public void remove(int index) {
        internal.remove(index);
    }

    public void addAll(Collection<T> values) {
        internal.addAll(values);
    }

    public List<T> toList() {
        return internal;
    }
}
