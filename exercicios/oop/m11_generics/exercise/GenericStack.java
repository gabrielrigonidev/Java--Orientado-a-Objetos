package oop.m11_generics.exercise;

import java.util.ArrayList;
import java.util.List;

/**
 * Exercício 11.1 — Pilha genérica (o último que entra é o primeiro que sai)
 *
 * - push(item): empilha. null → IllegalArgumentException.
 * - pop(): desempilha e devolve o do topo. Pilha vazia → IllegalStateException.
 * - peek(): devolve o do topo sem remover. Pilha vazia → IllegalStateException.
 * - isEmpty(), size().
 *
 * Teste: testes/oop/m11_generics/exercise/GenericStackTest.java
 */
public class GenericStack<T> {

    private final List<T> items = new ArrayList<>();

    public void push(T item) {
        // TODO
        throw new UnsupportedOperationException("TODO: GenericStack.push()");
    }

    public T pop() {
        // TODO: o topo é o último elemento da lista
        throw new UnsupportedOperationException("TODO: GenericStack.pop()");
    }

    public T peek() {
        // TODO
        throw new UnsupportedOperationException("TODO: GenericStack.peek()");
    }

    public boolean isEmpty() {
        // TODO
        throw new UnsupportedOperationException("TODO: GenericStack.isEmpty()");
    }

    public int size() {
        // TODO
        throw new UnsupportedOperationException("TODO: GenericStack.size()");
    }
}
