package oop.m08_interfaces.exercise;

/** Exercício 8.2 (parte 2) — Serviço paga 5% de imposto sobre horas x valor da hora. */
public class Service implements Taxable {

    private final String description;
    private final double hours;
    private final double hourlyRate;

    public Service(String description, double hours, double hourlyRate) {
        this.description = description;
        this.hours = hours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double taxAmount() {
        // TODO
        throw new UnsupportedOperationException("TODO: Service.taxAmount()");
    }

    public String getDescription() {
        return description;
    }
}
