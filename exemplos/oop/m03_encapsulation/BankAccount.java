package oop.m03_encapsulation;

/**
 * DEPOIS: o estado é private e só muda pelos métodos, que garantem as regras (invariantes).
 *
 * Invariante desta classe: o saldo nunca fica negativo.
 * Como balance é private e nenhum método deixa isso acontecer, a regra vale SEMPRE,
 * não importa quem use a classe.
 */
public class BankAccount {

    private final String number;   // final: definido no construtor e nunca mais muda
    private final String owner;
    private double balance;        // sem setter: só muda por deposit() e withdraw()

    public BankAccount(String number, String owner) {
        if (owner == null || owner.isBlank()) {
            throw new IllegalArgumentException("Titular é obrigatório");
        }
        this.number = number;
        this.owner = owner;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Depósito precisa ser positivo: " + amount);
        }
        balance += amount;
    }

    /** Devolve true se sacou; false se não havia saldo. */
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Saque precisa ser positivo: " + amount);
        }
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    // Getters só para o que faz sentido expor. Não existe setBalance nem setNumber.
    public String getNumber() {
        return number;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }
}
