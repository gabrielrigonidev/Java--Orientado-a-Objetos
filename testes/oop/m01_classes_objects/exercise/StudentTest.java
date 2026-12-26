package oop.m01_classes_objects.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Aula 01 · Exercício 1.2 · Student")
class StudentTest {

    private static Student student(double g1, double g2, double g3) {
        Student s = new Student();
        s.name = "Ana";
        s.grade1 = g1;
        s.grade2 = g2;
        s.grade3 = g3;
        return s;
    }

    @Test
    @DisplayName("nota final é a soma das três notas")
    void finalGrade() {
        assertEquals(45.0, student(20, 15, 10).finalGrade(), 1e-9);
    }

    @Test
    @DisplayName("passa com 60 ou mais (inclusive exatamente 60)")
    void passed() {
        assertTrue(student(20, 20, 20).passed());
        assertTrue(student(30, 30, 30).passed());
        assertFalse(student(20, 20, 19.5).passed());
    }

    @Test
    @DisplayName("pontos que faltam: 60 - nota final, ou 0 se já passou")
    void missingPoints() {
        assertEquals(15.0, student(20, 15, 10).missingPoints(), 1e-9);
        assertEquals(0.0, student(30, 30, 30).missingPoints(), 1e-9);
    }
}
