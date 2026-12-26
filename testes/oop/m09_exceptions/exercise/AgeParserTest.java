package oop.m09_exceptions.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("Aula 09 · Exercício 9.2 · AgeParser")
class AgeParserTest {

    @Test
    @DisplayName("converte texto válido, ignorando espaços")
    void valid() {
        assertEquals(42, AgeParser.parse("42"));
        assertEquals(42, AgeParser.parse(" 42 "));
        assertEquals(0, AgeParser.parse("0"));
        assertEquals(150, AgeParser.parse("150"));
    }

    @Test
    @DisplayName("vazio ou null: 'Idade não informada'")
    void missing() {
        assertEquals("Idade não informada", assertThrows(InvalidAgeException.class, () -> AgeParser.parse(null)).getMessage());
        InvalidAgeException e = assertThrows(InvalidAgeException.class, () -> AgeParser.parse("  "));
        assertEquals("Idade não informada", e.getMessage());
        assertNull(e.getCause());
    }

    @Test
    @DisplayName("não numérico: mensagem e NumberFormatException como causa")
    void notANumber() {
        InvalidAgeException e = assertThrows(InvalidAgeException.class, () -> AgeParser.parse("abc"));
        assertEquals("Idade inválida: abc", e.getMessage());
        assertInstanceOf(NumberFormatException.class, e.getCause());
    }

    @Test
    @DisplayName("fora de 0..150")
    void outOfRange() {
        assertEquals("Idade fora do intervalo: 200",
                assertThrows(InvalidAgeException.class, () -> AgeParser.parse("200")).getMessage());
        assertEquals("Idade fora do intervalo: -1",
                assertThrows(InvalidAgeException.class, () -> AgeParser.parse("-1")).getMessage());
    }
}
