package oop.m06_polymorphism;

public class Course extends Content {

    private final int hours;

    public Course(String title, int hours) {
        super(title);
        this.hours = hours;
    }

    /** Curso vale mais quanto mais longo. */
    @Override
    public double xp() {
        return BASE_XP * hours;
    }
}
