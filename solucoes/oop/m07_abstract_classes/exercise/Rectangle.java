package oop.m07_abstract_classes.exercise;

/** Solução do exercício 7.1 (parte 3). */
public class Rectangle extends Shape {

    private final double width;
    private final double height;

    public Rectangle(double width, double height) {
        super("Retângulo");
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Lados precisam ser positivos");
        }
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public double perimeter() {
        return 2 * (width + height);
    }
}
