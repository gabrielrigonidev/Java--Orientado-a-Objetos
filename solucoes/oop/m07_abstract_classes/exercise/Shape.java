package oop.m07_abstract_classes.exercise;

import java.util.Locale;

/** Solução do exercício 7.1 (parte 1). */
public abstract class Shape {

    private final String name;

    protected Shape(String name) {
        this.name = name;
    }

    public abstract double area();

    public abstract double perimeter();

    public String describe() {
        return name + " (área " + format(area()) + ", perímetro " + format(perimeter()) + ")";
    }

    public String getName() {
        return name;
    }

    protected static String format(double value) {
        return String.format(Locale.ROOT, "%.2f", value);
    }
}
