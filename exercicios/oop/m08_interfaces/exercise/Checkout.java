package oop.m08_interfaces.exercise;

import java.util.Locale;

/**
 * Exercício 8.1 (parte 4) — Checkout que aceita QUALQUER forma de pagamento
 *
 * pay(amount, method):
 * - amount <= 0 → IllegalArgumentException.
 * - Devolve o recibo: "Pago R$ 95.00 via Pix" (duas casas, ponto, use Locale.ROOT).
 *
 * Checkout depende só da interface PaymentMethod. O teste passa até uma lambda como pagamento.
 */
public class Checkout {

    public String pay(double amount, PaymentMethod method) {
        // TODO
        throw new UnsupportedOperationException("TODO: Checkout.pay()");
    }

    // Formatação pronta, se quiser usar.
    static String money(double value) {
        return String.format(Locale.ROOT, "%.2f", value);
    }
}
