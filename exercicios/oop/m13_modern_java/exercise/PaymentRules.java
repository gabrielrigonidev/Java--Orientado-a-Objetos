package oop.m13_modern_java.exercise;

import java.util.Locale;

/**
 * Exercício 13.3 — Regras por tipo de pagamento com switch + pattern matching
 *
 * fee(payment): taxa cobrada
 *   - cartão em 1x: 2% do valor; cartão parcelado: 4% do valor
 *   - Pix e dinheiro: 0
 *
 * describe(payment):
 *   - "Cartão 3x de R$ 100.00"
 *   - "Pix (chave ana@exemplo.com) de R$ 50.00"
 *   - "Dinheiro R$ 20.00"
 *
 * Use switch (payment) { case CardPayment c -> ...; } SEM default: como Payment é sealed,
 * o compilador confere que os três tipos estão cobertos.
 *
 * Teste: testes/oop/m13_modern_java/exercise/PaymentRulesTest.java
 */
public final class PaymentRules {

    private PaymentRules() {
    }

    public static double fee(Payment payment) {
        // TODO
        throw new UnsupportedOperationException("TODO: PaymentRules.fee()");
    }

    public static String describe(Payment payment) {
        // TODO
        throw new UnsupportedOperationException("TODO: PaymentRules.describe()");
    }

    static String money(double value) {
        return String.format(Locale.ROOT, "%.2f", value);
    }
}
