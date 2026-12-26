package oop.m01_classes_objects;

/**
 * Classe = molde. Define o que toda caneta TEM (atributos) e o que ela FAZ (métodos).
 * Nenhuma caneta existe até alguém escrever {@code new Pen()}.
 *
 * Os atributos estão sem modificador de acesso de propósito: nesta aula o foco é classe x objeto.
 * Na aula 03 (encapsulamento) vamos ver por que isso é perigoso e como proteger o estado.
 */
public class Pen {

    // Atributos (estado). Cada objeto Pen tem a sua própria cópia destes valores.
    String color;
    String brand;
    int inkLevel = 100;    // toda caneta nova começa cheia
    boolean capped = true; // e tampada

    // Métodos (comportamento). Leem e alteram o estado do próprio objeto.
    void uncap() {
        this.capped = false;
    }

    void cap() {
        this.capped = true;
    }

    void write(String text) {
        if (capped) {
            System.out.println("[" + color + "] Não dá para escrever: a caneta está tampada.");
            return;
        }
        if (inkLevel <= 0) {
            System.out.println("[" + color + "] Sem tinta!");
            return;
        }
        System.out.println("[" + color + "] " + text);
        inkLevel -= text.length(); // cada letra gasta um pouco de tinta
    }
}
