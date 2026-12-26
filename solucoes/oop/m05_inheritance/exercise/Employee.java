package oop.m05_inheritance.exercise;

import java.util.Locale;

/** Solução do exercício 5.1 (parte 1). */
public class Employee {

    private final String name;
    private final double baseSalary;

    public Employee(String name, double baseSalary) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nome é obrigatório");
        }
        if (baseSalary < 0) {
            throw new IllegalArgumentException("Salário base não pode ser negativo: " + baseSalary);
        }
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double salary() {
        return baseSalary;
    }

    public String describe() {
        return name + " - R$ " + String.format(Locale.ROOT, "%.2f", salary());
    }

    public String getName() {
        return name;
    }

    public double getBaseSalary() {
        return baseSalary;
    }
}
