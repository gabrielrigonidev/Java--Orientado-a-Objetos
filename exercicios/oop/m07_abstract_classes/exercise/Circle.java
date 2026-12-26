package oop.m07_abstract_classes.exercise;

/**
 * Exercício 7.1 (parte 2) — Círculo
 * - raio <= 0 → IllegalArgumentException
 * - área = π r², perímetro = 2 π r (use Math.PI)
 */
public class Circle extends Shape {

    private final double radius;

    public Circle(double radius) {
        super("Círculo");
        // TODO
        throw new UnsupportedOperationException("TODO: construtor de Circle");
    }

    @Override
    public double area() {
        // TODO
        throw new UnsupportedOperationException("TODO: Circle.area()");
    }

    @Override
    public double perimeter() {
        // TODO
        throw new UnsupportedOperationException("TODO: Circle.perimeter()");
    }
}
