package oop.m14_design_principles;

/**
 * O — Open/Closed: aberto para extensão, fechado para modificação.
 * Acrescentar um comportamento novo não deveria exigir editar código que já funciona.
 * O padrão Strategy é a forma mais comum de chegar nisso.
 */
public class OcpExample {

    // ---------- ANTES: cada tipo de cliente novo = mais um else if aqui ----------
    static double discountBefore(String customerType, double amount) {
        if (customerType.equals("REGULAR")) {
            return 0;
        } else if (customerType.equals("VIP")) {
            return amount * 0.10;
        } else if (customerType.equals("EMPLOYEE")) {
            return amount * 0.30;
        }
        throw new IllegalArgumentException("Tipo desconhecido: " + customerType);
    }

    // ---------- DEPOIS: Strategy ----------
    interface DiscountPolicy {
        double discount(double amount);
    }

    static class NoDiscount implements DiscountPolicy {
        public double discount(double amount) {
            return 0;
        }
    }

    static class PercentageDiscount implements DiscountPolicy {
        private final double rate;

        PercentageDiscount(double rate) {
            this.rate = rate;
        }

        public double discount(double amount) {
            return amount * rate;
        }
    }

    static class Checkout {
        private final DiscountPolicy policy;

        Checkout(DiscountPolicy policy) {
            this.policy = policy;
        }

        double total(double amount) {
            return amount - policy.discount(amount);
        }
    }

    public static void main(String[] args) {
        System.out.println(100 - discountBefore("VIP", 100));
        System.out.println(new Checkout(new PercentageDiscount(0.10)).total(100));
        System.out.println(new Checkout(new NoDiscount()).total(100));
        // Política nova (Black Friday) sem tocar em Checkout:
        System.out.println(new Checkout(amount -> Math.min(amount * 0.5, 200)).total(100));
    }
}
