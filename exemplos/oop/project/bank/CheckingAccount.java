package oop.project.bank;

import java.math.BigDecimal;

/** Conta corrente: tem cheque especial e paga tarifa mensal. */
public class CheckingAccount extends Account {

    public static final BigDecimal MONTHLY_FEE = new BigDecimal("12.90");

    private final BigDecimal overdraftLimit;

    public CheckingAccount(String number, Customer owner, BigDecimal overdraftLimit) {
        super(number, owner);
        if (overdraftLimit == null || overdraftLimit.signum() < 0) {
            throw new IllegalArgumentException("Limite não pode ser negativo");
        }
        this.overdraftLimit = overdraftLimit.setScale(2);
    }

    @Override
    public BigDecimal available() {
        return getBalance().add(overdraftLimit);
    }

    @Override
    public void monthEnd() {
        record(TransactionType.FEE, MONTHLY_FEE.negate(), "Tarifa mensal");
    }

    @Override
    public String typeName() {
        return "Corrente";
    }

    public BigDecimal getOverdraftLimit() {
        return overdraftLimit;
    }
}
