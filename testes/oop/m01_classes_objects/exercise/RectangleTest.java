package oop.m01_classes_objects.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Aula 01 · Exercício 1.1 · Rectangle")
class RectangleTest {

    private static Rectangle rectangle(double width, double height) {
        Rectangle r = new Rectangle();
        r.width = width;
        r.height = height;
        return r;
    }

    @Test
    @DisplayName("área é largura x altura")
    void area() {
        assertEquals(12.0, rectangle(3, 4).area(), 1e-9);
    }

    @Test
    @DisplayName("perímetro é 2 x (largura + altura)")
    void perimeter() {
        assertEquals(14.0, rectangle(3, 4).perimeter(), 1e-9);
    }

    @Test
    @DisplayName("é quadrado só quando largura == altura")
    void isSquare() {
        assertTrue(rectangle(5, 5).isSquare());
        assertFalse(rectangle(3, 4).isSquare());
    }

    @Test
    @DisplayName("cada objeto guarda o seu próprio estado")
    void eachObjectHasItsOwnState() {
        Rectangle small = rectangle(1, 1);
        Rectangle big = rectangle(10, 2);
        assertEquals(1.0, small.area(), 1e-9);
        assertEquals(20.0, big.area(), 1e-9);
    }
}
