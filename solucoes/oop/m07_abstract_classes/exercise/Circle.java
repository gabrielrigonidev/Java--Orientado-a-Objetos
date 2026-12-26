package oop.m07_abstract_classes.exercise;

/** Solução do exercício 7.1 (parte 2). */
public class Circle extends Shape {

    private final double radius;

    public Circle(double radius) {
        super("Círculo");
        if (radius <= 0) {
            throw new IllegalArgumentException("Raio precisa ser positivo: " + radius);
        }
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }
}
