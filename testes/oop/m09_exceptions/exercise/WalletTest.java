package oop.m09_exceptions.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Aula 09 · Exercício 9.1 · Wallet e InsufficientFundsException")
class WalletTest {

    @Test
    @DisplayName("InsufficientFundsException é checked")
    void isChecked() {
        assertTrue(Exception.class.isAssignableFrom(InsufficientFundsException.class));
        assertFalse(RuntimeException.class.isAssignableFrom(InsufficientFundsException.class));
    }

    @Test
    @DisplayName("withdraw() declara throws InsufficientFundsException")
    void withdrawDeclaresException() throws NoSuchMethodException {
        Class<?>[] declared = Wallet.class.getMethod("withdraw", double.class).getExceptionTypes();
        assertTrue(Arrays.asList(declared).contains(InsufficientFundsException.class));
    }

    @Test
    @DisplayName("exceção guarda disponível, pedido e monta a mensagem")
    void exceptionDetails() {
        InsufficientFundsException e = new InsufficientFundsException(50, 80);
        assertEquals(50, e.getAvailable(), 1e-9);
        assertEquals(80, e.getRequested(), 1e-9);
        assertEquals("Saldo insuficiente: disponível R$ 50.00, pedido R$ 80.00", e.getMessage());
    }

    @Test
    @DisplayName("saque com saldo funciona")
    void withdraw() throws InsufficientFundsException {
        Wallet w = new Wallet("Ana");
        w.deposit(100);
        w.withdraw(30);
        assertEquals(70, w.getBalance(), 1e-9);
    }

    @Test
    @DisplayName("saque sem saldo lança a exceção e não mexe no saldo")
    void withdrawWithoutFunds() {
        Wallet w = new Wallet("Ana");
        w.deposit(50);
        InsufficientFundsException e = assertThrows(InsufficientFundsException.class, () -> w.withdraw(80));
        assertEquals(50, e.getAvailable(), 1e-9);
        assertEquals(80, e.getRequested(), 1e-9);
        assertEquals(50, w.getBalance(), 1e-9);
    }

    @Test
    @DisplayName("valores não positivos são IllegalArgumentException")
    void invalidAmounts() {
        Wallet w = new Wallet("Ana");
        assertThrows(IllegalArgumentException.class, () -> w.deposit(0));
        assertThrows(IllegalArgumentException.class, () -> w.withdraw(-1));
    }

    @Test
    @DisplayName("transferência move o dinheiro")
    void transfer() throws InsufficientFundsException {
        Wallet from = new Wallet("Ana");
        Wallet to = new Wallet("Bruno");
        from.deposit(100);
        new TransferService().transfer(from, to, 40);
        assertEquals(60, from.getBalance(), 1e-9);
        assertEquals(40, to.getBalance(), 1e-9);
    }

    @Test
    @DisplayName("transferência sem saldo: exceção sobe e ninguém muda")
    void transferWithoutFunds() {
        Wallet from = new Wallet("Ana");
        Wallet to = new Wallet("Bruno");
        from.deposit(10);
        assertThrows(InsufficientFundsException.class, () -> new TransferService().transfer(from, to, 40));
        assertEquals(10, from.getBalance(), 1e-9);
        assertEquals(0, to.getBalance(), 1e-9);
    }
}
