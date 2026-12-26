package oop.m05_inheritance;

/** Car É UM Vehicle: herda placa, marca, modelo, start() e stop(), e acrescenta o que é só de carro. */
public class Car extends Vehicle {

    private final int doors;

    public Car(String plate, String brand, String model, int doors) {
        super(plate, brand, model); // primeira linha: monta a parte "Vehicle" do objeto
        this.doors = doors;
    }

    @Override
    public String toString() {
        return "Carro (" + basicInfo() + ", " + doors + " portas)";
    }
}
