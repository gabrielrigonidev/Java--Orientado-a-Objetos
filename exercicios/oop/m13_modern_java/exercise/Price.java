package oop.m13_modern_java.exercise;

import java.util.Locale;

/**
 * Exercício 13.2 — Preço como record (valor em centavos, para não ter erro de arredondamento com double)
 *
 * - Construtor compacto: cents >= 0 e currency com 3 letras maiúsculas ("BRL", "USD").
 *   Senão → IllegalArgumentException.
 * - plus(other): soma. Moedas diferentes → IllegalArgumentException.
 * - times(quantity): multiplica. quantity negativa → IllegalArgumentException.
 * - format(): "BRL 12.34" (sempre duas casas).
 *
 * Teste: testes/oop/m13_modern_java/exercise/PriceTest.java
 */
public record Price(long cents, String currency) {

    public Price {
        // TODO: validar
    }

    public Price plus(Price other) {
        // TODO
        throw new UnsupportedOperationException("TODO: Price.plus()");
    }

    public Price times(int quantity) {
        // TODO
        throw new UnsupportedOperationException("TODO: Price.times()");
    }

    public String format() {
        // TODO: dica: cents / 100 e cents % 100, ou String.format(Locale.ROOT, "%.2f", cents / 100.0)
        throw new UnsupportedOperationException("TODO: Price.format()");
    }
}
