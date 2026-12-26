package oop.m07_abstract_classes.exercise;

import java.util.Locale;

/**
 * Exercício 7.1 (parte 1) — Forma geométrica abstrata
 *
 * area() e perimeter() são abstratos: cada forma calcula do seu jeito.
 * describe() é concreto e igual para todas. Ele usa os métodos abstratos (template method):
 *
 *   "Círculo (área 3.14, perímetro 6.28)"
 *
 * Use String.format(Locale.ROOT, "%.2f", valor) para as duas casas com ponto.
 *
 * Teste: testes/oop/m07_abstract_classes/exercise/ShapeTest.java
 */
public abstract class Shape {

    private final String name;

    protected Shape(String name) {
        this.name = name;
    }

    public abstract double area();

    public abstract double perimeter();

    public String describe() {
        // TODO
        throw new UnsupportedOperationException("TODO: Shape.describe()");
    }

    public String getName() {
        return name;
    }

    // Deixe este método aqui se quiser usá-lo em describe().
    protected static String format(double value) {
        return String.format(Locale.ROOT, "%.2f", value);
    }
}
