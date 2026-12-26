package oop.m03_encapsulation;

import java.util.ArrayList;
import java.util.List;

/**
 * Encapsular uma lista não é só deixar o atributo private.
 * Se o getter devolve a própria lista, quem está fora consegue alterá-la sem passar pelas regras.
 */
public class Classroom {

    private static final int CAPACITY = 3;

    private final List<String> students = new ArrayList<>();

    public boolean enroll(String student) {
        if (students.size() >= CAPACITY || students.contains(student)) {
            return false;
        }
        students.add(student);
        return true;
    }

    /** ERRADO: devolve a lista interna. Quem chamar pode dar add() e furar a capacidade. */
    public List<String> getStudentsLeaky() {
        return students;
    }

    /** CERTO: devolve uma cópia que não aceita alterações (List.copyOf, Java 10+). */
    public List<String> getStudents() {
        return List.copyOf(students);
    }
}
