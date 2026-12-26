package oop.m09_exceptions.exercise;

/**
 * Exercício 9.1 (parte 2) — Carteira
 *
 * - deposit(amount): amount <= 0 → IllegalArgumentException (unchecked: argumento inválido).
 * - withdraw(amount): amount <= 0 → IllegalArgumentException.
 *   Sem saldo suficiente → InsufficientFundsException (checked: situação de negócio que quem chama
 *   precisa decidir como tratar). O saldo NÃO muda quando a exceção é lançada.
 *
 * Teste: testes/oop/m09_exceptions/exercise/WalletTest.java
 */
public class Wallet {

    private final String owner;
    private double balance;

    public Wallet(String owner) {
        this.owner = owner;
    }

    public void deposit(double amount) {
        // TODO
        throw new UnsupportedOperationException("TODO: Wallet.deposit()");
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        // TODO
        throw new UnsupportedOperationException("TODO: Wallet.withdraw()");
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }
}
