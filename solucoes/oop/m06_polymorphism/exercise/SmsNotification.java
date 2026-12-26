package oop.m06_polymorphism.exercise;

/** Solução do exercício 6.1 (parte 3). */
public class SmsNotification extends Notification {

    static final int MAX_LENGTH = 160;

    private final String phone;

    public SmsNotification(String phone, String message) {
        super(message);
        this.phone = phone;
    }

    @Override
    public String format() {
        String text = getMessage();
        if (text.length() > MAX_LENGTH) {
            text = text.substring(0, MAX_LENGTH - 3) + "...";
        }
        return "SMS para " + phone + ": " + text;
    }
}
