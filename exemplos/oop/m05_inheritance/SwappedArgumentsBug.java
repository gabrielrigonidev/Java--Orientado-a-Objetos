package oop.m05_inheritance;

/**
 * ERRO COMUM: a subclasse chama super(plate, model, brand), mas Vehicle espera (plate, brand, model).
 * Como os três são String, o compilador aceita. O objeto nasce com marca e modelo trocados.
 */
public class SwappedArgumentsBug {

    static class BuggyMotorcycle extends Vehicle {
        BuggyMotorcycle(String plate, String brand, String model) {
            super(plate, model, brand); // ordem trocada: compila, mas está errado
        }
    }

    public static void main(String[] args) {
        Vehicle ok = new Motorcycle("ABC1D23", "Honda", "CB 500", false);
        Vehicle buggy = new BuggyMotorcycle("ABC1D23", "Honda", "CB 500");

        System.out.println("Certa:   marca=" + ok.getBrand() + ", modelo=" + ok.getModel());
        System.out.println("Trocada: marca=" + buggy.getBrand() + ", modelo=" + buggy.getModel());
        // Como se proteger: testes (o exercício desta aula tem), nomes de parâmetros conferidos
        // com calma e, quando o problema aparece muito, tipos próprios em vez de String (aula 13: records).
    }
}
