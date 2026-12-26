package oop.m05_inheritance.exercise;

/** Solução do exercício 5.1 (parte 3). */
public class SalesPerson extends Employee {

    private final double commissionRate;
    private double totalSales;

    public SalesPerson(String name, double baseSalary, double commissionRate) {
        super(name, baseSalary);
        if (commissionRate < 0 || commissionRate > 1) {
            throw new IllegalArgumentException("Comissão deve estar entre 0 e 1: " + commissionRate);
        }
        this.commissionRate = commissionRate;
    }

    public void registerSale(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Venda precisa ser positiva: " + amount);
        }
        totalSales += amount;
    }

    @Override
    public double salary() {
        return super.salary() + totalSales * commissionRate;
    }

    public double getTotalSales() {
        return totalSales;
    }

    public double getCommissionRate() {
        return commissionRate;
    }
}
