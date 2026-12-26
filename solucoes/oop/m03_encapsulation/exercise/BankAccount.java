package oop.m03_encapsulation.exercise;

/** Solução do exercício 3.1. */
public class BankAccount {

    private final String owner;
    private final double overdraftLimit;
    private double balance;

    public BankAccount(String owner, double overdraftLimit) {
        if (owner == null || owner.isBlank()) {
            throw new IllegalArgumentException("Titular é obrigatório");
        }
        if (overdraftLimit < 0) {
            throw new IllegalArgumentException("Limite não pode ser negativo: " + overdraftLimit);
        }
        this.owner = owner;
        this.overdraftLimit = overdraftLimit;
    }

    public void deposit(double amount) {
        requirePositive(amount);
        balance += amount;
    }

    public boolean withdraw(double amount) {
        requirePositive(amount);
        if (amount > getAvailable()) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public double getAvailable() {
        return balance + overdraftLimit;
    }

    // Método private: detalhe interno, reaproveitado pelos públicos.
    private static void requirePositive(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Valor precisa ser positivo: " + amount);
        }
    }

    public String getOwner() {
        return owner;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    public double getBalance() {
        return balance;
    }
}
