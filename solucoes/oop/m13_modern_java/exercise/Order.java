package oop.m13_modern_java.exercise;

import java.util.ArrayList;
import java.util.List;

/** Solução do exercício 13.1 (parte 2). */
public class Order {

    private final String id;
    private OrderStatus status;
    private final List<OrderStatus> history = new ArrayList<>();

    public Order(String id) {
        this.id = id;
        this.status = OrderStatus.CREATED;
        history.add(status);
    }

    public void advanceTo(OrderStatus next) {
        if (!status.canTransitionTo(next)) {
            throw new IllegalStateException("Transição inválida: " + status.getLabel() + " -> " + next.getLabel());
        }
        status = next;
        history.add(next);
    }

    public String getId() {
        return id;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public List<OrderStatus> getHistory() {
        return List.copyOf(history);
    }
}
