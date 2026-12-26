package oop.m05_inheritance.exercise;

import java.util.Locale;

/**
 * Exercício 5.1 (parte 1) — Funcionário (superclasse)
 *
 * Regras:
 * - Nome obrigatório (null ou em branco → IllegalArgumentException).
 * - Salário base não pode ser negativo (→ IllegalArgumentException).
 * - salary(): o salário base.
 * - describe(): "Nome - R$ 1234.50", sempre com duas casas e ponto decimal.
 *   Use String.format(Locale.ROOT, "%.2f", valor) para não depender do idioma do computador.
 *   IMPORTANTE: describe() deve chamar salary(), não ler o salário base direto.
 *   Assim, quando uma subclasse sobrescrever salary(), describe() já mostra o valor certo.
 *
 * Teste: testes/oop/m05_inheritance/exercise/EmployeeTest.java
 */
public class Employee {

    private final String name;
    private final double baseSalary;

    public Employee(String name, double baseSalary) {
        // TODO: validar e guardar
        throw new UnsupportedOperationException("TODO: construtor de Employee");
    }

    public double salary() {
        // TODO
        throw new UnsupportedOperationException("TODO: Employee.salary()");
    }

    public String describe() {
        // TODO
        throw new UnsupportedOperationException("TODO: Employee.describe()");
    }

    public String getName() {
        return name;
    }

    public double getBaseSalary() {
        return baseSalary;
    }
}
