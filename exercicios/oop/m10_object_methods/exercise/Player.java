package oop.m10_object_methods.exercise;

/**
 * Exercício 10.2 — Jogador com ordem natural de ranking
 *
 * compareTo: maior pontuação vem PRIMEIRO. Empate de pontos: nome em ordem alfabética.
 *
 * Teste: testes/oop/m10_object_methods/exercise/LeaderboardTest.java
 */
public class Player implements Comparable<Player> {

    private final String name;
    private final int score;

    public Player(String name, int score) {
        this.name = name;
        this.score = score;
    }

    @Override
    public int compareTo(Player other) {
        // TODO: dica: Integer.compare(a, b) e String.compareTo
        throw new UnsupportedOperationException("TODO: Player.compareTo()");
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    @Override
    public String toString() {
        return name + " (" + score + ")";
    }
}
