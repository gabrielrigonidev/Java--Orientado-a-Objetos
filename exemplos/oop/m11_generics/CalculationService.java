package oop.m11_generics;

import java.util.List;

public final class CalculationService {

    private CalculationService() {
    }

    /**
     * Método genérico com tipo LIMITADO (bounded): T pode ser qualquer tipo, desde que seja Comparable<T>.
     * Sem o "extends Comparable<T>", não daria para chamar compareTo.
     */
    public static <T extends Comparable<T>> T max(List<T> list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Lista não pode ser vazia");
        }
        T max = list.get(0);
        for (T item : list) {
            if (item.compareTo(max) > 0) {
                max = item;
            }
        }
        return max;
    }
}
