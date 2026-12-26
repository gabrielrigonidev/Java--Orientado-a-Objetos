package oop.m09_exceptions.exercise;

/** Solução do exercício 9.1 (parte 3). */
public class TransferService {

    public void transfer(Wallet from, Wallet to, double amount) throws InsufficientFundsException {
        from.withdraw(amount);   // se lançar, a linha de baixo nunca roda
        to.deposit(amount);
    }
}
