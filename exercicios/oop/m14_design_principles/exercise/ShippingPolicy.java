package oop.m14_design_principles.exercise;

/** Pronto: a estratégia de cálculo de frete. */
@FunctionalInterface
public interface ShippingPolicy {

    double cost(double weightKg, double distanceKm);
}
