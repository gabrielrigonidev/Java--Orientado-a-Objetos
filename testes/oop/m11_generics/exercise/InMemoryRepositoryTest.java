package oop.m11_generics.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Aula 11 · Exercício 11.2 · InMemoryRepository<T extends Entity>")
class InMemoryRepositoryTest {

    static class Customer implements Entity {
        final long id;
        final String name;

        Customer(long id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public long id() {
            return id;
        }
    }

    static class Item implements Entity {
        final long id;
        final double price;

        Item(long id, double price) {
            this.id = id;
            this.price = price;
        }

        @Override
        public long id() {
            return id;
        }
    }

    @Test
    @DisplayName("salva e busca por id")
    void saveAndFind() {
        InMemoryRepository<Customer> repo = new InMemoryRepository<>();
        Customer ana = new Customer(1, "Ana");
        assertSame(ana, repo.save(ana));
        assertSame(ana, repo.findById(1).orElseThrow());
        assertTrue(repo.findById(99).isEmpty());
    }

    @Test
    @DisplayName("salvar o mesmo id substitui, mantendo a posição")
    void saveReplaces() {
        InMemoryRepository<Customer> repo = new InMemoryRepository<>();
        repo.save(new Customer(1, "Ana"));
        repo.save(new Customer(2, "Bruno"));
        repo.save(new Customer(1, "Ana Paula"));
        assertEquals(2, repo.count());
        List<Customer> all = repo.findAll();
        assertEquals("Ana Paula", all.get(0).name);
        assertEquals("Bruno", all.get(1).name);
    }

    @Test
    @DisplayName("deleteById devolve se existia")
    void delete() {
        InMemoryRepository<Customer> repo = new InMemoryRepository<>();
        repo.save(new Customer(1, "Ana"));
        assertTrue(repo.deleteById(1));
        assertFalse(repo.deleteById(1));
        assertEquals(0, repo.count());
    }

    @Test
    @DisplayName("o mesmo código serve para outro tipo de entidade")
    void worksWithAnyEntity() {
        InMemoryRepository<Item> items = new InMemoryRepository<>();
        items.save(new Item(10, 5.0));
        items.save(new Item(20, 7.5));
        double total = 0;
        for (Item item : items.findAll()) {   // findAll devolve List<Item>: sem cast
            total += item.price;
        }
        assertEquals(12.5, total, 1e-9);
    }
}
