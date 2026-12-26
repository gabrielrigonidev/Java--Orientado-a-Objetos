package oop.m03_encapsulation.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Aula 03 · Exercício 3.2 · Playlist")
class PlaylistTest {

    @Test
    @DisplayName("nome obrigatório")
    void nameIsRequired() {
        assertThrows(IllegalArgumentException.class, () -> new Playlist(""));
        assertThrows(IllegalArgumentException.class, () -> new Playlist(null));
    }

    @Test
    @DisplayName("adiciona na ordem e soma a duração")
    void addAndTotal() {
        Playlist p = new Playlist("Estudo");
        p.add(new Song("Lo-fi 1", 180));
        p.add(new Song("Lo-fi 2", 200));
        assertEquals(380, p.totalSeconds());
        assertEquals("Lo-fi 1", p.getSongs().get(0).getTitle());
        assertEquals("Lo-fi 2", p.getSongs().get(1).getTitle());
    }

    @Test
    @DisplayName("música null é recusada")
    void nullSong() {
        Playlist p = new Playlist("Estudo");
        assertThrows(IllegalArgumentException.class, () -> p.add(null));
    }

    @Test
    @DisplayName("remove pelo título e devolve se conseguiu")
    void remove() {
        Playlist p = new Playlist("Estudo");
        p.add(new Song("A", 100));
        p.add(new Song("B", 100));
        assertTrue(p.remove("A"));
        assertFalse(p.remove("não existe"));
        assertEquals(1, p.getSongs().size());
        assertEquals(100, p.totalSeconds());
    }

    @Test
    @DisplayName("a lista devolvida não altera a playlist")
    void getSongsDoesNotLeak() {
        Playlist p = new Playlist("Estudo");
        p.add(new Song("A", 100));
        List<Song> songs = p.getSongs();
        assertThrows(UnsupportedOperationException.class, () -> songs.add(new Song("Intrusa", 999)));
        assertEquals(1, p.getSongs().size());
        assertEquals(100, p.totalSeconds());
    }
}
