package oop.m14_design_principles.exercise;

/** Pronto: abstração do envio de mensagens (e-mail, SMS...). */
public interface NotificationSender {

    void send(String to, String message);
}
