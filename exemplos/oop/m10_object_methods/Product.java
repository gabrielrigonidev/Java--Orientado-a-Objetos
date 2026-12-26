package oop.m10_object_methods;

/**
 * Comparable define a ORDEM NATURAL de um tipo: aqui, produtos são ordenados pelo preço.
 * compareTo devolve negativo (este vem antes), zero (empate) ou positivo (este vem depois).
 */
public class Product implements Comparable<Product> {

    private final String name;
    private final double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public int compareTo(Product other) {
        return Double.compare(this.price, other.price);   // nunca faça (int) (this.price - other.price)
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return name + " R$ " + price;
    }
}
