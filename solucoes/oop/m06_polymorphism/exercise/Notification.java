package oop.m06_polymorphism.exercise;

/** Solução do exercício 6.1 (parte 1). */
public class Notification {

    private final String message;

    public Notification(String message) {
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("Mensagem é obrigatória");
        }
        this.message = message;
    }

    public String format() {
        return "[NOTIFICAÇÃO] " + message;
    }

    public String getMessage() {
        return message;
    }
}
