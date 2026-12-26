package oop.m13_modern_java;

import java.util.ArrayList;
import java.util.List;

public class ModernSyntaxDemo {

    public static void main(String[] args) {
        // var (Java 10+): o tipo é deduzido pelo lado direito. Continua tipado, só não precisa repetir.
        var names = new ArrayList<String>();   // ArrayList<String>
        names.add("Ana");
        // names.add(1);                       // não compila: o tipo continua sendo ArrayList<String>

        // switch como expressão, com seta e sem break (Java 14+)
        int day = 6;
        String kind = switch (day) {
            case 1, 7 -> "fim de semana";
            case 2, 3, 4, 5, 6 -> "dia útil";
            default -> throw new IllegalArgumentException("Dia inválido: " + day);
        };
        System.out.println(kind);

        // Text block (Java 15+): texto de várias linhas sem \n e sem +
        String json = """
                {
                  "name": "Ana",
                  "course": "Java"
                }
                """;
        System.out.print(json);

        // instanceof com pattern (Java 16+)
        Object value = List.of(1, 2, 3);
        if (value instanceof List<?> list && !list.isEmpty()) {
            System.out.println("Lista com " + list.size() + " itens");
        }
    }
}
