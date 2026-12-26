package oop.m06_polymorphism.exercise;

/** Solução do exercício 6.1 (parte 2). */
public class EmailNotification extends Notification {

    private final String email;
    private final String subject;

    public EmailNotification(String email, String subject, String message) {
        super(message);
        this.email = email;
        this.subject = subject;
    }

    @Override
    public String format() {
        return "E-mail para " + email + " | " + subject + " | " + getMessage();
    }
}
