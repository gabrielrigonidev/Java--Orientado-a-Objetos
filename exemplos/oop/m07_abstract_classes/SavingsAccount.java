package oop.m07_abstract_classes;

public class SavingsAccount extends Account {

    static final double MONTHLY_RATE = 0.005; // 0,5% ao mês

    public SavingsAccount(String owner) {
        super(owner);
    }

    @Override
    public void monthEnd() {
        adjustBalance(getBalance() * MONTHLY_RATE);
    }

    @Override
    protected String type() {
        return "Poupança";
    }
}
