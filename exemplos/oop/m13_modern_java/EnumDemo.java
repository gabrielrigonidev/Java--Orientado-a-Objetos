package oop.m13_modern_java;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class EnumDemo {

    public static void main(String[] args) {
        TaskStatus status = TaskStatus.TODO;
        System.out.println(status + " -> " + status.getLabel());   // TODO -> A fazer
        System.out.println("Próximo: " + status.next());

        // Comparar enum com == é seguro: cada constante existe uma vez só.
        System.out.println("Está concluída? " + (status == TaskStatus.DONE));

        // Converter texto -> enum (útil ao ler banco ou JSON). Texto inválido lança IllegalArgumentException.
        TaskStatus fromText = TaskStatus.valueOf("IN_PROGRESS");
        System.out.println("valueOf: " + fromText.getLabel());

        // Percorrer todos os valores
        for (TaskStatus s : TaskStatus.values()) {
            System.out.println(s.ordinal() + " " + s.name() + " = " + s.getLabel());
        }

        // EnumMap: Map otimizado para chaves enum
        List<TaskStatus> tasks = List.of(TaskStatus.TODO, TaskStatus.DONE, TaskStatus.TODO);
        Map<TaskStatus, Integer> count = new EnumMap<>(TaskStatus.class);
        for (TaskStatus s : tasks) {
            count.merge(s, 1, Integer::sum);
        }
        System.out.println(count);

        // Com String no lugar de enum, nada impede "concluido", "Concluído" e "DONE" ao mesmo tempo no sistema.
    }
}
