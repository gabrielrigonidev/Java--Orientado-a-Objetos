package oop.m13_modern_java.exercise;

import java.util.ArrayList;
import java.util.List;

/**
 * Exercício 13.1 (parte 2) — Pedido que respeita o fluxo de status
 *
 * - Nasce em CREATED. O histórico começa com [CREATED].
 * - advanceTo(next): se a transição é permitida, muda o status e acrescenta ao histórico.
 *   Se não é, lança IllegalStateException com a mensagem "Transição inválida: Pago -> Criado"
 *   (usando os labels) e nada muda.
 * - getHistory(): cópia imutável do histórico.
 */
public class Order {

    private final String id;
    private OrderStatus status;
    private final List<OrderStatus> history = new ArrayList<>();

    public Order(String id) {
        this.id = id;
        // TODO: status inicial e histórico
    }

    public void advanceTo(OrderStatus next) {
        // TODO
        throw new UnsupportedOperationException("TODO: Order.advanceTo()");
    }

    public String getId() {
        return id;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public List<OrderStatus> getHistory() {
        // TODO
        throw new UnsupportedOperationException("TODO: Order.getHistory()");
    }
}
