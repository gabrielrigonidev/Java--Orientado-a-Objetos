package oop.m13_modern_java;

public class RecordDemo {

    public static void main(String[] args) {
        Money price = Money.reais("19.9");
        Money shipping = Money.reais("10");
        Money total = price.plus(shipping);

        System.out.println(total);                           // Money[amount=29.90, currency=BRL]
        System.out.println(total.amount() + " " + total.currency());
        System.out.println(price);                           // continua 19.90: records são imutáveis

        // equals e hashCode por valor, de graça
        System.out.println(Money.reais("5").equals(Money.reais("5.00"))); // true

        try {
            new Money(new java.math.BigDecimal("-1"), "BRL");
        } catch (IllegalArgumentException e) {
            System.out.println("Recusado no construtor compacto: " + e.getMessage());
        }
    }
}
