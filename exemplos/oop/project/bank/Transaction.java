package oop.project.bank;

import java.math.BigDecimal;

/**
 * Uma linha do extrato. amount é sempre positivo; o tipo diz se entrou ou saiu.
 * balanceAfter registra o saldo logo depois da operação.
 */
public record Transaction(TransactionType type, BigDecimal amount, BigDecimal balanceAfter, String description) {
}
