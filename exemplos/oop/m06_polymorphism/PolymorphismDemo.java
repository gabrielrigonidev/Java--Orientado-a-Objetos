package oop.m06_polymorphism;

public class PolymorphismDemo {

    public static void main(String[] args) {
        // Upcasting: a variável é do supertipo, o objeto é da subclasse. É automático.
        Content java = new Course("Java básico", 8);
        Content spring = new Course("Spring Boot", 12);
        Content career = new Mentorship("Carreira", "Paula");

        // Despacho dinâmico: o método que roda é escolhido pelo tipo do OBJETO, não da variável.
        System.out.println(java.getTitle() + ": " + java.xp() + " XP");      // 80.0
        System.out.println(career.getTitle() + ": " + career.xp() + " XP");  // 30.0

        Developer dev = new Developer("Gabriel");
        dev.complete(java);
        dev.complete(spring);
        dev.complete(career);
        System.out.println(dev.getName() + " tem " + dev.totalXp() + " XP"); // 230.0

        // career.getMentor();  // não compila: a variável é Content, e Content não tem getMentor()

        // Downcasting: voltar para o tipo específico. Confira antes com instanceof.
        // Pattern matching (Java 16+): testa e já declara a variável m do tipo certo.
        if (career instanceof Mentorship m) {
            System.out.println("Mentor: " + m.getMentor());
        }

        // Downcasting errado compila, mas explode na execução.
        try {
            Mentorship wrong = (Mentorship) java;   // java aponta para um Course
            System.out.println(wrong.getMentor());
        } catch (ClassCastException e) {
            System.out.println("ClassCastException: um Course não é uma Mentorship");
        }
    }
}
