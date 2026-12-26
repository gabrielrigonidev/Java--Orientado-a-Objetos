package oop.m08_interfaces.exercise;

/** Solução do exercício 8.2 (parte 1). */
public class Product implements Taxable {

    static final double TAX_RATE = 0.10;

    private final String name;
    private final double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public double taxAmount() {
        return price * TAX_RATE;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}
