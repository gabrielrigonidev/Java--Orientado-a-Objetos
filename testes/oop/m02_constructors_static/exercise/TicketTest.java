package oop.m02_constructors_static.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/*
 * O contador é static: ele continua contando entre um teste e outro.
 * Por isso os testes comparam valores relativos (antes x depois), nunca "o id tem que ser 1".
 */
@DisplayName("Aula 02 · Exercício 2.2 · Ticket")
class TicketTest {

    @Test
    @DisplayName("construtor com só o evento usa DEFAULT_PRICE")
    void defaultPrice() {
        Ticket ticket = new Ticket("Show");
        assertEquals("Show", ticket.event);
        assertEquals(Ticket.DEFAULT_PRICE, ticket.price, 1e-9);
    }

    @Test
    @DisplayName("ids são sequenciais")
    void sequentialIds() {
        Ticket first = new Ticket("Cinema", 30.0);
        Ticket second = new Ticket("Cinema", 30.0);
        assertEquals(first.id + 1, second.id);
    }

    @Test
    @DisplayName("issuedCount() aumenta 1 por ingresso, venha de qual construtor vier")
    void issuedCountIsShared() {
        int before = Ticket.issuedCount();
        new Ticket("A");
        new Ticket("B", 10.0);
        assertEquals(before + 2, Ticket.issuedCount());
    }

    @Test
    @DisplayName("finalPrice(true) é meia-entrada")
    void halfPrice() {
        Ticket ticket = new Ticket("Teatro", 80.0);
        assertEquals(80.0, ticket.finalPrice(), 1e-9);
        assertEquals(80.0, ticket.finalPrice(false), 1e-9);
        assertEquals(40.0, ticket.finalPrice(true), 1e-9);
    }
}
