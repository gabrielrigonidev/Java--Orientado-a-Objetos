package oop.m08_interfaces.exercise;

/**
 * Contrato pronto. Qualquer forma de pagamento sabe dizer quanto o cliente paga no final.
 *
 * Tem um único método abstrato, então também pode ser implementada com lambda.
 */
@FunctionalInterface
public interface PaymentMethod {

    /** Valor final a pagar, já com juros, taxas ou descontos. */
    double finalAmount(double amount);

    /** Nome para o recibo. Por padrão, o nome da classe. As implementações podem sobrescrever. */
    default String name() {
        return getClass().getSimpleName();
    }
}
