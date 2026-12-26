package oop.m06_polymorphism.exercise;

/**
 * Exercício 6.1 (parte 1) — Notificação genérica
 *
 * - Mensagem obrigatória (null ou em branco → IllegalArgumentException).
 * - format(): "[NOTIFICAÇÃO] " + mensagem.
 *
 * Teste: testes/oop/m06_polymorphism/exercise/NotificationServiceTest.java
 */
public class Notification {

    private final String message;

    public Notification(String message) {
        // TODO
        throw new UnsupportedOperationException("TODO: construtor de Notification");
    }

    public String format() {
        // TODO
        throw new UnsupportedOperationException("TODO: Notification.format()");
    }

    public String getMessage() {
        return message;
    }
}
