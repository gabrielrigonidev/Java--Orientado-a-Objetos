package oop.m03_encapsulation.exercise;

/**
 * Exercício 3.1 — Conta com limite (cheque especial)
 *
 * Regras:
 * - Construtor: titular obrigatório (null ou em branco → IllegalArgumentException).
 *   Limite não pode ser negativo (→ IllegalArgumentException). A conta começa com saldo 0.
 * - deposit(amount): amount precisa ser maior que 0 (senão IllegalArgumentException).
 * - withdraw(amount): amount precisa ser maior que 0 (senão IllegalArgumentException).
 *   Pode sacar até saldo + limite. O saldo pode ficar negativo até -limite.
 *   Devolve true se sacou. Se não havia dinheiro disponível, devolve false e NADA muda.
 * - getAvailable(): saldo + limite.
 * - Não crie setBalance: o saldo só muda por deposit() e withdraw(). Os atributos devem ser private.
 *
 * <pre>
 * BankAccount acc = new BankAccount("Ana", 200);
 * acc.deposit(100);
 * acc.withdraw(250);   // true, saldo -150
 * acc.getAvailable();  // 50
 * acc.withdraw(100);   // false, saldo continua -150
 * </pre>
 *
 * Teste: testes/oop/m03_encapsulation/exercise/BankAccountTest.java
 */
public class BankAccount {

    private final String owner;
    private final double overdraftLimit;
    private double balance;

    public BankAccount(String owner, double overdraftLimit) {
        // TODO: validar e guardar
        throw new UnsupportedOperationException("TODO: construtor de BankAccount");
    }

    public void deposit(double amount) {
        // TODO
        throw new UnsupportedOperationException("TODO: BankAccount.deposit()");
    }

    public boolean withdraw(double amount) {
        // TODO
        throw new UnsupportedOperationException("TODO: BankAccount.withdraw()");
    }

    public double getAvailable() {
        // TODO
        throw new UnsupportedOperationException("TODO: BankAccount.getAvailable()");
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
