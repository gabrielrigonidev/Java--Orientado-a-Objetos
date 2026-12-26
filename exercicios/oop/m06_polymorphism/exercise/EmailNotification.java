package oop.m06_polymorphism.exercise;

/**
 * Exercício 6.1 (parte 2) — E-mail
 *
 * format(): "E-mail para ana@exemplo.com | Assunto | mensagem"
 */
public class EmailNotification extends Notification {

    private final String email;
    private final String subject;

    public EmailNotification(String email, String subject, String message) {
        super(message);
        // TODO
        throw new UnsupportedOperationException("TODO: construtor de EmailNotification");
    }

    // TODO: sobrescrever format()
}
