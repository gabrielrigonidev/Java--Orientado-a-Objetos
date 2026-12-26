package oop.m01_classes_objects.exercise;

/** Solução do exercício 1.2. */
public class Student {

    private static final double PASSING_GRADE = 60.0;

    String name;
    double grade1;
    double grade2;
    double grade3;

    double finalGrade() {
        return grade1 + grade2 + grade3;
    }

    boolean passed() {
        return finalGrade() >= PASSING_GRADE;
    }

    double missingPoints() {
        return passed() ? 0.0 : PASSING_GRADE - finalGrade();
    }
}
