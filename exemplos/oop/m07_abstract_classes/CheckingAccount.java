package oop.m07_abstract_classes;

public class CheckingAccount extends Account {

    static final double MONTHLY_FEE = 12.90;

    public CheckingAccount(String owner) {
        super(owner);
    }

    @Override
    public void monthEnd() {
        adjustBalance(-MONTHLY_FEE);
    }

    @Override
    protected String type() {
        return "Corrente";
    }
}
