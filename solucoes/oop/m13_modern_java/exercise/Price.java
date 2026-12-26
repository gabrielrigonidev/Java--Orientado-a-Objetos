package oop.m13_modern_java.exercise;

/** Solução do exercício 13.2. */
public record Price(long cents, String currency) {

    public Price {
        if (cents < 0) {
            throw new IllegalArgumentException("Valor não pode ser negativo: " + cents);
        }
        if (currency == null || !currency.matches("[A-Z]{3}")) {
            throw new IllegalArgumentException("Moeda deve ter 3 letras maiúsculas: " + currency);
        }
    }

    public Price plus(Price other) {
        if (!currency.equals(other.currency)) {
            throw new IllegalArgumentException("Moedas diferentes: " + currency + " e " + other.currency);
        }
        return new Price(cents + other.cents, currency);
    }

    public Price times(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantidade não pode ser negativa: " + quantity);
        }
        return new Price(cents * quantity, currency);
    }

    public String format() {
        return currency + " " + (cents / 100) + "." + String.format("%02d", cents % 100);
    }
}
