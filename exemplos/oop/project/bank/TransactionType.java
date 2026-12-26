package oop.project.bank;

public enum TransactionType {

    DEPOSIT("Depósito"),
    WITHDRAWAL("Saque"),
    TRANSFER_IN("Transferência recebida"),
    TRANSFER_OUT("Transferência enviada"),
    FEE("Tarifa"),
    INTEREST("Rendimento");

    private final String label;

    TransactionType(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
