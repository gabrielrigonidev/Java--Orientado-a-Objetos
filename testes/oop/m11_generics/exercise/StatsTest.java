package oop.m11_generics.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("Aula 11 · Exercício 11.3 · Stats.minMax")
class StatsTest {

    @Test
    @DisplayName("funciona com números")
    void integers() {
        Pair<Integer, Integer> result = Stats.minMax(List.of(7, 2, 9, 4));
        assertEquals(2, result.getFirst());
        assertEquals(9, result.getSecond());
    }

    @Test
    @DisplayName("funciona com String (ordem alfabética)")
    void strings() {
        Pair<String, String> result = Stats.minMax(List.of("pera", "abacaxi", "uva"));
        assertEquals("abacaxi", result.getFirst());
        assertEquals("uva", result.getSecond());
    }

    @Test
    @DisplayName("funciona com datas")
    void dates() {
        LocalDate a = LocalDate.of(2026, 1, 10);
        LocalDate b = LocalDate.of(2025, 6, 1);
        LocalDate c = LocalDate.of(2026, 12, 25);
        Pair<LocalDate, LocalDate> result = Stats.minMax(List.of(a, b, c));
        assertEquals(b, result.getFirst());
        assertEquals(c, result.getSecond());
    }

    @Test
    @DisplayName("um elemento: menor e maior são ele mesmo; vazia é recusada")
    void edgeCases() {
        Pair<Integer, Integer> single = Stats.minMax(List.of(5));
        assertEquals(5, single.getFirst());
        assertEquals(5, single.getSecond());
        assertThrows(IllegalArgumentException.class, () -> Stats.minMax(List.<Integer>of()));
    }
}
