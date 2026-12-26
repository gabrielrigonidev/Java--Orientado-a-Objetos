package oop.m13_modern_java.exercise;

/** Pronto: os três únicos tipos de pagamento que o sistema aceita. */
public sealed interface Payment permits CardPayment, PixPayment, CashPayment {

    double amount();
}
