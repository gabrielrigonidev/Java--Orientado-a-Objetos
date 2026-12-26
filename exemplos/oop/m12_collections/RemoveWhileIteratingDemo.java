package oop.m12_collections;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

public class RemoveWhileIteratingDemo {

    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6));

        // ERRADO: remover dentro do for-each
        try {
            for (Integer n : numbers) {
                if (n % 2 == 0) {
                    numbers.remove(n);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("ConcurrentModificationException: a lista mudou durante o for-each");
        }

        // CERTO 1: removeIf (Java 8+)
        List<Integer> a = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6));
        a.removeIf(n -> n % 2 == 0);
        System.out.println("removeIf: " + a);

        // CERTO 2: Iterator.remove()
        List<Integer> b = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6));
        Iterator<Integer> it = b.iterator();
        while (it.hasNext()) {
            if (it.next() % 2 == 0) {
                it.remove();
            }
        }
        System.out.println("Iterator.remove: " + b);
    }
}
