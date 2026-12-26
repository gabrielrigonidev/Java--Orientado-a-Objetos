package oop.m14_design_principles.exercise;

/** Solução do exercício 14.1 (parte 1). */
public class StandardShipping implements ShippingPolicy {

    static final double LIGHT_PACKAGE_PRICE = 12.0;

    @Override
    public double cost(double weightKg, double distanceKm) {
        if (weightKg <= 1) {
            return LIGHT_PACKAGE_PRICE;
        }
        return 10 + weightKg * 0.5 + distanceKm * 0.1;
    }
}
