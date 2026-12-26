package oop.m07_abstract_classes.exercise;

/**
 * Exercício 7.1 (parte 4) — Triângulo pelos três lados
 * - algum lado <= 0 → IllegalArgumentException
 * - os lados precisam formar um triângulo: cada lado menor que a soma dos outros dois.
 *   Se não formarem → IllegalArgumentException
 * - área pela fórmula de Herão: s = perímetro / 2; área = √(s (s-a) (s-b) (s-c))
 */
public class Triangle extends Shape {

    private final double a;
    private final double b;
    private final double c;

    public Triangle(double a, double b, double c) {
        super("Triângulo");
        // TODO
        throw new UnsupportedOperationException("TODO: construtor de Triangle");
    }

    @Override
    public double area() {
        // TODO
        throw new UnsupportedOperationException("TODO: Triangle.area()");
    }

    @Override
    public double perimeter() {
        // TODO
        throw new UnsupportedOperationException("TODO: Triangle.perimeter()");
    }
}
