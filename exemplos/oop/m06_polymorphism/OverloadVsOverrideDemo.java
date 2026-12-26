package oop.m06_polymorphism;

/**
 * Pegadinha clássica: SOBRECARGA é escolhida na compilação pelo tipo da VARIÁVEL.
 * SOBRESCRITA é escolhida na execução pelo tipo do OBJETO.
 */
public class OverloadVsOverrideDemo {

    static class Printer {
        void print(Object value) {
            System.out.println("print(Object)");
        }

        void print(String value) {
            System.out.println("print(String)");
        }
    }

    static class Animal {
        String sound() {
            return "...";
        }
    }

    static class Dog extends Animal {
        @Override
        String sound() {
            return "Au au";
        }
    }

    public static void main(String[] args) {
        Printer printer = new Printer();
        Object text = "sou uma String";   // variável Object, objeto String
        printer.print(text);              // print(Object)! a sobrecarga olha a variável
        printer.print("literal");         // print(String)

        Animal animal = new Dog();        // variável Animal, objeto Dog
        System.out.println(animal.sound()); // "Au au": a sobrescrita olha o objeto
    }
}
