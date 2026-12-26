package oop.m04_relationships.exercise;

import java.util.ArrayList;
import java.util.List;

/** Solução do exercício 4.1 (parte 2). */
public class ShoppingCart {

    private final List<CartItem> items = new ArrayList<>();

    public void add(Product product, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantidade precisa ser positiva: " + quantity);
        }
        CartItem existing = find(product);
        if (existing != null) {
            existing.increase(quantity);
        } else {
            items.add(new CartItem(product, quantity));
        }
    }

    public boolean remove(Product product) {
        CartItem existing = find(product);
        if (existing == null) {
            return false;
        }
        items.remove(existing);
        return true;
    }

    public double total() {
        double total = 0;
        for (CartItem item : items) {
            total += item.subtotal();
        }
        return total;
    }

    public int itemCount() {
        int count = 0;
        for (CartItem item : items) {
            count += item.getQuantity();
        }
        return count;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public List<CartItem> getItems() {
        return List.copyOf(items);
    }

    private CartItem find(Product product) {
        for (CartItem item : items) {
            if (item.getProduct() == product) {
                return item;
            }
        }
        return null;
    }
}
