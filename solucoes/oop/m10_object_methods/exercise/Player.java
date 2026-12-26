package oop.m10_object_methods.exercise;

/** Solução do exercício 10.2. */
public class Player implements Comparable<Player> {

    private final String name;
    private final int score;

    public Player(String name, int score) {
        this.name = name;
        this.score = score;
    }

    @Override
    public int compareTo(Player other) {
        int byScore = Integer.compare(other.score, this.score);   // invertido: maior primeiro
        if (byScore != 0) {
            return byScore;
        }
        return this.name.compareTo(other.name);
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
