package oop.m05_inheritance.exercise;

/** Solução do exercício 5.1 (parte 2). */
public class Manager extends Employee {

    private final double bonus;

    public Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        if (bonus < 0) {
            throw new IllegalArgumentException("Bônus não pode ser negativo: " + bonus);
        }
        this.bonus = bonus;
    }

    @Override
    public double salary() {
        return super.salary() + bonus;
    }

    public double getBonus() {
        return bonus;
    }
}
