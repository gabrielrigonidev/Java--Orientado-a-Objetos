package oop.m09_exceptions.exercise;

/**
 * Exercício 9.1 (parte 3) — Transferência entre carteiras
 *
 * transfer(from, to, amount): saca de from e deposita em to.
 * Se o saque falhar, a exceção sobe para quem chamou e to NÃO recebe nada.
 * Não use try/catch aqui: só declare o throws. Pense em por que a ordem das duas linhas importa.
 */
public class TransferService {

    public void transfer(Wallet from, Wallet to, double amount) throws InsufficientFundsException {
        // TODO
        throw new UnsupportedOperationException("TODO: TransferService.transfer()");
    }
}
