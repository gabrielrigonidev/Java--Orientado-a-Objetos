package oop.m03_encapsulation.exercise;

/** Classe pronta, usada pela Playlist. Imutável: atributos final e sem setters. */
public class Song {

    private final String title;
    private final int seconds;

    public Song(String title, int seconds) {
        this.title = title;
        this.seconds = seconds;
    }

    public String getTitle() {
        return title;
    }

    public int getSeconds() {
        return seconds;
    }
}
