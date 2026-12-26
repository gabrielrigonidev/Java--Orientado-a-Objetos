package oop.m08_interfaces.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Aula 08 · Exercício 8.2 · Taxable")
class TaxCalculatorTest {

    @Test
    @DisplayName("produto paga 10% do preço")
    void productTax() {
        assertEquals(15.0, new Product("Fone", 150).taxAmount(), 1e-9);
    }

    @Test
    @DisplayName("serviço paga 5% de horas x valor da hora")
    void serviceTax() {
        assertEquals(20.0, new Service("Consultoria", 4, 100).taxAmount(), 1e-9);
    }

    @Test
    @DisplayName("totalTax() soma classes sem nenhuma relação de herança")
    void totalTax() {
        List<Taxable> items = List.of(
                new Product("Fone", 150),
                new Service("Consultoria", 4, 100),
                () -> 1.0);   // e até uma lambda
        assertEquals(36.0, new TaxCalculator().totalTax(items), 1e-9);
        assertEquals(0.0, new TaxCalculator().totalTax(List.of()), 1e-9);
    }
}
