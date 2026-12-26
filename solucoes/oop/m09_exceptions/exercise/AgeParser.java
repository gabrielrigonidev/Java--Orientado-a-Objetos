package oop.m09_exceptions.exercise;

/** Solução do exercício 9.2. */
public final class AgeParser {

    private static final int MAX_AGE = 150;

    private AgeParser() {
    }

    public static int parse(String text) {
        if (text == null || text.isBlank()) {
            throw new InvalidAgeException("Idade não informada");
        }
        String trimmed = text.trim();
        int age;
        try {
            age = Integer.parseInt(trimmed);
        } catch (NumberFormatException e) {
            throw new InvalidAgeException("Idade inválida: " + trimmed, e);
        }
        if (age < 0 || age > MAX_AGE) {
            throw new InvalidAgeException("Idade fora do intervalo: " + age);
        }
        return age;
    }
}
