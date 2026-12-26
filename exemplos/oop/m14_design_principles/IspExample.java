package oop.m14_design_principles;

/**
 * I — Interface Segregation: ninguém deve ser obrigado a depender de métodos que não usa.
 * Prefira várias interfaces pequenas a uma grande.
 */
public class IspExample {

    // ---------- ANTES ----------
    interface Worker {
        void work();

        void eat();
    }

    static class Robot implements Worker {
        public void work() {
            System.out.println("robô trabalhando");
        }

        public void eat() {
            throw new UnsupportedOperationException("robô não come"); // sinal de interface grande demais
        }
    }

    // ---------- DEPOIS ----------
    interface Workable {
        void work();
    }

    interface Eater {
        void eat();
    }

    static class Human implements Workable, Eater {
        public void work() {
            System.out.println("pessoa trabalhando");
        }

        public void eat() {
            System.out.println("pessoa almoçando");
        }
    }

    static class Robot2 implements Workable {
        public void work() {
            System.out.println("robô trabalhando");
        }
    }

    public static void main(String[] args) {
        Workable[] team = {new Human(), new Robot2()};
        for (Workable w : team) {
            w.work();
        }
        try {
            new Robot().eat();
        } catch (UnsupportedOperationException e) {
            System.out.println("Antes: " + e.getMessage());
        }
    }
}
