package oop.m13_modern_java;

/**
 * enum: um tipo com um conjunto FIXO de valores. Cada constante é um objeto único.
 * Pode ter atributos, construtor (sempre private) e métodos, como qualquer classe.
 */
public enum TaskStatus {

    TODO("A fazer"),
    IN_PROGRESS("Em andamento"),
    DONE("Concluída");

    private final String label;

    TaskStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    /** Próximo passo do fluxo. DONE é o último. */
    public TaskStatus next() {
        return switch (this) {
            case TODO -> IN_PROGRESS;
            case IN_PROGRESS, DONE -> DONE;
        };
    }
}
