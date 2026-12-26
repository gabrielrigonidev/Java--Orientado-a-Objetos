package oop.m12_collections.exercise;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

/** Solução do exercício 12.1 (com streams; o mesmo dá para fazer com laços). */
public class Inventory {

    private final Map<String, Product> productsBySku = new LinkedHashMap<>();

    public void add(Product product) {
        if (productsBySku.containsKey(product.getSku())) {
            throw new IllegalArgumentException("SKU já cadastrado: " + product.getSku());
        }
        productsBySku.put(product.getSku(), product);
    }

    public Optional<Product> findBySku(String sku) {
        return Optional.ofNullable(productsBySku.get(sku));
    }

    public void restock(String sku, int amount) {
        requirePositive(amount);
        require(sku).addStock(amount);
    }

    public boolean sell(String sku, int amount) {
        requirePositive(amount);
        Product product = require(sku);
        if (product.getQuantity() < amount) {
            return false;
        }
        product.removeStock(amount);
        return true;
    }

    public List<Product> lowStock(int threshold) {
        return productsBySku.values().stream()
                .filter(p -> p.getQuantity() < threshold)
                .sorted(Comparator.comparingInt(Product::getQuantity).thenComparing(Product::getName))
                .toList();
    }

    public double totalValue() {
        return productsBySku.values().stream().mapToDouble(Product::stockValue).sum();
    }

    public Map<String, Long> countByCategory() {
        return productsBySku.values().stream()
                .collect(Collectors.groupingBy(Product::getCategory, Collectors.counting()));
    }

    public Set<String> categories() {
        return productsBySku.values().stream()
                .map(Product::getCategory)
                .collect(Collectors.toCollection(TreeSet::new));
    }

    public Optional<Product> mostValuable() {
        return productsBySku.values().stream().max(Comparator.comparingDouble(Product::stockValue));
    }

    private Product require(String sku) {
        return findBySku(sku).orElseThrow(() -> new IllegalArgumentException("SKU não encontrado: " + sku));
    }

    private static void requirePositive(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Quantidade precisa ser positiva: " + amount);
        }
    }
}
