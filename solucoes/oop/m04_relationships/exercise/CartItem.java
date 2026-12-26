package oop.m04_relationships.exercise;

/** Solução do exercício 4.1 (parte 1). */
public class CartItem {

    private final Product product;
    private int quantity;

    CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    void increase(int amount) {
        quantity += amount;
    }

    public double subtotal() {
        return product.getPrice() * quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }
}
