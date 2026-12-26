package oop.m02_constructors_static.exercise;

/**
 * Exercício 2.2 — Ingresso com numeração automática
 *
 * Regras:
 * - Cada ingresso criado recebe um id sequencial: o primeiro 1, o segundo 2, e assim por diante.
 *   O id vem de um contador static que pertence à classe, não a cada ingresso.
 * - Ticket(event) usa DEFAULT_PRICE. Ticket(event, price) usa o preço informado.
 *   O construtor de um parâmetro deve chamar o outro com this(...).
 * - Ticket.issuedCount() devolve quantos ingressos já foram emitidos.
 * - finalPrice() devolve o preço cheio. finalPrice(true) devolve meia-entrada (50%).
 *
 * <pre>
 * Ticket a = new Ticket("Show");          // id 1, preço 50.0
 * Ticket b = new Ticket("Teatro", 80.0);  // id 2
 * b.finalPrice(true);                     // 40.0
 * Ticket.issuedCount();                   // 2
 * </pre>
 *
 * Teste: testes/oop/m02_constructors_static/exercise/TicketTest.java
 */
public class Ticket {

    static final double DEFAULT_PRICE = 50.0;

    // TODO: criar o(s) atributo(s) static que você precisar para numerar e contar os ingressos

    int id;
    String event;
    double price;

    Ticket(String event) {
        // TODO: chamar o outro construtor com this(...)
        throw new UnsupportedOperationException("TODO: construtor Ticket(event)");
    }

    Ticket(String event, double price) {
        // TODO: guardar os dados e gerar o id
        throw new UnsupportedOperationException("TODO: construtor Ticket(event, price)");
    }

    static int issuedCount() {
        // TODO
        throw new UnsupportedOperationException("TODO: Ticket.issuedCount()");
    }

    double finalPrice() {
        // TODO
        throw new UnsupportedOperationException("TODO: Ticket.finalPrice()");
    }

    double finalPrice(boolean halfPrice) {
        // TODO: reaproveite finalPrice()
        throw new UnsupportedOperationException("TODO: Ticket.finalPrice(halfPrice)");
    }
}
