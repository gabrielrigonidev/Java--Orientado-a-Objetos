package oop.m08_interfaces.exercise;

import java.util.List;

/** Solução do exercício 8.2 (parte 3). */
public class TaxCalculator {

    public double totalTax(List<Taxable> items) {
        double total = 0;
        for (Taxable item : items) {
            total += item.taxAmount();
        }
        return total;
    }
}
