package oop.m07_abstract_classes.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Modifier;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Aula 07 · Exercício 7.1 · Shape abstrata")
class ShapeTest {

    @Test
    @DisplayName("Shape é abstrata")
    void shapeIsAbstract() {
        assertTrue(Modifier.isAbstract(Shape.class.getModifiers()));
    }

    @Test
    @DisplayName("círculo: área e perímetro")
    void circle() {
        Circle c = new Circle(2);
        assertEquals(Math.PI * 4, c.area(), 1e-9);
        assertEquals(Math.PI * 4, c.perimeter(), 1e-9);
    }

    @Test
    @DisplayName("retângulo: área e perímetro")
    void rectangle() {
        Rectangle r = new Rectangle(3, 4);
        assertEquals(12, r.area(), 1e-9);
        assertEquals(14, r.perimeter(), 1e-9);
    }

    @Test
    @DisplayName("triângulo 3-4-5: área 6 (Herão) e perímetro 12")
    void triangle() {
        Triangle t = new Triangle(3, 4, 5);
        assertEquals(6, t.area(), 1e-9);
        assertEquals(12, t.perimeter(), 1e-9);
    }

    @Test
    @DisplayName("medidas inválidas são recusadas")
    void validation() {
        assertThrows(IllegalArgumentException.class, () -> new Circle(0));
        assertThrows(IllegalArgumentException.class, () -> new Rectangle(-1, 2));
        assertThrows(IllegalArgumentException.class, () -> new Triangle(0, 1, 1));
        assertThrows(IllegalArgumentException.class, () -> new Triangle(1, 2, 3), "1 + 2 não é maior que 3");
        assertThrows(IllegalArgumentException.class, () -> new Triangle(1, 1, 5));
    }

    @Test
    @DisplayName("describe() é o mesmo para todas e usa área e perímetro de cada uma")
    void describe() {
        assertEquals("Retângulo (área 12.00, perímetro 14.00)", new Rectangle(3, 4).describe());
        assertEquals("Círculo (área 3.14, perímetro 6.28)", new Circle(1).describe());
        assertEquals("Triângulo (área 6.00, perímetro 12.00)", new Triangle(3, 4, 5).describe());
    }

    @Test
    @DisplayName("totalArea() e largest() funcionam com qualquer forma")
    void shapesUtility() {
        Shape small = new Rectangle(1, 1);
        Shape big = new Circle(3);
        Shape medium = new Triangle(3, 4, 5);
        List<Shape> shapes = List.of(small, big, medium);
        assertEquals(1 + Math.PI * 9 + 6, Shapes.totalArea(shapes), 1e-9);
        assertEquals(0, Shapes.totalArea(List.of()), 1e-9);
        assertSame(big, Shapes.largest(shapes));
        assertThrows(IllegalArgumentException.class, () -> Shapes.largest(List.of()));
    }

    @Test
    @DisplayName("uma forma nova funciona em describe() e Shapes sem mudar nada")
    void newShape() {
        Shape square = new Shape("Quadrado") {   // classe anônima: subclasse criada na hora
            @Override
            public double area() {
                return 4;
            }

            @Override
            public double perimeter() {
                return 8;
            }
        };
        assertEquals("Quadrado (área 4.00, perímetro 8.00)", square.describe());
        assertEquals(4, Shapes.totalArea(List.of(square)), 1e-9);
    }
}
