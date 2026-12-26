package oop.m14_design_principles;

/**
 * L — Liskov Substitution: um subtipo precisa funcionar em qualquer lugar onde o supertipo funciona,
 * sem surpresas para quem usa.
 */
public class LspExample {

    // ---------- ANTES: "quadrado é um retângulo" ----------
    static class Rectangle {
        protected double width;
        protected double height;

        void setWidth(double width) {
            this.width = width;
        }

        void setHeight(double height) {
            this.height = height;
        }

        double area() {
            return width * height;
        }
    }

    static class Square extends Rectangle {
        @Override
        void setWidth(double side) {   // para continuar quadrado, muda os dois lados
            this.width = side;
            this.height = side;
        }

        @Override
        void setHeight(double side) {
            this.width = side;
            this.height = side;
        }
    }

    /** Código escrito para Rectangle. Com um Square, a expectativa quebra. */
    static void resizeAndCheck(Rectangle r) {
        r.setWidth(5);
        r.setHeight(4);
        System.out.println("esperado 20, deu " + r.area());
    }

    // ---------- DEPOIS: sem herança entre os dois; ambos são formas ----------
    interface Shape {
        double area();
    }

    record Rect(double width, double height) implements Shape {
        public double area() {
            return width * height;
        }
    }

    record Sq(double side) implements Shape {
        public double area() {
            return side * side;
        }
    }

    public static void main(String[] args) {
        resizeAndCheck(new Rectangle()); // 20
        resizeAndCheck(new Square());    // 16: violou a expectativa de quem usa Rectangle
        System.out.println(new Rect(5, 4).area() + " " + new Sq(4).area());
    }
}
