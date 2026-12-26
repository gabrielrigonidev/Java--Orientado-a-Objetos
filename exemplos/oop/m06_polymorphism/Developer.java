package oop.m06_polymorphism;

import java.util.ArrayList;
import java.util.List;

public class Developer {

    private final String name;
    private final List<Content> completed = new ArrayList<>(); // lista do SUPERTIPO

    public Developer(String name) {
        this.name = name;
    }

    public void complete(Content content) {   // aceita Course, Mentorship ou qualquer subclasse futura
        completed.add(content);
    }

    /**
     * Polimorfismo: a mesma chamada content.xp() executa a versão de cada objeto.
     * Esta classe não sabe (nem precisa saber) quais tipos de conteúdo existem.
     */
    public double totalXp() {
        double total = 0;
        for (Content content : completed) {
            total += content.xp();
        }
        return total;
    }

    public String getName() {
        return name;
    }
}
