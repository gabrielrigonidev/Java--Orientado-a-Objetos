package oop.m05_inheritance;

/** Superclasse: o que TODO veículo tem e faz. */
public class Vehicle {

    private final String plate;
    private final String brand;
    private final String model;

    public Vehicle(String plate, String brand, String model) {
        this.plate = plate;
        this.brand = brand;
        this.model = model;
    }

    public void start() {
        System.out.println(model + ": ligou");
    }

    public void stop() {
        System.out.println(model + ": desligou");
    }

    // protected: as subclasses podem usar, o resto do programa (de outros pacotes) não.
    protected String basicInfo() {
        return "placa " + plate + ", " + brand + " " + model;
    }

    // toString() vem de Object, a raiz de todas as classes. Aqui ele é sobrescrito.
    @Override
    public String toString() {
        return "Veículo (" + basicInfo() + ")";
    }

    public String getPlate() {
        return plate;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }
}
