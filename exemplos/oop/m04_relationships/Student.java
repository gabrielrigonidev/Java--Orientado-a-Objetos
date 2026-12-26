package oop.m04_relationships;

/** Um aluno existe por conta própria: não depende de nenhum curso para existir. */
public class Student {

    private final String name;

    public Student(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
