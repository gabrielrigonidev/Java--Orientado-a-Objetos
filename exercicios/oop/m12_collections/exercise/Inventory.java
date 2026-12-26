package oop.m12_collections.exercise;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * Exercício 12.1 — Controle de estoque
 *
 * Escolha bem cada coleção. Pode usar laços ou streams (tente os dois).
 *
 * - add(product): SKU repetido → IllegalArgumentException.
 * - findBySku(sku): Optional com o produto, ou vazio.
 * - restock(sku, amount): soma ao estoque. amount <= 0 ou SKU inexistente → IllegalArgumentException.
 * - sell(sku, amount): tira do estoque e devolve true. Sem estoque suficiente → false, nada muda.
 *   amount <= 0 ou SKU inexistente → IllegalArgumentException.
 * - lowStock(threshold): produtos com quantidade MENOR que threshold,
 *   do menor estoque para o maior; empate pelo nome.
 * - totalValue(): soma de preço x quantidade de todos.
 * - countByCategory(): categoria → quantos produtos (não unidades) há nela.
 * - categories(): as categorias, sem repetir, em ordem alfabética.
 * - mostValuable(): produto com maior stockValue(), ou Optional vazio se o estoque está vazio.
 *
 * Teste: testes/oop/m12_collections/exercise/InventoryTest.java
 */
public class Inventory {

    private final Map<String, Product> productsBySku = new LinkedHashMap<>();

    public void add(Product product) {
        // TODO
        throw new UnsupportedOperationException("TODO: Inventory.add()");
    }

    public Optional<Product> findBySku(String sku) {
        // TODO
        throw new UnsupportedOperationException("TODO: Inventory.findBySku()");
    }

    public void restock(String sku, int amount) {
        // TODO
        throw new UnsupportedOperationException("TODO: Inventory.restock()");
    }

    public boolean sell(String sku, int amount) {
        // TODO
        throw new UnsupportedOperationException("TODO: Inventory.sell()");
    }

    public List<Product> lowStock(int threshold) {
        // TODO
        throw new UnsupportedOperationException("TODO: Inventory.lowStock()");
    }

    public double totalValue() {
        // TODO
        throw new UnsupportedOperationException("TODO: Inventory.totalValue()");
    }

    public Map<String, Long> countByCategory() {
        // TODO
        throw new UnsupportedOperationException("TODO: Inventory.countByCategory()");
    }

    public Set<String> categories() {
        // TODO
        throw new UnsupportedOperationException("TODO: Inventory.categories()");
    }

    public Optional<Product> mostValuable() {
        // TODO
        throw new UnsupportedOperationException("TODO: Inventory.mostValuable()");
    }
}
