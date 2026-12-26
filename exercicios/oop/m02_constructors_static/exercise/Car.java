package oop.m02_constructors_static.exercise;

/**
 * Exercício 2.1 — Carro
 *
 * Regras:
 * - O construtor recebe marca e modelo. Todo carro nasce desligado e parado (velocidade 0).
 * - accelerate(amount): só funciona com o carro ligado. Soma amount à velocidade, sem passar de MAX_SPEED.
 *   Valores negativos são ignorados.
 * - brake(amount): diminui a velocidade, sem ficar abaixo de 0. Valores negativos são ignorados.
 * - turnOff(): só desliga se o carro estiver parado. Andando, o pedido é ignorado.
 *
 * <pre>
 * Car car = new Car("Honda", "Civic");
 * car.accelerate(50);   // desligado: continua 0
 * car.turnOn();
 * car.accelerate(150);
 * car.accelerate(100);  // 180, não 250
 * car.brake(200);       // 0, não -20
 * </pre>
 *
 * Teste: testes/oop/m02_constructors_static/exercise/CarTest.java
 */
public class Car {

    static final int MAX_SPEED = 180;

    String brand;
    String model;
    int speed;
    boolean on;

    Car(String brand, String model) {
        // TODO: guardar marca e modelo (atenção ao this)
        throw new UnsupportedOperationException("TODO: construtor de Car");
    }

    void turnOn() {
        // TODO
        throw new UnsupportedOperationException("TODO: Car.turnOn()");
    }

    void turnOff() {
        // TODO: só desliga parado
        throw new UnsupportedOperationException("TODO: Car.turnOff()");
    }

    void accelerate(int amount) {
        // TODO: dica: Math.min(a, b) devolve o menor dos dois
        throw new UnsupportedOperationException("TODO: Car.accelerate()");
    }

    void brake(int amount) {
        // TODO: dica: Math.max(a, b) devolve o maior dos dois
        throw new UnsupportedOperationException("TODO: Car.brake()");
    }
}
