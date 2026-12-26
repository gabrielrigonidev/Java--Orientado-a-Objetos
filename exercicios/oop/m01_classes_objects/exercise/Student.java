package oop.m01_classes_objects.exercise;

/**
 * Exercício 1.2 — Aluno
 *
 * Um aluno tem três notas. A nota final é a soma delas e ele passa com 60 pontos ou mais.
 *
 * <pre>
 * Student s = new Student();
 * s.name = "Ana";
 * s.grade1 = 20; s.grade2 = 15; s.grade3 = 10;
 * s.finalGrade();    // 45.0
 * s.passed();        // false
 * s.missingPoints(); // 15.0
 * </pre>
 *
 * Dica: reaproveite finalGrade() dentro dos outros métodos em vez de somar de novo.
 *
 * Teste: testes/oop/m01_classes_objects/exercise/StudentTest.java
 */
public class Student {

    String name;
    double grade1;
    double grade2;
    double grade3;

    double finalGrade() {
        // TODO: soma das três notas
        throw new UnsupportedOperationException("TODO: Student.finalGrade()");
    }

    boolean passed() {
        // TODO: true quando a nota final é 60 ou mais
        throw new UnsupportedOperationException("TODO: Student.passed()");
    }

    double missingPoints() {
        // TODO: quanto falta para chegar a 60. Se já passou, 0.
        throw new UnsupportedOperationException("TODO: Student.missingPoints()");
    }
}
