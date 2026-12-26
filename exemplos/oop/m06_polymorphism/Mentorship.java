package oop.m06_polymorphism;

public class Mentorship extends Content {

    private final String mentor;

    public Mentorship(String title, String mentor) {
        super(title);
        this.mentor = mentor;
    }

    /** Mentoria vale um valor fixo acima do base. */
    @Override
    public double xp() {
        return BASE_XP + 20;
    }

    public String getMentor() {
        return mentor;
    }
}
