package oop.m02_constructors_static.exercise;

/** Solução do exercício 2.2. */
public class Ticket {

    static final double DEFAULT_PRICE = 50.0;

    private static int nextId = 1;
    private static int issued = 0;

    int id;
    String event;
    double price;

    Ticket(String event) {
        this(event, DEFAULT_PRICE);
    }

    Ticket(String event, double price) {
        this.event = event;
        this.price = price;
        this.id = nextId++;   // usa o valor atual e depois incrementa
        issued++;
    }

    static int issuedCount() {
        return issued;
    }

    double finalPrice() {
        return price;
    }

    double finalPrice(boolean halfPrice) {
        return halfPrice ? finalPrice() / 2 : finalPrice();
    }
}
