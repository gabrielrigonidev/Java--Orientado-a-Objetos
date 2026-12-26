package oop.m08_interfaces.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Aula 08 · Exercício 8.1 · Formas de pagamento")
class PaymentTest {

    private final Checkout checkout = new Checkout();

    @Test
    @DisplayName("cartão à vista não tem juros; parcelado tem 5%")
    void creditCard() {
        assertEquals(100.0, new CreditCard(1).finalAmount(100), 1e-9);
        assertEquals(105.0, new CreditCard(3).finalAmount(100), 1e-9);
        assertEquals(35.0, new CreditCard(3).installmentValue(100), 1e-9);
        assertEquals("Cartão de crédito em 3x", new CreditCard(3).name());
    }

    @Test
    @DisplayName("cartão aceita de 1 a 12 parcelas")
    void creditCardInstallments() {
        assertThrows(IllegalArgumentException.class, () -> new CreditCard(0));
        assertThrows(IllegalArgumentException.class, () -> new CreditCard(13));
        assertEquals(12, new CreditCard(12).getInstallments());
    }

    @Test
    @DisplayName("Pix tem 5% de desconto")
    void pix() {
        assertEquals(95.0, new Pix().finalAmount(100), 1e-9);
        assertEquals("Pix", new Pix().name());
    }

    @Test
    @DisplayName("boleto soma R$ 2.50")
    void bankSlip() {
        assertEquals(102.5, new BankSlip().finalAmount(100), 1e-9);
        assertEquals("Boleto", new BankSlip().name());
    }

    @Test
    @DisplayName("checkout monta o recibo para qualquer forma de pagamento")
    void checkoutReceipt() {
        assertEquals("Pago R$ 95.00 via Pix", checkout.pay(100, new Pix()));
        assertEquals("Pago R$ 102.50 via Boleto", checkout.pay(100, new BankSlip()));
        assertEquals("Pago R$ 210.00 via Cartão de crédito em 2x", checkout.pay(200, new CreditCard(2)));
    }

    @Test
    @DisplayName("valor zero ou negativo é recusado")
    void invalidAmount() {
        assertThrows(IllegalArgumentException.class, () -> checkout.pay(0, new Pix()));
    }

    @Test
    @DisplayName("checkout aceita até uma lambda como forma de pagamento")
    void lambdaPayment() {
        PaymentMethod halfPrice = amount -> amount / 2;
        assertTrue(checkout.pay(100, halfPrice).startsWith("Pago R$ 50.00 via "));
    }
}
