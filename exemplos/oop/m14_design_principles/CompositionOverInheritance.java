package oop.m14_design_principles;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Composição em vez de herança: herdar de uma classe que você não controla
 * acopla você aos detalhes internos dela.
 */
public class CompositionOverInheritance {

    // ---------- HERANÇA: quer contar quantos elementos foram adicionados ----------
    static class CountingSetInheritance extends HashSet<String> {
        int addedCount = 0;

        @Override
        public boolean add(String s) {
            addedCount++;
            return super.add(s);
        }

        @Override
        public boolean addAll(Collection<? extends String> c) {
            addedCount += c.size();
            return super.addAll(c); // o addAll do HashSet chama add() por dentro: conta de novo!
        }
    }

    // ---------- COMPOSIÇÃO: guarda um Set e expõe só o que precisa ----------
    static class CountingSet {
        private final Set<String> items = new HashSet<>();
        private int addedCount = 0;

        void add(String s) {
            items.add(s);
            addedCount++;
        }

        void addAll(Collection<String> c) {
            for (String s : c) {
                add(s);
            }
        }

        int addedCount() {
            return addedCount;
        }

        Set<String> items() {
            return Set.copyOf(items);
        }
    }

    public static void main(String[] args) {
        CountingSetInheritance inherited = new CountingSetInheritance();
        inherited.addAll(List.of("a", "b", "c"));
        System.out.println("Herança, contados: " + inherited.addedCount + " (esperado 3)"); // 6

        CountingSet composed = new CountingSet();
        composed.addAll(List.of("a", "b", "c"));
        System.out.println("Composição, contados: " + composed.addedCount() + " (esperado 3)");
    }
}
