package oop.m07_abstract_classes.exercise;

import java.util.List;

/**
 * Exercício 7.1 (parte 5) — Operações sobre qualquer forma
 *
 * - totalArea(shapes): soma das áreas (0 para lista vazia).
 * - largest(shapes): a forma de maior área. Lista vazia → IllegalArgumentException.
 *
 * Esta classe só conhece Shape. Nada de instanceof.
 */
public final class Shapes {

    private Shapes() {
        // classe utilitária: só métodos static, não faz sentido criar objetos
    }

    public static double totalArea(List<Shape> shapes) {
        // TODO
        throw new UnsupportedOperationException("TODO: Shapes.totalArea()");
    }

    public static Shape largest(List<Shape> shapes) {
        // TODO
        throw new UnsupportedOperationException("TODO: Shapes.largest()");
    }
}
