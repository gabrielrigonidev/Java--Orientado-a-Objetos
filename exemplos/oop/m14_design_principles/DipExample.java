package oop.m14_design_principles;

import java.util.ArrayList;
import java.util.List;

/**
 * D — Dependency Inversion: dependa de abstrações (interfaces), não de implementações concretas.
 * Na prática: receba as dependências pelo construtor em vez de criá-las com new lá dentro.
 * É exatamente o que o Spring faz com @Service e injeção por construtor.
 */
public class DipExample {

    record Order(String id, double total) {
    }

    // ---------- ANTES: OrderService cria a dependência concreta. Impossível testar sem banco. ----------
    static class MySqlOrderRepository {
        void save(Order order) {
            System.out.println("INSERT INTO pedido ... " + order.id());
        }
    }

    static class OrderServiceBefore {
        private final MySqlOrderRepository repository = new MySqlOrderRepository(); // acoplado

        void place(Order order) {
            repository.save(order);
        }
    }

    // ---------- DEPOIS ----------
    interface OrderRepository {
        void save(Order order);
    }

    static class OrderService {
        private final OrderRepository repository;

        OrderService(OrderRepository repository) {   // injeção pelo construtor
            this.repository = repository;
        }

        void place(Order order) {
            if (order.total() <= 0) {
                throw new IllegalArgumentException("Pedido sem valor");
            }
            repository.save(order);
        }
    }

    static class InMemoryOrderRepository implements OrderRepository {
        final List<Order> saved = new ArrayList<>();

        public void save(Order order) {
            saved.add(order);
        }
    }

    public static void main(String[] args) {
        new OrderServiceBefore().place(new Order("A1", 50));

        // Em produção: uma implementação com banco. Em teste: uma em memória. O serviço não muda.
        InMemoryOrderRepository fake = new InMemoryOrderRepository();
        new OrderService(fake).place(new Order("B2", 80));
        System.out.println("Salvos no fake: " + fake.saved);
    }
}
