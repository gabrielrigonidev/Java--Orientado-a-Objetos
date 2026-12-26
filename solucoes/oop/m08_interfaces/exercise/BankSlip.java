package oop.m08_interfaces.exercise;

/** Solução do exercício 8.1 (parte 3). */
public class BankSlip implements PaymentMethod {

    static final double FEE = 2.50;

    @Override
    public double finalAmount(double amount) {
        return amount + FEE;
    }

    @Override
    public String name() {
        return "Boleto";
    }
}
