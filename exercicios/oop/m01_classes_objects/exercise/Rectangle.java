package oop.m01_classes_objects.exercise;

/**
 * Exercício 1.1 — Retângulo
 *
 * Complete os três métodos. Os atributos já existem e são preenchidos direto, sem construtor
 * (construtores são o tema da aula 02).
 *
 * <pre>
 * Rectangle r = new Rectangle();
 * r.width = 3;
 * r.height = 4;
 * r.area();      // 12.0
 * r.perimeter(); // 14.0
 * r.isSquare();  // false
 * </pre>
 *
 * Teste: testes/oop/m01_classes_objects/exercise/RectangleTest.java
 */
public class Rectangle {

    double width;
    double height;

    double area() {
        // TODO: largura x altura
        throw new UnsupportedOperationException("TODO: Rectangle.area()");
    }

    double perimeter() {
        // TODO: soma dos quatro lados
        throw new UnsupportedOperationException("TODO: Rectangle.perimeter()");
    }

    boolean isSquare() {
        // TODO: true quando largura e altura são iguais
        throw new UnsupportedOperationException("TODO: Rectangle.isSquare()");
    }
}
