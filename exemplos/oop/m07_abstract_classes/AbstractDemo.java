package oop.m07_abstract_classes;

import java.util.List;

public class AbstractDemo {

    public static void main(String[] args) {
        // Account generic = new Account("Ana"); // não compila: Account é abstrata

        Account checking = new CheckingAccount("Gabriel");
        Account savings = new SavingsAccount("Gabriel");
        checking.deposit(500);
        savings.deposit(1000);

        System.out.println("Transferiu 2000? " + checking.transferTo(savings, 2000)); // false
        System.out.println("Transferiu 100? " + checking.transferTo(savings, 100));   // true

        // Variável do tipo abstrato + polimorfismo: cada conta fecha o mês do seu jeito.
        List<Account> accounts = List.of(checking, savings);
        for (Account account : accounts) {
            account.monthEnd();
            System.out.println(account);
        }
    }
}
