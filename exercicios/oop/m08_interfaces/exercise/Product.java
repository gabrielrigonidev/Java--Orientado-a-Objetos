package oop.m08_interfaces.exercise;

/**
 * Exercício 8.2 (parte 1) — Produto paga 10% de imposto sobre o preço.
 * Repare: Product e Service não têm nada em comum na herança. O que os une é o contrato Taxable.
 */
public class Product implements Taxable {

    private final String name;
    private final double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public double taxAmount() {
        // TODO
        throw new UnsupportedOperationException("TODO: Product.taxAmount()");
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}
