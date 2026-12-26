package oop.m14_design_principles.exercise;

/**
 * Exercício 14.1 (parte 4) — Calculadora que recebe a estratégia pelo construtor
 *
 * - Construtor: policy null → IllegalArgumentException.
 * - quote(weightKg, distanceKm): peso <= 0 ou distância < 0 → IllegalArgumentException.
 *   Senão, delega para a policy.
 *
 * Nenhum if sobre "tipo de frete" aqui. Frete novo = classe nova (ou lambda), sem mexer nesta classe.
 */
public class ShippingCalculator {

    private final ShippingPolicy policy;

    public ShippingCalculator(ShippingPolicy policy) {
        // TODO
        throw new UnsupportedOperationException("TODO: construtor de ShippingCalculator");
    }

    public double quote(double weightKg, double distanceKm) {
        // TODO
        throw new UnsupportedOperationException("TODO: ShippingCalculator.quote()");
    }
}
