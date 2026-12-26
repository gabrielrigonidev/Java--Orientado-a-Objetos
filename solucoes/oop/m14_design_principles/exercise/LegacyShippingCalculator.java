package oop.m14_design_principles.exercise;

/**
 * Código legado (PRONTO, não mexa). Funciona, mas cada tipo de frete novo obriga a editar este método.
 * O exercício 14.1 reescreve isto com Strategy, mantendo exatamente os mesmos resultados.
 */
public class LegacyShippingCalculator {

    public double cost(String type, double weightKg, double distanceKm) {
        if (type.equals("STANDARD")) {
            if (weightKg <= 1) {
                return 12.0;
            }
            return 10 + weightKg * 0.5 + distanceKm * 0.1;
        } else if (type.equals("EXPRESS")) {
            return 25 + weightKg * 0.8 + distanceKm * 0.2;
        } else if (type.equals("PICKUP")) {
            return 0;
        }
        throw new IllegalArgumentException("Tipo de frete desconhecido: " + type);
    }
}
