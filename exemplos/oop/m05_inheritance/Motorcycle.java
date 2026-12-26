package oop.m05_inheritance;

public class Motorcycle extends Vehicle {

    private final boolean hasTopCase;

    public Motorcycle(String plate, String brand, String model, boolean hasTopCase) {
        super(plate, brand, model);
        this.hasTopCase = hasTopCase;
    }

    // Comportamento que só moto tem.
    public void wheelie() {
        System.out.println(getModel() + ": empinando!");
    }

    // Sobrescrita que REAPROVEITA o comportamento da superclasse com super.metodo().
    @Override
    public void start() {
        System.out.println("Verificando o descanso lateral...");
        super.start();
    }

    @Override
    public String toString() {
        return "Moto (" + basicInfo() + (hasTopCase ? ", com baú" : ", sem baú") + ")";
    }
}
