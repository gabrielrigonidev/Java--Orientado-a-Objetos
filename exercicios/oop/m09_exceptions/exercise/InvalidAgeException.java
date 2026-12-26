package oop.m09_exceptions.exercise;

/** Classe pronta. Unchecked: idade inválida é erro de entrada, não algo que o compilador deva forçar a tratar. */
public class InvalidAgeException extends RuntimeException {

    public InvalidAgeException(String message) {
        super(message);
    }

    public InvalidAgeException(String message, Throwable cause) {
        super(message, cause);
    }
}
