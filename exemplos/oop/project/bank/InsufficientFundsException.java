package oop.project.bank;

import java.math.BigDecimal;

/**
 * Unchecked de propósito: em aplicações Spring é comum que exceções de domínio sejam RuntimeException
 * e virem uma resposta HTTP em um tratador central (@ControllerAdvice). Compare com a aula 09,
 * que usou checked para deixar a regra explícita na assinatura. As duas escolhas são defensáveis.
 */
public class InsufficientFundsException extends RuntimeException {

    private final BigDecimal available;
    private final BigDecimal requested;

    public InsufficientFundsException(BigDecimal available, BigDecimal requested) {
        super("Saldo insuficiente: disponível R$ " + available + ", pedido R$ " + requested);
        this.available = available;
        this.requested = requested;
    }

    public BigDecimal getAvailable() {
        return available;
    }

    public BigDecimal getRequested() {
        return requested;
    }
}
