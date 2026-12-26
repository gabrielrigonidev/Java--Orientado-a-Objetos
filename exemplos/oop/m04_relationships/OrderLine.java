package oop.m04_relationships;

/**
 * Parte de um Order. O construtor é package-private: só o Order (mesmo pacote) cria linhas.
 * Uma linha não faz sentido sozinha, sem o pedido.
 */
public class OrderLine {

    private final Product product;
    private final int quantity;

    OrderLine(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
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
