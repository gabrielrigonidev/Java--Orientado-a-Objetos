package oop.m08_interfaces.exercise;

/** Solução do exercício 8.2 (parte 2). */
public class Service implements Taxable {

    static final double TAX_RATE = 0.05;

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
        return hours * hourlyRate * TAX_RATE;
    }

    public String getDescription() {
        return description;
    }
}
