package oop.m03_encapsulation.exercise;

import java.util.ArrayList;
import java.util.List;

/**
 * Exercício 3.2 — Playlist que não vaza a lista interna
 *
 * Regras:
 * - Construtor: nome obrigatório (null ou em branco → IllegalArgumentException).
 * - add(song): song null → IllegalArgumentException.
 * - remove(title): remove a primeira música com esse título. Devolve true se removeu.
 * - getSongs(): devolve as músicas na ordem em que foram adicionadas, em uma lista que
 *   NÃO pode ser usada para alterar a playlist (add() nela deve lançar UnsupportedOperationException).
 * - totalSeconds(): soma das durações.
 *
 * Teste: testes/oop/m03_encapsulation/exercise/PlaylistTest.java
 */
public class Playlist {

    private final String name;
    private final List<Song> songs = new ArrayList<>();

    public Playlist(String name) {
        // TODO
        throw new UnsupportedOperationException("TODO: construtor de Playlist");
    }

    public void add(Song song) {
        // TODO
        throw new UnsupportedOperationException("TODO: Playlist.add()");
    }

    public boolean remove(String title) {
        // TODO: dica: percorra a lista e compare títulos com equals()
        throw new UnsupportedOperationException("TODO: Playlist.remove()");
    }

    public List<Song> getSongs() {
        // TODO: nunca devolva o atributo songs diretamente
        throw new UnsupportedOperationException("TODO: Playlist.getSongs()");
    }

    public int totalSeconds() {
        // TODO
        throw new UnsupportedOperationException("TODO: Playlist.totalSeconds()");
    }

    public String getName() {
        return name;
    }
}
