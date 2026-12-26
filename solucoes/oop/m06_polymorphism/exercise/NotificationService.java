package oop.m06_polymorphism.exercise;

import java.util.ArrayList;
import java.util.List;

/** Solução do exercício 6.1 (parte 4). */
public class NotificationService {

    public List<String> sendAll(List<Notification> notifications) {
        List<String> sent = new ArrayList<>();
        for (Notification notification : notifications) {
            sent.add(notification.format());   // cada objeto responde do seu jeito
        }
        return sent;
    }
}
