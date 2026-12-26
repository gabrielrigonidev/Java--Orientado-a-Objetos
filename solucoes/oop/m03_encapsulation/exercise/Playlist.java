package oop.m03_encapsulation.exercise;

import java.util.ArrayList;
import java.util.List;

/** Solução do exercício 3.2. */
public class Playlist {

    private final String name;
    private final List<Song> songs = new ArrayList<>();

    public Playlist(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nome da playlist é obrigatório");
        }
        this.name = name;
    }

    public void add(Song song) {
        if (song == null) {
            throw new IllegalArgumentException("Música não pode ser null");
        }
        songs.add(song);
    }

    public boolean remove(String title) {
        for (int i = 0; i < songs.size(); i++) {
            if (songs.get(i).getTitle().equals(title)) {
                songs.remove(i);
                return true;
            }
        }
        return false;
    }

    public List<Song> getSongs() {
        return List.copyOf(songs);
    }

    public int totalSeconds() {
        int total = 0;
        for (Song song : songs) {
            total += song.getSeconds();
        }
        return total;
    }

    public String getName() {
        return name;
    }
}
