package oop.m11_generics.exercise;

import java.util.ArrayList;
import java.util.List;

/** Solução do exercício 11.1. */
public class GenericStack<T> {

    private final List<T> items = new ArrayList<>();

    public void push(T item) {
        if (item == null) {
            throw new IllegalArgumentException("A pilha não aceita null");
        }
        items.add(item);
    }

    public T pop() {
        requireNotEmpty();
        return items.remove(items.size() - 1);
    }

    public T peek() {
        requireNotEmpty();
        return items.get(items.size() - 1);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public int size() {
        return items.size();
    }

    private void requireNotEmpty() {
        if (items.isEmpty()) {
            throw new IllegalStateException("Pilha vazia");
        }
    }
}
