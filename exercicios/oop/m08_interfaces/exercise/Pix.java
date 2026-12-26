package oop.m08_interfaces.exercise;

/**
 * Exercício 8.1 (parte 2) — Pix
 * - 5% de desconto.
 * - name(): "Pix".
 */
public class Pix implements PaymentMethod {

    // TODO: implementar finalAmount() e name()

    @Override
    public double finalAmount(double amount) {
        throw new UnsupportedOperationException("TODO: Pix.finalAmount()");
    }
}
