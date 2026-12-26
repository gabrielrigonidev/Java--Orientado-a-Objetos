package oop.project.bank;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** O banco: abre contas, encontra pelo número e coordena operações entre contas. */
public class Bank {

    public static final BigDecimal DEFAULT_SAVINGS_RATE = new BigDecimal("0.005");

    private final String name;
    private final Map<String, Account> accounts = new LinkedHashMap<>();
    private int nextNumber = 1;

    public Bank(String name) {
        this.name = name;
    }

    public CheckingAccount openChecking(Customer owner, BigDecimal overdraftLimit) {
        CheckingAccount account = new CheckingAccount(newNumber(), owner, overdraftLimit);
        accounts.put(account.getNumber(), account);
        return account;
    }

    public SavingsAccount openSavings(Customer owner) {
        SavingsAccount account = new SavingsAccount(newNumber(), owner, DEFAULT_SAVINGS_RATE);
        accounts.put(account.getNumber(), account);
        return account;
    }

    public Optional<Account> find(String number) {
        return Optional.ofNullable(accounts.get(number));
    }

    public Account get(String number) {
        return find(number).orElseThrow(() -> new AccountNotFoundException(number));
    }

    public void transfer(String fromNumber, String toNumber, BigDecimal amount) {
        Account from = get(fromNumber);
        Account to = get(toNumber);
        from.transferTo(to, amount);
    }

    public List<Account> accountsOf(Customer customer) {
        return accounts.values().stream()
                .filter(a -> a.getOwner().equals(customer))
                .toList();
    }

    public BigDecimal totalBalance() {
        return accounts.values().stream()
                .map(Account::getBalance)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /** Polimorfismo: cada conta fecha o mês do seu jeito. O banco não sabe quais tipos existem. */
    public void monthEnd() {
        accounts.values().forEach(Account::monthEnd);
    }

    public List<Account> getAccounts() {
        return List.copyOf(accounts.values());
    }

    public String getName() {
        return name;
    }

    private String newNumber() {
        return String.format("%04d", nextNumber++);
    }
}
