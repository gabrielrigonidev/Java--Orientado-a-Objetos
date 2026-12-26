package oop.m10_object_methods.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Aula 10 · Exercício 10.2 · Player Comparable e Leaderboard")
class LeaderboardTest {

    private final Player ana = new Player("Ana", 90);
    private final Player bia = new Player("Bia", 120);
    private final Player caio = new Player("Caio", 90);
    private final Player duda = new Player("Duda", 50);

    @Test
    @DisplayName("maior pontuação vem primeiro")
    void higherScoreFirst() {
        assertTrue(bia.compareTo(ana) < 0);
        assertTrue(duda.compareTo(ana) > 0);
    }

    @Test
    @DisplayName("empate de pontos: ordem alfabética do nome")
    void tieBreakByName() {
        assertTrue(ana.compareTo(caio) < 0);
        assertTrue(caio.compareTo(ana) > 0);
        assertEquals(0, ana.compareTo(new Player("Ana", 90)));
    }

    @Test
    @DisplayName("Collections.sort usa a ordem natural")
    void naturalOrder() {
        List<Player> players = new ArrayList<>(List.of(duda, caio, ana, bia));
        Collections.sort(players);
        assertEquals(List.of(bia, ana, caio, duda), players);
    }

    @Test
    @DisplayName("top(n) devolve os n melhores sem alterar a lista original")
    void top() {
        List<Player> original = new ArrayList<>(List.of(duda, caio, ana, bia));
        assertEquals(List.of(bia, ana), Leaderboard.top(original, 2));
        assertEquals(List.of(duda, caio, ana, bia), original, "a lista recebida não pode mudar");
        assertEquals(4, Leaderboard.top(original, 10).size());
    }
}
