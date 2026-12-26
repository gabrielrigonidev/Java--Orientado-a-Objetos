package oop.m05_inheritance;

/** Em que ordem os construtores rodam numa cadeia de herança? De cima para baixo. */
public class ConstructorOrderDemo {

    static class LivingBeing {
        LivingBeing() {
            System.out.println("1. LivingBeing");
        }
    }

    static class Animal extends LivingBeing {
        Animal() {
            // super(); fica implícito aqui
            System.out.println("2. Animal");
        }
    }

    static class Dog extends Animal {
        Dog() {
            System.out.println("3. Dog");
        }
    }

    public static void main(String[] args) {
        new Dog(); // imprime 1, 2, 3: a "base" do objeto é montada primeiro
    }
}
