package oop.m14_design_principles.exercise;

/** Solução do exercício 14.1 (parte 4). */
public class ShippingCalculator {

    private final ShippingPolicy policy;

    public ShippingCalculator(ShippingPolicy policy) {
        if (policy == null) {
            throw new IllegalArgumentException("Política de frete é obrigatória");
        }
        this.policy = policy;
    }

    public double quote(double weightKg, double distanceKm) {
        if (weightKg <= 0) {
            throw new IllegalArgumentException("Peso precisa ser positivo: " + weightKg);
        }
        if (distanceKm < 0) {
            throw new IllegalArgumentException("Distância não pode ser negativa: " + distanceKm);
        }
        return policy.cost(weightKg, distanceKm);
    }
}
