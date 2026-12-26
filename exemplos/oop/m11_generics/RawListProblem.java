package oop.m11_generics;

import java.util.ArrayList;
import java.util.List;

/**
 * Antes do Java 5 não existiam generics. Uma List aceitava qualquer coisa,
 * e o erro só aparecia na execução, no cast.
 */
public class RawListProblem {

    @SuppressWarnings({"rawtypes", "unchecked"})
    public static void main(String[] args) {
        List names = new ArrayList();      // "raw type": sem <tipo>
        names.add("Ana");
        names.add(42);                      // compila! nada impede
        try {
            for (Object item : names) {
                String name = (String) item;   // cast obrigatório...
                System.out.println(name.toUpperCase());
            }
        } catch (ClassCastException e) {
            System.out.println("ClassCastException: 42 não é String"); // ...e explode aqui
        }

        List<String> safeNames = new ArrayList<>();
        safeNames.add("Ana");
        // safeNames.add(42);   // não compila: o erro aparece antes de rodar
        String first = safeNames.get(0);   // sem cast
        System.out.println(first);
    }
}
