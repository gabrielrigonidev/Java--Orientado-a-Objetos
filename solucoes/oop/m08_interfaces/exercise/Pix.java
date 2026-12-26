package oop.m08_interfaces.exercise;

/** Solução do exercício 8.1 (parte 2). */
public class Pix implements PaymentMethod {

    static final double DISCOUNT = 0.05;

    @Override
    public double finalAmount(double amount) {
        return amount * (1 - DISCOUNT);
    }

    @Override
    public String name() {
        return "Pix";
    }
}
