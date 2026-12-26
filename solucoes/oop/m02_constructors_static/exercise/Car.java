package oop.m02_constructors_static.exercise;

/** Solução do exercício 2.1. */
public class Car {

    static final int MAX_SPEED = 180;

    String brand;
    String model;
    int speed;
    boolean on;

    Car(String brand, String model) {
        this.brand = brand;
        this.model = model;
        // speed e on já começam com 0 e false (valores padrão), mas deixar explícito ajuda quem lê
        this.speed = 0;
        this.on = false;
    }

    void turnOn() {
        on = true;
    }

    void turnOff() {
        if (speed == 0) {
            on = false;
        }
    }

    void accelerate(int amount) {
        if (!on || amount < 0) {
            return;
        }
        speed = Math.min(speed + amount, MAX_SPEED);
    }

    void brake(int amount) {
        if (amount < 0) {
            return;
        }
        speed = Math.max(speed - amount, 0);
    }
}
