package oop.m06_polymorphism;

/**
 * Conteúdo de uma trilha de estudos (curso, mentoria...). Cada tipo vale uma quantidade de XP.
 *
 * Aqui Content ainda é uma classe comum e tem um xp() padrão.
 * Na aula 07 ela vira abstrata: "um conteúdo genérico" não deveria poder ser criado.
 */
public class Content {

    protected static final double BASE_XP = 10;

    private final String title;

    public Content(String title) {
        this.title = title;
    }

    public double xp() {
        return BASE_XP;
    }

    public String getTitle() {
        return title;
    }
}
