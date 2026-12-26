package oop.m08_interfaces.exercise;

/** Solução do exercício 8.1 (parte 1). */
public class CreditCard implements PaymentMethod {

    static final double INSTALLMENT_INTEREST = 0.05;

    private final int installments;

    public CreditCard(int installments) {
        if (installments < 1 || installments > 12) {
            throw new IllegalArgumentException("Parcelas devem ser de 1 a 12: " + installments);
        }
        this.installments = installments;
    }

    @Override
    public double finalAmount(double amount) {
        return installments == 1 ? amount : amount * (1 + INSTALLMENT_INTEREST);
    }

    public double installmentValue(double amount) {
        return finalAmount(amount) / installments;
    }

    @Override
    public String name() {
        return "Cartão de crédito em " + installments + "x";
    }

    public int getInstallments() {
        return installments;
    }
}
