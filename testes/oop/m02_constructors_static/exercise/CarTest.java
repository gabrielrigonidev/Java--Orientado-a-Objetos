package oop.m02_constructors_static.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Aula 02 · Exercício 2.1 · Car")
class CarTest {

    @Test
    @DisplayName("construtor guarda marca e modelo; carro nasce desligado e parado")
    void constructor() {
        Car car = new Car("Honda", "Civic");
        assertEquals("Honda", car.brand);
        assertEquals("Civic", car.model);
        assertEquals(0, car.speed);
        assertFalse(car.on);
    }

    @Test
    @DisplayName("desligado, acelerar não faz nada")
    void cannotAccelerateWhenOff() {
        Car car = new Car("Fiat", "Uno");
        car.accelerate(50);
        assertEquals(0, car.speed);
    }

    @Test
    @DisplayName("acelerar soma, mas não passa de MAX_SPEED")
    void accelerateUpToMaxSpeed() {
        Car car = new Car("Fiat", "Uno");
        car.turnOn();
        car.accelerate(60);
        assertEquals(60, car.speed);
        car.accelerate(500);
        assertEquals(Car.MAX_SPEED, car.speed);
    }

    @Test
    @DisplayName("frear diminui, mas não fica negativo")
    void brakeDownToZero() {
        Car car = new Car("Fiat", "Uno");
        car.turnOn();
        car.accelerate(100);
        car.brake(30);
        assertEquals(70, car.speed);
        car.brake(1000);
        assertEquals(0, car.speed);
    }

    @Test
    @DisplayName("valores negativos são ignorados")
    void negativeValuesAreIgnored() {
        Car car = new Car("Fiat", "Uno");
        car.turnOn();
        car.accelerate(40);
        car.accelerate(-10);
        car.brake(-10);
        assertEquals(40, car.speed);
    }

    @Test
    @DisplayName("só desliga parado")
    void turnOffOnlyWhenStopped() {
        Car car = new Car("Fiat", "Uno");
        car.turnOn();
        car.accelerate(20);
        car.turnOff();
        assertTrue(car.on, "andando, o carro não pode desligar");
        car.brake(20);
        car.turnOff();
        assertFalse(car.on);
    }
}
