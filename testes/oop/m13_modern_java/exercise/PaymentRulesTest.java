package oop.m13_modern_java.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Aula 13 · Exercício 13.3 · Payment sealed + switch")
class PaymentRulesTest {

    @Test
    @DisplayName("taxa do cartão: 2% à vista, 4% parcelado")
    void cardFee() {
        assertEquals(2.0, PaymentRules.fee(new CardPayment(100, 1)), 1e-9);
        assertEquals(4.0, PaymentRules.fee(new CardPayment(100, 3)), 1e-9);
    }

    @Test
    @DisplayName("Pix e dinheiro sem taxa")
    void noFee() {
        assertEquals(0.0, PaymentRules.fee(new PixPayment(100, "chave")), 1e-9);
        assertEquals(0.0, PaymentRules.fee(new CashPayment(100)), 1e-9);
    }

    @Test
    @DisplayName("descrição de cada tipo")
    void describe() {
        assertEquals("Cartão 3x de R$ 100.00", PaymentRules.describe(new CardPayment(100, 3)));
        assertEquals("Pix (chave ana@exemplo.com) de R$ 50.00",
                PaymentRules.describe(new PixPayment(50, "ana@exemplo.com")));
        assertEquals("Dinheiro R$ 20.00", PaymentRules.describe(new CashPayment(20)));
    }
}
