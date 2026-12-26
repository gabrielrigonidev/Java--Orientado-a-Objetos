package oop.m12_collections.exercise;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Aula 12 · Exercício 12.1 · Inventory")
class InventoryTest {

    private Inventory inventory;
    private Product keyboard;
    private Product mouse;
    private Product cable;
    private Product chair;

    @BeforeEach
    void setUp() {
        inventory = new Inventory();
        keyboard = new Product("K1", "Teclado", "Periféricos", 150.0, 10);
        mouse = new Product("M1", "Mouse", "Periféricos", 80.0, 2);
        cable = new Product("C1", "Cabo HDMI", "Cabos", 30.0, 2);
        chair = new Product("CH1", "Cadeira", "Móveis", 900.0, 1);
        inventory.add(keyboard);
        inventory.add(mouse);
        inventory.add(cable);
        inventory.add(chair);
    }

    @Test
    @DisplayName("SKU repetido é recusado e findBySku acha ou devolve vazio")
    void addAndFind() {
        assertThrows(IllegalArgumentException.class,
                () -> inventory.add(new Product("K1", "Outro", "X", 1, 1)));
        assertSame(mouse, inventory.findBySku("M1").orElseThrow());
        assertTrue(inventory.findBySku("NADA").isEmpty());
    }

    @Test
    @DisplayName("restock soma; valores inválidos e SKU inexistente são recusados")
    void restock() {
        inventory.restock("M1", 8);
        assertEquals(10, mouse.getQuantity());
        assertThrows(IllegalArgumentException.class, () -> inventory.restock("M1", 0));
        assertThrows(IllegalArgumentException.class, () -> inventory.restock("NADA", 5));
    }

    @Test
    @DisplayName("sell tira do estoque; sem estoque devolve false e nada muda")
    void sell() {
        assertTrue(inventory.sell("K1", 4));
        assertEquals(6, keyboard.getQuantity());
        assertFalse(inventory.sell("CH1", 2));
        assertEquals(1, chair.getQuantity());
        assertThrows(IllegalArgumentException.class, () -> inventory.sell("K1", -1));
        assertThrows(IllegalArgumentException.class, () -> inventory.sell("NADA", 1));
    }

    @Test
    @DisplayName("lowStock: abaixo do limite, menor estoque primeiro, empate pelo nome")
    void lowStock() {
        assertEquals(List.of(chair, cable, mouse), inventory.lowStock(3));
        assertTrue(inventory.lowStock(1).isEmpty());
    }

    @Test
    @DisplayName("totalValue soma preço x quantidade")
    void totalValue() {
        assertEquals(1500 + 160 + 60 + 900, inventory.totalValue(), 1e-9);
    }

    @Test
    @DisplayName("countByCategory conta produtos por categoria")
    void countByCategory() {
        assertEquals(Map.of("Periféricos", 2L, "Cabos", 1L, "Móveis", 1L), inventory.countByCategory());
    }

    @Test
    @DisplayName("categories sem repetição e em ordem alfabética")
    void categories() {
        Set<String> categories = inventory.categories();
        assertEquals(List.of("Cabos", "Móveis", "Periféricos"), List.copyOf(categories));
    }

    @Test
    @DisplayName("mostValuable pelo valor em estoque; vazio quando não há produtos")
    void mostValuable() {
        assertSame(keyboard, inventory.mostValuable().orElseThrow());
        assertTrue(new Inventory().mostValuable().isEmpty());
    }
}
