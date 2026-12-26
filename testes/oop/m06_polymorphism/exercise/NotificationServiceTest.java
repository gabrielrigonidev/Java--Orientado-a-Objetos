package oop.m06_polymorphism.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Aula 06 · Exercício 6.1 · Notificações polimórficas")
class NotificationServiceTest {

    @Test
    @DisplayName("notificação genérica")
    void plainNotification() {
        assertEquals("[NOTIFICAÇÃO] Pedido enviado", new Notification("Pedido enviado").format());
    }

    @Test
    @DisplayName("mensagem obrigatória, inclusive nas subclasses")
    void messageIsRequired() {
        assertThrows(IllegalArgumentException.class, () -> new Notification(" "));
        assertThrows(IllegalArgumentException.class, () -> new SmsNotification("119", null));
    }

    @Test
    @DisplayName("e-mail")
    void email() {
        Notification n = new EmailNotification("ana@exemplo.com", "Boas-vindas", "Olá, Ana!");
        assertEquals("E-mail para ana@exemplo.com | Boas-vindas | Olá, Ana!", n.format());
    }

    @Test
    @DisplayName("SMS curto não é cortado")
    void shortSms() {
        Notification n = new SmsNotification("11999990000", "Seu código é 1234");
        assertEquals("SMS para 11999990000: Seu código é 1234", n.format());
    }

    @Test
    @DisplayName("SMS longo é cortado em 160 caracteres terminando com '...'")
    void longSms() {
        String longMessage = "x".repeat(200);
        String formatted = new SmsNotification("119", longMessage).format();
        String text = formatted.substring("SMS para 119: ".length());
        assertEquals(160, text.length());
        assertTrue(text.endsWith("..."));
        assertEquals("x".repeat(157) + "...", text);
    }

    @Test
    @DisplayName("SMS com exatamente 160 caracteres não é cortado")
    void smsAtLimit() {
        String message = "y".repeat(160);
        assertEquals("SMS para 119: " + message, new SmsNotification("119", message).format());
    }

    @Test
    @DisplayName("sendAll() formata cada uma do seu jeito, na ordem")
    void sendAllMixed() {
        List<Notification> list = List.of(
                new Notification("A"),
                new EmailNotification("b@x.com", "Assunto", "B"),
                new SmsNotification("119", "C"));
        assertEquals(List.of(
                "[NOTIFICAÇÃO] A",
                "E-mail para b@x.com | Assunto | B",
                "SMS para 119: C"), new NotificationService().sendAll(list));
    }

    /** Um tipo que o NotificationService nunca viu. */
    static class PushNotification extends Notification {
        PushNotification(String message) {
            super(message);
        }

        @Override
        public String format() {
            return "PUSH: " + getMessage();
        }
    }

    @Test
    @DisplayName("um tipo novo funciona sem mudar o serviço (sem instanceof)")
    void newTypeWithoutChangingService() {
        List<String> sent = new NotificationService().sendAll(List.of(new PushNotification("Promoção!")));
        assertEquals(List.of("PUSH: Promoção!"), sent);
    }
}
