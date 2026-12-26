package oop.m08_interfaces.exercise;

/**
 * Exercício 8.1 (parte 3) — Boleto
 * - Taxa fixa de R$ 2.50 somada ao valor.
 * - name(): "Boleto".
 */
public class BankSlip implements PaymentMethod {

    static final double FEE = 2.50;

    @Override
    public double finalAmount(double amount) {
        // TODO
        throw new UnsupportedOperationException("TODO: BankSlip.finalAmount()");
    }

    // TODO: sobrescrever name()
}
