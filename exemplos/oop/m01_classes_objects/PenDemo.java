package oop.m01_classes_objects;

/**
 * Rode este arquivo e compare a saída com o código.
 * Linha de comando (Java 22+): java exemplos/oop/m01_classes_objects/PenDemo.java
 */
public class PenDemo {

    public static void main(String[] args) {
        Pen bluePen = new Pen();   // objeto 1, criado a partir do molde Pen
        bluePen.color = "azul";
        bluePen.brand = "BIC";

        Pen redPen = new Pen();    // objeto 2: mesmo molde, estado próprio
        redPen.color = "vermelha";
        redPen.brand = "Faber-Castell";

        bluePen.write("Olá!");     // está tampada: não escreve
        bluePen.uncap();
        bluePen.write("Agora sim.");

        redPen.uncap();
        redPen.write("Cada objeto tem o seu próprio estado.");

        System.out.println("Tinta da azul: " + bluePen.inkLevel);
        System.out.println("Tinta da vermelha: " + redPen.inkLevel);
    }
}
