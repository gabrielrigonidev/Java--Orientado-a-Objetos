package oop.m13_modern_java.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static oop.m13_modern_java.exercise.OrderStatus.CANCELLED;
import static oop.m13_modern_java.exercise.OrderStatus.CREATED;
import static oop.m13_modern_java.exercise.OrderStatus.DELIVERED;
import static oop.m13_modern_java.exercise.OrderStatus.PAID;
import static oop.m13_modern_java.exercise.OrderStatus.SHIPPED;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Aula 13 · Exercício 13.1 · OrderStatus (enum) e Order")
class OrderTest {

    @Test
    @DisplayName("transições permitidas")
    void allowedTransitions() {
        assertTrue(CREATED.canTransitionTo(PAID));
        assertTrue(CREATED.canTransitionTo(CANCELLED));
        assertTrue(PAID.canTransitionTo(SHIPPED));
        assertTrue(PAID.canTransitionTo(CANCELLED));
        assertTrue(SHIPPED.canTransitionTo(DELIVERED));
    }

    @Test
    @DisplayName("transições proibidas")
    void forbiddenTransitions() {
        assertFalse(CREATED.canTransitionTo(SHIPPED));
        assertFalse(PAID.canTransitionTo(CREATED));
        assertFalse(SHIPPED.canTransitionTo(CANCELLED));
        assertFalse(CREATED.canTransitionTo(CREATED));
        for (OrderStatus next : OrderStatus.values()) {
            assertFalse(DELIVERED.canTransitionTo(next));
            assertFalse(CANCELLED.canTransitionTo(next));
        }
    }

    @Test
    @DisplayName("isFinal só para entregue e cancelado")
    void isFinal() {
        assertTrue(DELIVERED.isFinal());
        assertTrue(CANCELLED.isFinal());
        assertFalse(CREATED.isFinal());
        assertFalse(PAID.isFinal());
        assertFalse(SHIPPED.isFinal());
    }

    @Test
    @DisplayName("pedido percorre o fluxo e guarda o histórico")
    void happyPath() {
        Order order = new Order("P-1");
        assertEquals(CREATED, order.getStatus());
        order.advanceTo(PAID);
        order.advanceTo(SHIPPED);
        order.advanceTo(DELIVERED);
        assertEquals(DELIVERED, order.getStatus());
        assertEquals(List.of(CREATED, PAID, SHIPPED, DELIVERED), order.getHistory());
    }

    @Test
    @DisplayName("transição inválida lança IllegalStateException com os labels e não muda nada")
    void invalidTransition() {
        Order order = new Order("P-2");
        order.advanceTo(PAID);
        IllegalStateException e = assertThrows(IllegalStateException.class, () -> order.advanceTo(CREATED));
        assertEquals("Transição inválida: Pago -> Criado", e.getMessage());
        assertEquals(PAID, order.getStatus());
        assertEquals(List.of(CREATED, PAID), order.getHistory());
    }

    @Test
    @DisplayName("histórico devolvido não pode ser alterado")
    void historyIsImmutable() {
        Order order = new Order("P-3");
        assertThrows(UnsupportedOperationException.class, () -> order.getHistory().add(DELIVERED));
    }
}
