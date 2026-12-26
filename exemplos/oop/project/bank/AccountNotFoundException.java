package oop.project.bank;

public class AccountNotFoundException extends RuntimeException {

    public AccountNotFoundException(String number) {
        super("Conta não encontrada: " + number);
    }
}
