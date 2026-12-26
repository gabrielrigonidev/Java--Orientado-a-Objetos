package oop.m10_object_methods.exercise;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Solução do exercício 10.2 (parte 2). */
public final class Leaderboard {

    private Leaderboard() {
    }

    public static List<Player> top(List<Player> players, int n) {
        List<Player> sorted = new ArrayList<>(players);   // cópia: não mexe na lista de quem chamou
        Collections.sort(sorted);
        return sorted.subList(0, Math.min(n, sorted.size()));
    }
}
