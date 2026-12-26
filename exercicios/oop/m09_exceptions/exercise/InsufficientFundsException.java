package oop.m09_exceptions.exercise;

import java.util.Locale;

/**
 * Exercício 9.1 (parte 1) — Exceção de saldo insuficiente (CHECKED: estende Exception)
 *
 * Guarda quanto havia (available) e quanto foi pedido (requested).
 * Mensagem: "Saldo insuficiente: disponível R$ 50.00, pedido R$ 80.00"
 * (duas casas, ponto, use String.format(Locale.ROOT, ...)).
 *
 * Lembre: super(mensagem) precisa ser a primeira linha do construtor.
 */
public class InsufficientFundsException extends Exception {

    private final double available;
    private final double requested;

    public InsufficientFundsException(double available, double requested) {
        super("TODO"); // TODO: trocar pela mensagem certa
        // TODO: guardar available e requested
        throw new UnsupportedOperationException("TODO: construtor de InsufficientFundsException");
    }

    public double getAvailable() {
        return available;
    }

    public double getRequested() {
        return requested;
    }

    // Formatação pronta, se quiser usar.
    static String money(double value) {
        return String.format(Locale.ROOT, "%.2f", value);
    }
}
