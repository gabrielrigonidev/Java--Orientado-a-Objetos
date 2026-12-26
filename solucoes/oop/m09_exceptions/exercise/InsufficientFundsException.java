package oop.m09_exceptions.exercise;

import java.util.Locale;

/** Solução do exercício 9.1 (parte 1). */
public class InsufficientFundsException extends Exception {

    private final double available;
    private final double requested;

    public InsufficientFundsException(double available, double requested) {
        super("Saldo insuficiente: disponível R$ " + money(available) + ", pedido R$ " + money(requested));
        this.available = available;
        this.requested = requested;
    }

    public double getAvailable() {
        return available;
    }

    public double getRequested() {
        return requested;
    }

    static String money(double value) {
        return String.format(Locale.ROOT, "%.2f", value);
    }
}
