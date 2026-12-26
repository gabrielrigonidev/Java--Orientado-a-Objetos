package oop.m13_modern_java.exercise;

/**
 * Exercício 13.1 (parte 1) — Status de pedido com regras de transição
 *
 * Fluxo permitido:
 *   CREATED  -> PAID ou CANCELLED
 *   PAID     -> SHIPPED ou CANCELLED
 *   SHIPPED  -> DELIVERED
 *   DELIVERED e CANCELLED são finais: não vão para lugar nenhum.
 *
 * - canTransitionTo(next): true se o fluxo permite ir deste status para next.
 * - isFinal(): true para DELIVERED e CANCELLED.
 *
 * Dica: switch (this) { case CREATED -> ...; }
 *
 * Teste: testes/oop/m13_modern_java/exercise/OrderTest.java
 */
public enum OrderStatus {

    CREATED("Criado"),
    PAID("Pago"),
    SHIPPED("Enviado"),
    DELIVERED("Entregue"),
    CANCELLED("Cancelado");

    private final String label;

    OrderStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public boolean canTransitionTo(OrderStatus next) {
        // TODO
        throw new UnsupportedOperationException("TODO: OrderStatus.canTransitionTo()");
    }

    public boolean isFinal() {
        // TODO
        throw new UnsupportedOperationException("TODO: OrderStatus.isFinal()");
    }
}
