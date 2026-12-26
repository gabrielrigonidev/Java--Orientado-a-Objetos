package oop.m13_modern_java;

import java.util.List;

public class SealedDemo {

    /**
     * switch com pattern matching (Java 21+): testa o tipo, extrai os componentes do record
     * e o compilador garante que todos os tipos permitidos estão cobertos (sem default).
     * Se alguém acrescentar um tipo ao "permits", este switch para de compilar até ser atualizado.
     */
    static double area(Shape shape) {
        return switch (shape) {
            case Shape.Circle(double r) -> Math.PI * r * r;
            case Shape.Square(double side) -> side * side;
            case Shape.Rectangle(double w, double h) -> w * h;
        };
    }

    static String describe(Shape shape) {
        return switch (shape) {
            case Shape.Circle c when c.radius() > 10 -> "círculo grande";   // guarda com "when"
            case Shape.Circle c -> "círculo de raio " + c.radius();
            case Shape.Square s -> "quadrado de lado " + s.side();
            case Shape.Rectangle r -> "retângulo " + r.width() + " x " + r.height();
        };
    }

    public static void main(String[] args) {
        List<Shape> shapes = List.of(new Shape.Circle(1), new Shape.Square(2), new Shape.Rectangle(2, 3),
                new Shape.Circle(20));
        for (Shape s : shapes) {
            System.out.printf("%s -> área %.2f%n", describe(s), area(s));
        }
    }
}
