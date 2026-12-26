package oop.m08_interfaces.exercise;

/**
 * Exercício 8.1 (parte 1) — Cartão de crédito
 *
 * - installments (parcelas) de 1 a 12. Fora disso → IllegalArgumentException.
 * - À vista (1 parcela): sem juros. Parcelado (2 a 12): valor + 5%.
 * - installmentValue(amount): valor de cada parcela (finalAmount / parcelas).
 * - name(): "Cartão de crédito em 3x" (com o número de parcelas).
 *
 * Teste: testes/oop/m08_interfaces/exercise/PaymentTest.java
 */
public class CreditCard implements PaymentMethod {

    private final int installments;

    public CreditCard(int installments) {
        // TODO
        throw new UnsupportedOperationException("TODO: construtor de CreditCard");
    }

    @Override
    public double finalAmount(double amount) {
        // TODO
        throw new UnsupportedOperationException("TODO: CreditCard.finalAmount()");
    }

    public double installmentValue(double amount) {
        // TODO
        throw new UnsupportedOperationException("TODO: CreditCard.installmentValue()");
    }

    // TODO: sobrescrever name()

    public int getInstallments() {
        return installments;
    }
}
