package oop.m12_collections;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Stream = uma sequência de operações sobre os elementos de uma coleção:
 * fonte -> operações intermediárias (filter, map, sorted) -> operação final (collect, sum, count).
 * Não altera a coleção original.
 */
public class StreamsDemo {

    public static void main(String[] args) {
        List<Student> students = List.of(
                new Student("Ana", "Java", 9.0),
                new Student("Bruno", "Java", 6.5),
                new Student("Carla", "SQL", 8.0),
                new Student("Diego", "SQL", 4.0),
                new Student("Elisa", "Java", 7.5));

        // Laço tradicional x stream: mesma lógica
        double sumLoop = 0;
        for (Student s : students) {
            sumLoop += s.getGrade();
        }
        double sumStream = students.stream().mapToDouble(Student::getGrade).sum();
        System.out.println("Soma (laço): " + sumLoop + " | soma (stream): " + sumStream);

        // filter + map + sorted + collect
        List<String> approved = students.stream()
                .filter(s -> s.getGrade() >= 7)
                .sorted(Comparator.comparingDouble(Student::getGrade).reversed())
                .map(Student::getName)
                .toList();
        System.out.println("Aprovados (maior nota primeiro): " + approved);

        // Agrupar
        Map<String, List<Student>> byCourse = students.stream()
                .collect(Collectors.groupingBy(Student::getCourse));
        System.out.println("Por curso: " + byCourse);

        Map<String, Double> averageByCourse = students.stream()
                .collect(Collectors.groupingBy(Student::getCourse, Collectors.averagingDouble(Student::getGrade)));
        System.out.println("Média por curso: " + averageByCourse);

        // Optional: o resultado pode não existir
        Optional<Student> best = students.stream().max(Comparator.comparingDouble(Student::getGrade));
        System.out.println("Melhor: " + best.map(Student::getName).orElse("ninguém"));

        Optional<Student> fromPython = students.stream().filter(s -> s.getCourse().equals("Python")).findFirst();
        System.out.println("Alguém de Python? " + fromPython.isPresent());

        // Perguntas rápidas
        System.out.println("Alguém reprovou? " + students.stream().anyMatch(s -> s.getGrade() < 5));
        System.out.println("Quantos de SQL? " + students.stream().filter(s -> s.getCourse().equals("SQL")).count());
    }
}
