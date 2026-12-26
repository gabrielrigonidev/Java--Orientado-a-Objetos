package oop.m04_relationships;

import java.util.ArrayList;
import java.util.List;

/**
 * ASSOCIAÇÃO com Teacher: o curso conhece o professor (guarda a referência).
 * AGREGAÇÃO com Student: o curso tem alunos, mas eles existem sem o curso.
 *   Se o curso acabar, os alunos continuam existindo (e podem estar em outros cursos).
 */
public class Course {

    private final String title;
    private Teacher teacher;                                // associação 0..1
    private final List<Student> students = new ArrayList<>(); // agregação 0..*

    public Course(String title) {
        this.title = title;
    }

    public void assignTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

    /** O aluno vem de fora, já criado: o curso só guarda a referência. */
    public void enroll(Student student) {
        students.add(student);
    }

    public List<Student> getStudents() {
        return List.copyOf(students);
    }

    public String getTitle() {
        return title;
    }

    public Teacher getTeacher() {
        return teacher;
    }
}
