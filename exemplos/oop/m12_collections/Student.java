package oop.m12_collections;

public class Student {

    private final String name;
    private final String course;
    private final double grade;

    public Student(String name, String course, double grade) {
        this.name = name;
        this.course = course;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public double getGrade() {
        return grade;
    }

    @Override
    public String toString() {
        return name + " (" + course + ", " + grade + ")";
    }
}
