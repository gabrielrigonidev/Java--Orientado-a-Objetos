package oop.m05_inheritance.exercise;

/**
 * Exercício 5.1 (parte 2) — Gerente: um funcionário com bônus fixo.
 *
 * - bonus não pode ser negativo (→ IllegalArgumentException).
 * - salary() = salário base + bônus. Use super.salary() em vez de repetir a conta.
 *
 * O super(name, baseSalary) já está escrito porque, sem ele, a classe nem compila:
 * Employee não tem construtor sem parâmetros. Apague a linha e leia o erro do compilador.
 */
public class Manager extends Employee {

    private final double bonus;

    public Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        // TODO: validar e guardar o bônus
        throw new UnsupportedOperationException("TODO: construtor de Manager");
    }

    // TODO: sobrescrever salary() com @Override

    public double getBonus() {
        return bonus;
    }
}
