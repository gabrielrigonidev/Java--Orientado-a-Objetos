package oop.m11_generics;

import java.util.ArrayList;
import java.util.List;

/**
 * List<Integer> NÃO é uma List<Number>, mesmo Integer sendo Number.
 * Curingas (wildcards) resolvem isso:
 *  - ? extends T : "T ou subtipo". Bom para LER (produtor).
 *  - ? super T   : "T ou supertipo". Bom para ESCREVER (consumidor).
 * Regra mnemônica PECS: Producer Extends, Consumer Super.
 */
public class WildcardsDemo {

    static double sum(List<? extends Number> numbers) {   // aceita List<Integer>, List<Double>...
        double total = 0;
        for (Number n : numbers) {                        // ler como Number é seguro
            total += n.doubleValue();
        }
        // numbers.add(1); // não compila: não se sabe se a lista é de Integer, Double...
        return total;
    }

    static void addOneToThree(List<? super Integer> target) { // aceita List<Integer>, List<Number>, List<Object>
        target.add(1);                                        // escrever Integer é seguro
        target.add(2);
        target.add(3);
    }

    public static void main(String[] args) {
        List<Integer> ints = List.of(1, 2, 3);
        List<Double> doubles = List.of(1.5, 2.5);
        System.out.println(sum(ints));     // 6.0
        System.out.println(sum(doubles));  // 4.0

        List<Number> numbers = new ArrayList<>();
        addOneToThree(numbers);
        List<Object> objects = new ArrayList<>();
        addOneToThree(objects);
        System.out.println(numbers + " " + objects);
    }
}
