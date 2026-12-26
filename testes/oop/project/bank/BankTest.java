package oop.project.bank;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Projeto · Banco Digital")
class BankTest {

    private static BigDecimal money(String value) {
        return new BigDecimal(value).setScale(2);
    }

    private Bank bank;
    private Customer ana;
    private Customer bruno;

    @BeforeEach
    void setUp() {
        bank = new Bank("Banco POO");
        ana = new Customer("Ana", "123.456.789-09");
        bruno = new Customer("Bruno", "98765432100");
    }

    @Nested
    @DisplayName("Customer")
    class CustomerTests {

        @Test
        @DisplayName("CPF é normalizado para só dígitos e cliente é igual por valor")
        void normalizesCpf() {
            assertEquals("12345678909", ana.cpf());
            assertEquals(ana, new Customer("Ana", "12345678909"));
        }

        @Test
        @DisplayName("nome e CPF inválidos são recusados")
        void validation() {
            assertThrows(IllegalArgumentException.class, () -> new Customer(" ", "12345678909"));
            assertThrows(IllegalArgumentException.class, () -> new Customer("Ana", "123"));
            assertThrows(IllegalArgumentException.class, () -> new Customer("Ana", null));
        }
    }

    @Nested
    @DisplayName("Abertura e busca")
    class OpeningTests {

        @Test
        @DisplayName("contas ganham números sequenciais e únicos")
        void sequentialNumbers() {
            Account a = bank.openChecking(ana, BigDecimal.ZERO);
            Account b = bank.openSavings(ana);
            assertEquals("0001", a.getNumber());
            assertEquals("0002", b.getNumber());
        }

        @Test
        @DisplayName("busca por número; inexistente lança AccountNotFoundException")
        void find() {
            Account a = bank.openChecking(ana, BigDecimal.ZERO);
            assertEquals(a, bank.get(a.getNumber()));
            assertTrue(bank.find("9999").isEmpty());
            assertThrows(AccountNotFoundException.class, () -> bank.get("9999"));
        }

        @Test
        @DisplayName("contas de um cliente")
        void accountsOf() {
            bank.openChecking(ana, BigDecimal.ZERO);
            bank.openSavings(ana);
            bank.openChecking(bruno, BigDecimal.ZERO);
            assertEquals(2, bank.accountsOf(ana).size());
            assertEquals(1, bank.accountsOf(bruno).size());
        }
    }

    @Nested
    @DisplayName("Operações")
    class OperationTests {

        @Test
        @DisplayName("depósito e saque atualizam saldo e extrato")
        void depositAndWithdraw() {
            Account a = bank.openSavings(ana);
            a.deposit(money("100"));
            a.withdraw(money("30.50"));
            assertEquals(money("69.50"), a.getBalance());
            List<Transaction> statement = a.getStatement();
            assertEquals(2, statement.size());
            assertEquals(TransactionType.WITHDRAWAL, statement.get(1).type());
            assertEquals(money("30.50"), statement.get(1).amount());
            assertEquals(money("69.50"), statement.get(1).balanceAfter());
        }

        @Test
        @DisplayName("valores zero ou negativos são recusados")
        void invalidAmounts() {
            Account a = bank.openSavings(ana);
            assertThrows(IllegalArgumentException.class, () -> a.deposit(BigDecimal.ZERO));
            assertThrows(IllegalArgumentException.class, () -> a.withdraw(money("-1")));
            assertTrue(a.getStatement().isEmpty());
        }

        @Test
        @DisplayName("corrente pode sacar até saldo + limite")
        void overdraft() {
            CheckingAccount c = bank.openChecking(ana, money("500"));
            c.deposit(money("100"));
            c.withdraw(money("600"));
            assertEquals(money("-500"), c.getBalance());
            assertEquals(money("0"), c.available());
        }

        @Test
        @DisplayName("saque acima do disponível lança InsufficientFundsException e nada muda")
        void insufficientFunds() {
            Account s = bank.openSavings(ana);
            s.deposit(money("50"));
            InsufficientFundsException e = assertThrows(InsufficientFundsException.class,
                    () -> s.withdraw(money("80")));
            assertEquals(money("50"), e.getAvailable());
            assertEquals(money("80"), e.getRequested());
            assertEquals(money("50"), s.getBalance());
            assertEquals(1, s.getStatement().size());
        }

        @Test
        @DisplayName("transferência registra saída e entrada nas duas contas")
        void transfer() {
            Account from = bank.openChecking(ana, BigDecimal.ZERO);
            Account to = bank.openChecking(bruno, BigDecimal.ZERO);
            from.deposit(money("100"));
            bank.transfer(from.getNumber(), to.getNumber(), money("40"));
            assertEquals(money("60"), from.getBalance());
            assertEquals(money("40"), to.getBalance());
            assertEquals(TransactionType.TRANSFER_OUT, from.getStatement().get(1).type());
            assertEquals(TransactionType.TRANSFER_IN, to.getStatement().get(0).type());
        }

        @Test
        @DisplayName("transferência sem saldo não mexe em nenhuma das contas")
        void transferIsAllOrNothing() {
            Account from = bank.openChecking(ana, BigDecimal.ZERO);
            Account to = bank.openChecking(bruno, BigDecimal.ZERO);
            from.deposit(money("10"));
            assertThrows(InsufficientFundsException.class,
                    () -> bank.transfer(from.getNumber(), to.getNumber(), money("40")));
            assertEquals(money("10"), from.getBalance());
            assertEquals(money("0"), to.getBalance());
            assertTrue(to.getStatement().isEmpty());
        }

        @Test
        @DisplayName("transferir para a própria conta é recusado")
        void transferToSelf() {
            Account a = bank.openChecking(ana, BigDecimal.ZERO);
            a.deposit(money("10"));
            assertThrows(IllegalArgumentException.class, () -> a.transferTo(a, money("5")));
        }

        @Test
        @DisplayName("extrato devolvido não pode ser alterado")
        void statementIsImmutable() {
            Account a = bank.openSavings(ana);
            a.deposit(money("10"));
            assertThrows(UnsupportedOperationException.class, () -> a.getStatement().clear());
        }
    }

    @Nested
    @DisplayName("Fechamento do mês (polimorfismo)")
    class MonthEndTests {

        @Test
        @DisplayName("corrente paga tarifa, poupança rende 0,5%")
        void monthEnd() {
            Account checking = bank.openChecking(ana, money("100"));
            Account savings = bank.openSavings(ana);
            checking.deposit(money("50"));
            savings.deposit(money("1000"));
            bank.monthEnd();
            assertEquals(money("37.10"), checking.getBalance());
            assertEquals(money("1005.00"), savings.getBalance());
            assertEquals(TransactionType.FEE, checking.getStatement().get(1).type());
            assertEquals(TransactionType.INTEREST, savings.getStatement().get(1).type());
        }

        @Test
        @DisplayName("poupança zerada não registra rendimento")
        void noInterestOnZero() {
            Account savings = bank.openSavings(ana);
            bank.monthEnd();
            assertTrue(savings.getStatement().isEmpty());
        }

        @Test
        @DisplayName("total do banco soma todos os saldos")
        void totalBalance() {
            bank.openChecking(ana, BigDecimal.ZERO).deposit(money("100"));
            bank.openSavings(bruno).deposit(money("250.50"));
            assertEquals(money("350.50"), bank.totalBalance());
            assertNotEquals(BigDecimal.ZERO, bank.totalBalance());
        }
    }
}
