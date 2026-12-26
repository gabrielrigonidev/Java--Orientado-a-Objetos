package oop.m02_constructors_static;

/**
 * Por que existem "static factory methods"?
 *
 * Não dá para ter dois construtores Temperature(double celsius) e Temperature(double fahrenheit):
 * a assinatura é a mesma (um double). Métodos static com nomes diferentes resolvem isso e ainda
 * deixam a chamada autoexplicativa: Temperature.ofFahrenheit(98.6).
 */
public class Temperature {

    final double celsius;

    // Construtor private: quem está fora da classe é obrigado a usar as fábricas.
    private Temperature(double celsius) {
        this.celsius = celsius;
    }

    static Temperature ofCelsius(double celsius) {
        return new Temperature(celsius);
    }

    static Temperature ofFahrenheit(double fahrenheit) {
        return new Temperature((fahrenheit - 32) * 5 / 9);
    }

    double toFahrenheit() {
        return celsius * 9 / 5 + 32;
    }
}
