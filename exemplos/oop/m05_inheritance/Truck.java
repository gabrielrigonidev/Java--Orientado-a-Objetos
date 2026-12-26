package oop.m05_inheritance;

public class Truck extends Vehicle {

    private final double capacityTons;

    public Truck(String plate, String brand, String model, double capacityTons) {
        super(plate, brand, model);
        this.capacityTons = capacityTons;
    }

    public void attachTrailer() {
        System.out.println(getModel() + ": reboque acoplado");
    }

    @Override
    public String toString() {
        return "Caminhão (" + basicInfo() + ", " + capacityTons + " t)";
    }
}
