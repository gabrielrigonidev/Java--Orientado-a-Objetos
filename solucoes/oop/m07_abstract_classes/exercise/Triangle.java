package oop.m07_abstract_classes.exercise;

/** Solução do exercício 7.1 (parte 4). */
public class Triangle extends Shape {

    private final double a;
    private final double b;
    private final double c;

    public Triangle(double a, double b, double c) {
        super("Triângulo");
        if (a <= 0 || b <= 0 || c <= 0) {
            throw new IllegalArgumentException("Lados precisam ser positivos");
        }
        if (a >= b + c || b >= a + c || c >= a + b) {
            throw new IllegalArgumentException("Esses lados não formam um triângulo");
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double area() {
        double s = perimeter() / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    @Override
    public double perimeter() {
        return a + b + c;
    }
}
