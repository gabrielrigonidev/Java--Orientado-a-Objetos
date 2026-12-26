package oop.m09_exceptions.exercise;

/** Solução do exercício 9.1 (parte 2). */
public class Wallet {

    private final String owner;
    private double balance;

    public Wallet(String owner) {
        this.owner = owner;
    }

    public void deposit(double amount) {
        requirePositive(amount);
        balance += amount;
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        requirePositive(amount);
        if (amount > balance) {
            throw new InsufficientFundsException(balance, amount);
        }
        balance -= amount;
    }

    private static void requirePositive(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Valor precisa ser positivo: " + amount);
        }
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }
}
