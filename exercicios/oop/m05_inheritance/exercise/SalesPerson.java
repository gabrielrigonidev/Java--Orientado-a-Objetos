package oop.m05_inheritance.exercise;

/**
 * Exercício 5.1 (parte 3) — Vendedor: ganha comissão sobre o que vendeu.
 *
 * - commissionRate entre 0 e 1 (0.05 = 5%). Fora disso → IllegalArgumentException.
 * - registerSale(amount): soma uma venda. amount <= 0 → IllegalArgumentException.
 * - salary() = salário base + total vendido x comissão.
 */
public class SalesPerson extends Employee {

    private final double commissionRate;
    private double totalSales;

    public SalesPerson(String name, double baseSalary, double commissionRate) {
        super(name, baseSalary);
        // TODO
        throw new UnsupportedOperationException("TODO: construtor de SalesPerson");
    }

    public void registerSale(double amount) {
        // TODO
        throw new UnsupportedOperationException("TODO: SalesPerson.registerSale()");
    }

    // TODO: sobrescrever salary()

    public double getTotalSales() {
        return totalSales;
    }

    public double getCommissionRate() {
        return commissionRate;
    }
}
