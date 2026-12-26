package oop.m12_collections.exercise;

/** Classe pronta. O estoque (quantity) só muda pelo Inventory, que está no mesmo pacote. */
public class Product {

    private final String sku;
    private final String name;
    private final String category;
    private final double price;
    private int quantity;

    public Product(String sku, String name, String category, double price, int quantity) {
        this.sku = sku;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    void addStock(int amount) {
        quantity += amount;
    }

    void removeStock(int amount) {
        quantity -= amount;
    }

    public double stockValue() {
        return price * quantity;
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return sku + " " + name + " x" + quantity;
    }
}
