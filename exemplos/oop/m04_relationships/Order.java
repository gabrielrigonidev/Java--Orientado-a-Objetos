package oop.m04_relationships;

import java.util.ArrayList;
import java.util.List;

/**
 * COMPOSIÇÃO com OrderLine: o pedido CRIA e é DONO das linhas. Ninguém de fora cria uma linha,
 *   e quando o pedido deixa de existir as linhas vão junto.
 * DEPENDÊNCIA com Coupon: o pedido só USA o cupom durante checkout(). Não guarda referência.
 */
public class Order {

    private final List<OrderLine> lines = new ArrayList<>();

    /** Recebe os dados e cria a parte internamente. */
    public void addLine(Product product, int quantity) {
        lines.add(new OrderLine(product, quantity));
    }

    public double total() {
        double total = 0;
        for (OrderLine line : lines) {
            total += line.subtotal();
        }
        return total;
    }

    /** O cupom chega como parâmetro, é usado e esquecido. */
    public double checkout(Coupon coupon) {
        double total = total() - coupon.getDiscount();
        return Math.max(total, 0);
    }

    public List<OrderLine> getLines() {
        return List.copyOf(lines);
    }
}
