package oop.m07_abstract_classes;

/**
 * Classe abstrata: o que toda conta tem em comum, sem poder existir "uma conta genérica".
 *
 * - Tem estado (número, titular, saldo) e construtor, como uma classe comum.
 * - Tem métodos concretos que valem para todas (deposit, withdraw, transferTo, toString).
 * - Tem métodos ABSTRATOS que cada subclasse é obrigada a implementar (monthEnd, type).
 */
public abstract class Account {

    private static int nextNumber = 1;

    private final int number;
    private final String owner;
    private double balance;

    protected Account(String owner) {   // protected: só subclasses chamam (via super)
        this.number = nextNumber++;
        this.owner = owner;
    }

    /** Fechamento do mês. Corrente cobra tarifa; poupança rende juros. Cada uma do seu jeito. */
    public abstract void monthEnd();

    /** Nome do tipo de conta, para exibição. */
    protected abstract String type();

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Depósito precisa ser positivo");
        }
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Saque precisa ser positivo");
        }
        if (amount > balance) {
            return false;   // nunca ignore o pedido em silêncio: quem chamou precisa saber
        }
        balance -= amount;
        return true;
    }

    public boolean transferTo(Account destination, double amount) {
        if (!withdraw(amount)) {
            return false;   // erro comum: depositar no destino mesmo quando o saque falhou
        }
        destination.deposit(amount);
        return true;
    }

    /** Para as subclasses mexerem no saldo sem expor um setter público. */
    protected void adjustBalance(double delta) {
        balance += delta;
    }

    /** Template method: o formato é fixo aqui; o pedaço que varia (type) vem da subclasse. */
    @Override
    public String toString() {
        return String.format("%s #%d | %s | saldo R$ %.2f", type(), number, owner, balance);
    }

    public int getNumber() {
        return number;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }
}
