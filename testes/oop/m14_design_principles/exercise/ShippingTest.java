package oop.m14_design_principles.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("Aula 14 · Exercício 14.1 · Refatorar frete para Strategy")
class ShippingTest {

    private final LegacyShippingCalculator legacy = new LegacyShippingCalculator();

    private static final double[] WEIGHTS = {0.3, 1.0, 1.01, 2.5, 10, 37.2};
    private static final double[] DISTANCES = {0, 1, 15.5, 120, 980};

    /**
     * Rede de segurança da refatoração: para vários pesos e distâncias,
     * o código novo precisa dar EXATAMENTE o mesmo resultado do legado.
     */
    @Test
    @DisplayName("mesmos resultados do legado para STANDARD, EXPRESS e PICKUP")
    void sameResultsAsLegacy() {
        Map<String, ShippingPolicy> policies = Map.of(
                "STANDARD", new StandardShipping(),
                "EXPRESS", new ExpressShipping(),
                "PICKUP", new PickupShipping());
        policies.forEach((type, policy) -> {
            ShippingCalculator calculator = new ShippingCalculator(policy);
            for (double w : WEIGHTS) {
                for (double d : DISTANCES) {
                    assertEquals(legacy.cost(type, w, d), calculator.quote(w, d), 1e-9,
                            type + " com " + w + " kg e " + d + " km");
                }
            }
        });
    }

    @Test
    @DisplayName("frete novo entra sem mudar a calculadora (lambda)")
    void newPolicyWithoutChangingCalculator() {
        ShippingPolicy sameDay = (weight, distance) -> 40 + distance;
        assertEquals(55.0, new ShippingCalculator(sameDay).quote(3, 15), 1e-9);
    }

    @Test
    @DisplayName("validações: policy null, peso não positivo, distância negativa")
    void validation() {
        assertThrows(IllegalArgumentException.class, () -> new ShippingCalculator(null));
        ShippingCalculator calculator = new ShippingCalculator(new ExpressShipping());
        assertThrows(IllegalArgumentException.class, () -> calculator.quote(0, 10));
        assertThrows(IllegalArgumentException.class, () -> calculator.quote(2, -1));
    }
}
