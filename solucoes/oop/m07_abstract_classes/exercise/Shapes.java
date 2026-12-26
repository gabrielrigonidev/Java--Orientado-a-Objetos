package oop.m07_abstract_classes.exercise;

import java.util.List;

/** Solução do exercício 7.1 (parte 5). */
public final class Shapes {

    private Shapes() {
    }

    public static double totalArea(List<Shape> shapes) {
        double total = 0;
        for (Shape shape : shapes) {
            total += shape.area();
        }
        return total;
    }

    public static Shape largest(List<Shape> shapes) {
        if (shapes.isEmpty()) {
            throw new IllegalArgumentException("Lista de formas vazia");
        }
        Shape largest = shapes.get(0);
        for (Shape shape : shapes) {
            if (shape.area() > largest.area()) {
                largest = shape;
            }
        }
        return largest;
    }
}
