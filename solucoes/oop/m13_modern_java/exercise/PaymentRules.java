package oop.m13_modern_java.exercise;

import java.util.Locale;

/** Solução do exercício 13.3. */
public final class PaymentRules {

    private PaymentRules() {
    }

    public static double fee(Payment payment) {
        return switch (payment) {
            case CardPayment c -> c.amount() * (c.installments() == 1 ? 0.02 : 0.04);
            case PixPayment p -> 0;
            case CashPayment c -> 0;
        };
    }

    public static String describe(Payment payment) {
        return switch (payment) {
            case CardPayment(double amount, int installments) -> "Cartão " + installments + "x de R$ " + money(amount);
            case PixPayment(double amount, String key) -> "Pix (chave " + key + ") de R$ " + money(amount);
            case CashPayment(double amount) -> "Dinheiro R$ " + money(amount);
        };
    }

    static String money(double value) {
        return String.format(Locale.ROOT, "%.2f", value);
    }
}
