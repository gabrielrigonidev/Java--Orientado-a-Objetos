package oop.m13_modern_java.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("Aula 13 · Exercício 13.2 · Price (record)")
class PriceTest {

    @Test
    @DisplayName("record traz equals, hashCode e acessores de graça")
    void recordBasics() {
        Price a = new Price(1990, "BRL");
        assertEquals(1990, a.cents());
        assertEquals("BRL", a.currency());
        assertEquals(new Price(1990, "BRL"), a);
        assertEquals(1, new HashSet<>(List.of(a, new Price(1990, "BRL"))).size());
    }

    @Test
    @DisplayName("construtor compacto valida centavos e moeda")
    void validation() {
        assertThrows(IllegalArgumentException.class, () -> new Price(-1, "BRL"));
        assertThrows(IllegalArgumentException.class, () -> new Price(100, "brl"));
        assertThrows(IllegalArgumentException.class, () -> new Price(100, "REAL"));
        assertThrows(IllegalArgumentException.class, () -> new Price(100, null));
    }

    @Test
    @DisplayName("plus soma e devolve um novo objeto; moedas diferentes são recusadas")
    void plus() {
        Price a = new Price(1990, "BRL");
        Price b = new Price(1010, "BRL");
        assertEquals(new Price(3000, "BRL"), a.plus(b));
        assertEquals(1990, a.cents(), "o original não muda");
        assertThrows(IllegalArgumentException.class, () -> a.plus(new Price(100, "USD")));
    }

    @Test
    @DisplayName("times multiplica; quantidade negativa é recusada")
    void times() {
        assertEquals(new Price(5970, "BRL"), new Price(1990, "BRL").times(3));
        assertEquals(new Price(0, "BRL"), new Price(1990, "BRL").times(0));
        assertThrows(IllegalArgumentException.class, () -> new Price(1990, "BRL").times(-1));
    }

    @Test
    @DisplayName("format mostra sempre duas casas")
    void format() {
        assertEquals("BRL 12.34", new Price(1234, "BRL").format());
        assertEquals("USD 0.05", new Price(5, "USD").format());
        assertEquals("BRL 10.00", new Price(1000, "BRL").format());
    }
}
