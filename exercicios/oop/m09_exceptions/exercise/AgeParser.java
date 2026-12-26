package oop.m09_exceptions.exercise;

/**
 * Exercício 9.2 — Converter texto em idade
 *
 * parse(text):
 * - null ou em branco → InvalidAgeException("Idade não informada")
 * - não é número → InvalidAgeException("Idade inválida: abc"), com a NumberFormatException como causa
 *   (use o construtor de duas partes: new InvalidAgeException(mensagem, e))
 * - menor que 0 ou maior que 150 → InvalidAgeException("Idade fora do intervalo: 200")
 * - espaços em volta são ignorados: " 42 " → 42
 *
 * Teste: testes/oop/m09_exceptions/exercise/AgeParserTest.java
 */
public final class AgeParser {

    private AgeParser() {
    }

    public static int parse(String text) {
        // TODO: dica: Integer.parseInt(texto) lança NumberFormatException quando não é número
        throw new UnsupportedOperationException("TODO: AgeParser.parse()");
    }
}
