package oop.m13_modern_java;

import java.math.BigDecimal;

/**
 * record: classe IMUTÁVEL para carregar dados. O compilador gera sozinho:
 * atributos private final, construtor, "getters" amount() e currency(), equals, hashCode e toString.
 */
public record Money(BigDecimal amount, String currency) {

    /** Construtor compacto: só a validação. A atribuição dos campos é automática. */
    public Money {
        if (amount == null || amount.signum() < 0) {
            throw new IllegalArgumentException("Valor inválido: " + amount);
        }
        if (currency == null || !currency.matches("[A-Z]{3}")) {
            throw new IllegalArgumentException("Moeda deve ter 3 letras maiúsculas: " + currency);
        }
        amount = amount.setScale(2, java.math.RoundingMode.HALF_EVEN); // pode normalizar antes de atribuir
    }

    /** Fábrica com nome claro. */
    public static Money reais(String amount) {
        return new Money(new BigDecimal(amount), "BRL");
    }

    /** "Alterar" um record = criar outro. O original não muda. */
    public Money plus(Money other) {
        if (!currency.equals(other.currency)) {
            throw new IllegalArgumentException("Moedas diferentes: " + currency + " e " + other.currency);
        }
        return new Money(amount.add(other.amount), currency);
    }
}
