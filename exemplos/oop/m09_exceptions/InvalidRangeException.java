package oop.m09_exceptions;

/**
 * Exceção própria, CHECKED (estende Exception): quem chama é obrigado a tratar ou repassar.
 * Sempre com mensagem: uma exceção vazia não diz o que deu errado.
 */
public class InvalidRangeException extends Exception {

    private final int start;
    private final int end;

    public InvalidRangeException(int start, int end) {
        super("O segundo número (" + end + ") deve ser maior que o primeiro (" + start + ")");
        this.start = start;
        this.end = end;
    }

    public int getStart() {
        return start;
    }

    public int getEnd() {
        return end;
    }
}
