package oop.m12_collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class CollectionsDemo {

    public static void main(String[] args) {
        // LIST: ordem de inserção, aceita repetidos, acesso por posição
        List<String> list = new ArrayList<>();
        list.add("java");
        list.add("sql");
        list.add("java");
        System.out.println("List: " + list + " | get(1) = " + list.get(1));

        // SET: não aceita repetidos (usa equals/hashCode, aula 10)
        Set<String> hash = new HashSet<>(list);          // sem ordem garantida
        Set<String> linked = new LinkedHashSet<>(list);  // ordem de inserção
        Set<String> tree = new TreeSet<>(List.of("sql", "java", "docker")); // ordenado (Comparable)
        System.out.println("HashSet: " + hash + " | LinkedHashSet: " + linked + " | TreeSet: " + tree);

        // MAP: chave -> valor. Chave única.
        Map<String, Integer> stock = new HashMap<>();
        stock.put("teclado", 10);
        stock.put("mouse", 5);
        stock.put("teclado", 12);                         // mesma chave: substitui
        System.out.println("Mouse: " + stock.get("mouse"));
        System.out.println("Monitor: " + stock.getOrDefault("monitor", 0)); // sem chave: padrão
        stock.merge("mouse", 3, Integer::sum);            // soma 3 ao que já existe
        System.out.println("Mouse depois do merge: " + stock.get("mouse"));

        // Contar ocorrências com merge
        Map<String, Integer> count = new TreeMap<>();     // TreeMap: chaves ordenadas
        for (String word : List.of("a", "b", "a", "c", "a")) {
            count.merge(word, 1, Integer::sum);
        }
        System.out.println("Contagem: " + count);         // {a=3, b=1, c=1}

        for (Map.Entry<String, Integer> entry : count.entrySet()) {
            System.out.println(entry.getKey() + " aparece " + entry.getValue() + "x");
        }

        // List.of / Set.of / Map.of: coleções IMUTÁVEIS
        List<String> fixed = List.of("a", "b");
        try {
            fixed.add("c");
        } catch (UnsupportedOperationException e) {
            System.out.println("List.of não aceita add()");
        }
    }
}
