package oop.m04_relationships.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Aula 04 · Exercício 4.1 · ShoppingCart")
class ShoppingCartTest {

    private final Product keyboard = new Product("Teclado", 150.0);
    private final Product mouse = new Product("Mouse", 80.0);

    @Test
    @DisplayName("subtotal do item é preço x quantidade")
    void subtotal() {
        ShoppingCart cart = new ShoppingCart();
        cart.add(mouse, 3);
        assertEquals(240.0, cart.getItems().get(0).subtotal(), 1e-9);
    }

    @Test
    @DisplayName("total soma os subtotais e itemCount soma as quantidades")
    void totalAndCount() {
        ShoppingCart cart = new ShoppingCart();
        cart.add(keyboard, 2);
        cart.add(mouse, 1);
        assertEquals(380.0, cart.total(), 1e-9);
        assertEquals(3, cart.itemCount());
    }

    @Test
    @DisplayName("adicionar o mesmo produto soma no item existente")
    void sameProductMergesQuantity() {
        ShoppingCart cart = new ShoppingCart();
        cart.add(mouse, 1);
        cart.add(mouse, 2);
        List<CartItem> items = cart.getItems();
        assertEquals(1, items.size());
        assertSame(mouse, items.get(0).getProduct());
        assertEquals(3, items.get(0).getQuantity());
    }

    @Test
    @DisplayName("quantidade zero ou negativa é recusada")
    void invalidQuantity() {
        ShoppingCart cart = new ShoppingCart();
        assertThrows(IllegalArgumentException.class, () -> cart.add(mouse, 0));
        assertThrows(IllegalArgumentException.class, () -> cart.add(mouse, -1));
        assertTrue(cart.isEmpty());
    }

    @Test
    @DisplayName("remove o item do produto e devolve se havia")
    void remove() {
        ShoppingCart cart = new ShoppingCart();
        cart.add(keyboard, 1);
        cart.add(mouse, 1);
        assertTrue(cart.remove(keyboard));
        assertFalse(cart.remove(keyboard));
        assertEquals(80.0, cart.total(), 1e-9);
    }

    @Test
    @DisplayName("getItems() não permite alterar o carrinho")
    void itemsAreProtected() {
        ShoppingCart cart = new ShoppingCart();
        cart.add(mouse, 1);
        assertThrows(UnsupportedOperationException.class, () -> cart.getItems().clear());
        assertEquals(1, cart.itemCount());
    }
}
