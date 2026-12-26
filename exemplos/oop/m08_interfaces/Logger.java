package oop.m08_interfaces;

/**
 * Interface com um método abstrato, métodos default e um método static.
 *
 * Como só tem UM método abstrato, é uma interface funcional: pode ser implementada com lambda.
 */
@FunctionalInterface
public interface Logger {

    void log(String message);

    // default: implementação pronta que quem implementa ganha de graça (e pode sobrescrever).
    default void info(String message) {
        log("INFO  " + message);
    }

    default void error(String message) {
        log("ERROR " + message);
    }

    // static: chamado pela interface (Logger.console()), não por um objeto.
    static Logger console() {
        return message -> System.out.println(message);
    }
}
