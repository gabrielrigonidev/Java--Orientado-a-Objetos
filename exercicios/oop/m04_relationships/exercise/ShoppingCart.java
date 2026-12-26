package oop.m04_relationships.exercise;

import java.util.ArrayList;
import java.util.List;

/**
 * Exercício 4.1 (parte 2) — Carrinho de compras
 *
 * O carrinho é composto por CartItem: ele cria os itens; quem está fora só passa produto e quantidade.
 *
 * Regras:
 * - add(product, quantity): quantity <= 0 → IllegalArgumentException.
 *   Se o MESMO produto (mesmo objeto, compare com ==) já está no carrinho, soma a quantidade
 *   no item existente em vez de criar outro.
 * - remove(product): tira o item desse produto. Devolve true se havia.
 * - total(): soma dos subtotais.
 * - itemCount(): soma das quantidades (2 teclados + 1 mouse = 3).
 * - getItems(): cópia que não aceita alterações.
 *
 * Teste: testes/oop/m04_relationships/exercise/ShoppingCartTest.java
 */
public class ShoppingCart {

    private final List<CartItem> items = new ArrayList<>();

    public void add(Product product, int quantity) {
        // TODO
        throw new UnsupportedOperationException("TODO: ShoppingCart.add()");
    }

    public boolean remove(Product product) {
        // TODO
        throw new UnsupportedOperationException("TODO: ShoppingCart.remove()");
    }

    public double total() {
        // TODO
        throw new UnsupportedOperationException("TODO: ShoppingCart.total()");
    }

    public int itemCount() {
        // TODO
        throw new UnsupportedOperationException("TODO: ShoppingCart.itemCount()");
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public List<CartItem> getItems() {
        // TODO
        throw new UnsupportedOperationException("TODO: ShoppingCart.getItems()");
    }
}
