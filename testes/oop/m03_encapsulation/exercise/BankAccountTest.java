package oop.m03_encapsulation.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Aula 03 · Exercício 3.1 · BankAccount com limite")
class BankAccountTest {

    @Test
    @DisplayName("nasce com saldo 0 e guarda titular e limite")
    void constructor() {
        BankAccount acc = new BankAccount("Ana", 200);
        assertEquals("Ana", acc.getOwner());
        assertEquals(200, acc.getOverdraftLimit(), 1e-9);
        assertEquals(0, acc.getBalance(), 1e-9);
        assertEquals(200, acc.getAvailable(), 1e-9);
    }

    @Test
    @DisplayName("titular vazio ou limite negativo são recusados")
    void constructorValidation() {
        assertThrows(IllegalArgumentException.class, () -> new BankAccount(null, 100));
        assertThrows(IllegalArgumentException.class, () -> new BankAccount("  ", 100));
        assertThrows(IllegalArgumentException.class, () -> new BankAccount("Ana", -1));
    }

    @Test
    @DisplayName("depósito soma no saldo; zero ou negativo é recusado")
    void deposit() {
        BankAccount acc = new BankAccount("Ana", 0);
        acc.deposit(150);
        assertEquals(150, acc.getBalance(), 1e-9);
        assertThrows(IllegalArgumentException.class, () -> acc.deposit(0));
        assertThrows(IllegalArgumentException.class, () -> acc.deposit(-10));
        assertEquals(150, acc.getBalance(), 1e-9);
    }

    @Test
    @DisplayName("saque pode usar o limite e deixar o saldo negativo")
    void withdrawUsingOverdraft() {
        BankAccount acc = new BankAccount("Ana", 200);
        acc.deposit(100);
        assertTrue(acc.withdraw(250));
        assertEquals(-150, acc.getBalance(), 1e-9);
        assertEquals(50, acc.getAvailable(), 1e-9);
    }

    @Test
    @DisplayName("saque acima do disponível devolve false e não altera nada")
    void withdrawAboveAvailable() {
        BankAccount acc = new BankAccount("Ana", 200);
        acc.deposit(100);
        assertFalse(acc.withdraw(301));
        assertEquals(100, acc.getBalance(), 1e-9);
        assertTrue(acc.withdraw(300), "sacar exatamente o disponível é permitido");
        assertEquals(-200, acc.getBalance(), 1e-9);
    }

    @Test
    @DisplayName("saque zero ou negativo é recusado")
    void withdrawValidation() {
        BankAccount acc = new BankAccount("Ana", 200);
        assertThrows(IllegalArgumentException.class, () -> acc.withdraw(0));
        assertThrows(IllegalArgumentException.class, () -> acc.withdraw(-5));
    }

    @Test
    @DisplayName("encapsulamento: todos os atributos private e nenhum setBalance")
    void encapsulation() {
        for (Field field : BankAccount.class.getDeclaredFields()) {
            assertTrue(Modifier.isPrivate(field.getModifiers()), field.getName() + " deveria ser private");
        }
        for (Method method : BankAccount.class.getDeclaredMethods()) {
            assertFalse(method.getName().equals("setBalance"), "o saldo não pode ter setter");
        }
    }
}
