package oop.project.bank;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/**
 * Conta abstrata. Toda mudança de saldo passa por um único método (record), que:
 *  1. altera o saldo, e
 *  2. registra a transação no extrato.
 * Assim é impossível o saldo mudar sem aparecer no extrato (invariante).
 */
public abstract class Account {

    private final String number;
    private final Customer owner;
    private BigDecimal balance = BigDecimal.ZERO.setScale(2);
    private final List<Transaction> statement = new ArrayList<>();

    protected Account(String number, Customer owner) {
        if (owner == null) {
            throw new IllegalArgumentException("Conta precisa de um titular");
        }
        this.number = number;
        this.owner = owner;
    }

    // ---------- o que muda de um tipo de conta para outro ----------

    /** Fechamento do mês: tarifa, rendimento... */
    public abstract void monthEnd();

    /** Nome do tipo, para exibição. */
    public abstract String typeName();

    /** Quanto pode ser sacado agora. Por padrão, o saldo. A conta corrente soma o limite. */
    public BigDecimal available() {
        return balance;
    }

    // ---------- operações comuns ----------

    public void deposit(BigDecimal amount) {
        BigDecimal value = positive(amount);
        record(TransactionType.DEPOSIT, value, "Depósito");
    }

    public void withdraw(BigDecimal amount) {
        BigDecimal value = positive(amount);
        requireAvailable(value);
        record(TransactionType.WITHDRAWAL, value.negate(), "Saque");
    }

    /**
     * Confere tudo ANTES de mexer em qualquer saldo. Se algo falhar, nenhuma das contas muda.
     */
    public void transferTo(Account destination, BigDecimal amount) {
        if (destination == null || destination == this) {
            throw new IllegalArgumentException("Conta de destino inválida");
        }
        BigDecimal value = positive(amount);
        requireAvailable(value);
        this.record(TransactionType.TRANSFER_OUT, value.negate(), "Para " + destination.getNumber());
        destination.record(TransactionType.TRANSFER_IN, value, "De " + this.getNumber());
    }

    // ---------- ponto único de alteração do saldo ----------

    /** delta positivo entra, negativo sai. O extrato guarda o valor absoluto. */
    protected final void record(TransactionType type, BigDecimal delta, String description) {
        balance = balance.add(delta).setScale(2, RoundingMode.HALF_EVEN);
        statement.add(new Transaction(type, delta.abs().setScale(2, RoundingMode.HALF_EVEN), balance, description));
    }

    private void requireAvailable(BigDecimal value) {
        if (value.compareTo(available()) > 0) {
            throw new InsufficientFundsException(available(), value);
        }
    }

    protected static BigDecimal positive(BigDecimal amount) {
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Valor precisa ser positivo: " + amount);
        }
        return amount.setScale(2, RoundingMode.HALF_EVEN);
    }

    // ---------- leitura ----------

    public String getNumber() {
        return number;
    }

    public Customer getOwner() {
        return owner;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public List<Transaction> getStatement() {
        return List.copyOf(statement);
    }

    @Override
    public String toString() {
        return typeName() + " " + number + " | " + owner.name() + " | R$ " + balance;
    }
}
