package oop.m06_polymorphism;

import java.util.List;

/**
 * Cheiro de código: cascata de instanceof decidindo o comportamento pelo tipo.
 * Muito comum em código que salva ou exibe "cada tipo de um jeito" com if/else if.
 */
public class InstanceofChainSmell {

    // ---------- ANTES ----------
    static class Training {
        final String language;
        Training(String language) { this.language = language; }
    }

    static class OnlineTraining extends Training {
        final String link;
        OnlineTraining(String language, String link) { super(language); this.link = link; }
    }

    static class InPersonTraining extends Training {
        final String room;
        InPersonTraining(String language, String room) { super(language); this.room = room; }
    }

    /** Cada tipo novo (híbrido, gravado...) obriga a mexer AQUI e em todo if parecido do sistema. */
    static String whereBefore(Training t) {
        if (t instanceof OnlineTraining online) {
            return "Online: " + online.link;
        } else if (t instanceof InPersonTraining inPerson) {
            return "Sala " + inPerson.room;
        }
        return "?";
    }

    // ---------- DEPOIS ----------
    static class Training2 {
        final String language;
        Training2(String language) { this.language = language; }
        String where() { return "a definir"; }
    }

    static class OnlineTraining2 extends Training2 {
        final String link;
        OnlineTraining2(String language, String link) { super(language); this.link = link; }
        @Override String where() { return "Online: " + link; }
    }

    static class InPersonTraining2 extends Training2 {
        final String room;
        InPersonTraining2(String language, String room) { super(language); this.room = room; }
        @Override String where() { return "Sala " + room; }
    }

    public static void main(String[] args) {
        System.out.println(whereBefore(new OnlineTraining("Java", "meet.example/java")));

        // Depois: cada objeto sabe responder. Um tipo novo só precisa sobrescrever where().
        List<Training2> trainings = List.of(
                new OnlineTraining2("Java", "meet.example/java"),
                new InPersonTraining2("PHP", "Lab 3"));
        for (Training2 t : trainings) {
            System.out.println(t.language + " -> " + t.where());
        }
    }
}
