package oop.m07_abstract_classes.exercise;

/**
 * Exercício 7.1 (parte 3) — Retângulo
 * - largura ou altura <= 0 → IllegalArgumentException
 */
public class Rectangle extends Shape {

    private final double width;
    private final double height;

    public Rectangle(double width, double height) {
        super("Retângulo");
        // TODO
        throw new UnsupportedOperationException("TODO: construtor de Rectangle");
    }

    @Override
    public double area() {
        // TODO
        throw new UnsupportedOperationException("TODO: Rectangle.area()");
    }

    @Override
    public double perimeter() {
        // TODO
        throw new UnsupportedOperationException("TODO: Rectangle.perimeter()");
    }
}
