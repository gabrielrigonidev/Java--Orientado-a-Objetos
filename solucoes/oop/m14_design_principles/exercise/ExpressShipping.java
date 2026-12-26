package oop.m14_design_principles.exercise;

/** Solução do exercício 14.1 (parte 2). */
public class ExpressShipping implements ShippingPolicy {

    @Override
    public double cost(double weightKg, double distanceKm) {
        return 25 + weightKg * 0.8 + distanceKm * 0.2;
    }
}
