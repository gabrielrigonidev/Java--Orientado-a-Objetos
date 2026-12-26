package oop.m11_generics.exercise;

import java.util.List;

/** Solução do exercício 11.3. */
public final class Stats {

    private Stats() {
    }

    public static <T extends Comparable<? super T>> Pair<T, T> minMax(List<T> list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Lista não pode ser vazia");
        }
        T min = list.get(0);
        T max = list.get(0);
        for (T item : list) {
            if (item.compareTo(min) < 0) {
                min = item;
            }
            if (item.compareTo(max) > 0) {
                max = item;
            }
        }
        return new Pair<>(min, max);
    }
}
