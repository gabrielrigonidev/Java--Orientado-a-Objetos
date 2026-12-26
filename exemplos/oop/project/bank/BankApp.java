package oop.project.bank;

import java.math.BigDecimal;

/** Demonstração do projeto, sem entrada do usuário. Rode e acompanhe a saída. */
public class BankApp {

    public static void main(String[] args) {
        Bank bank = new Bank("Banco POO");
        Customer ana = new Customer("Ana Souza", "123.456.789-09");
        Customer bruno = new Customer("Bruno Lima", "98765432100");

        CheckingAccount anaChecking = bank.openChecking(ana, new BigDecimal("500"));
        SavingsAccount anaSavings = bank.openSavings(ana);
        CheckingAccount brunoChecking = bank.openChecking(bruno, BigDecimal.ZERO);

        anaChecking.deposit(new BigDecimal("1000"));
        anaChecking.withdraw(new BigDecimal("1200"));              // usa 200 do cheque especial
        bank.transfer(anaChecking.getNumber(), brunoChecking.getNumber(), new BigDecimal("150"));
        anaSavings.deposit(new BigDecimal("2000"));

        try {
            brunoChecking.withdraw(new BigDecimal("1000"));        // Bruno não tem limite
        } catch (InsufficientFundsException e) {
            System.out.println("Recusado: " + e.getMessage());
        }

        bank.monthEnd();

        for (Account account : bank.getAccounts()) {
            System.out.println(account);
            for (Transaction t : account.getStatement()) {
                System.out.printf("   %-24s %10s  saldo %10s  %s%n",
                        t.type().getLabel(), t.amount(), t.balanceAfter(), t.description());
            }
        }
        System.out.println("Total no banco: R$ " + bank.totalBalance());
        System.out.println("Contas da Ana: " + bank.accountsOf(ana).size());
    }
}
