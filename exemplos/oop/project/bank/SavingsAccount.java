package oop.project.bank;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Poupança: sem limite, rende juros mensais sobre saldo positivo. */
public class SavingsAccount extends Account {

    private final BigDecimal monthlyRate;

    public SavingsAccount(String number, Customer owner, BigDecimal monthlyRate) {
        super(number, owner);
        if (monthlyRate == null || monthlyRate.signum() < 0) {
            throw new IllegalArgumentException("Taxa não pode ser negativa");
        }
        this.monthlyRate = monthlyRate;
    }

    @Override
    public void monthEnd() {
        BigDecimal interest = getBalance().multiply(monthlyRate).setScale(2, RoundingMode.HALF_EVEN);
        if (interest.signum() > 0) {
            record(TransactionType.INTEREST, interest, "Rendimento");
        }
    }

    @Override
    public String typeName() {
        return "Poupança";
    }

    public BigDecimal getMonthlyRate() {
        return monthlyRate;
    }
}
