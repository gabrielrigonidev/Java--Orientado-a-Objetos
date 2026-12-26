package oop.m06_polymorphism.exercise;

/**
 * Exercício 6.1 (parte 3) — SMS
 *
 * format(): "SMS para 11999990000: mensagem"
 * SMS tem limite: se a mensagem tiver mais de MAX_LENGTH caracteres, use os primeiros
 * (MAX_LENGTH - 3) e acrescente "...", para o texto ficar com exatamente MAX_LENGTH.
 * Dica: message.substring(0, n) devolve os n primeiros caracteres.
 */
public class SmsNotification extends Notification {

    static final int MAX_LENGTH = 160;

    private final String phone;

    public SmsNotification(String phone, String message) {
        super(message);
        // TODO
        throw new UnsupportedOperationException("TODO: construtor de SmsNotification");
    }

    // TODO: sobrescrever format()
}
