package oop.m03_encapsulation;

/**
 * ANTES: tudo aberto e sem regras.
 */
public class BankAccountUnsafe {

    public String owner;
    public double balance;   // qualquer código do programa pode escrever aqui

    public BankAccountUnsafe(String owner) {
        this.owner = owner;
    }

    public void deposit(double amount) {
        balance += amount;   // depósito de -500? aceito.
    }

    public void withdraw(double amount) {
        balance -= amount;   // sem conferir saldo: a conta fica negativa sem limite
    }
}
