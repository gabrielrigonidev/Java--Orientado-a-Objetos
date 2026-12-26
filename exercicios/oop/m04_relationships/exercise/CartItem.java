package oop.m04_relationships.exercise;

/**
 * Exercício 4.1 (parte 1) — Item do carrinho
 *
 * Parte do carrinho (composição): quem cria itens é o ShoppingCart. Por isso o construtor
 * e increase() são package-private.
 */
public class CartItem {

    private final Product product;
    private int quantity;

    CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    void increase(int amount) {
        // TODO
        throw new UnsupportedOperationException("TODO: CartItem.increase()");
    }

    public double subtotal() {
        // TODO: preço do produto x quantidade
        throw new UnsupportedOperationException("TODO: CartItem.subtotal()");
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }
}
