package oop.m08_interfaces.exercise;

import java.util.Locale;

/** Solução do exercício 8.1 (parte 4). */
public class Checkout {

    public String pay(double amount, PaymentMethod method) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Valor precisa ser positivo: " + amount);
        }
        return "Pago R$ " + money(method.finalAmount(amount)) + " via " + method.name();
    }

    static String money(double value) {
        return String.format(Locale.ROOT, "%.2f", value);
    }
}
