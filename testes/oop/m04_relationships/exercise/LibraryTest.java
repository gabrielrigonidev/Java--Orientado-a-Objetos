package oop.m04_relationships.exercise;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Aula 04 · Exercício 4.2 · Library")
class LibraryTest {

    private Library library;
    private Book cleanCode;
    private Book refactoring;
    private Book cleanArchitecture;

    @BeforeEach
    void setUp() {
        library = new Library();
        cleanCode = new Book("111", "Clean Code", "Robert Martin");
        refactoring = new Book("222", "Refactoring", "Martin Fowler");
        cleanArchitecture = new Book("333", "Clean Architecture", "Robert Martin");
        library.addBook(cleanCode);
        library.addBook(refactoring);
        library.addBook(cleanArchitecture);
    }

    @Test
    @DisplayName("ISBN repetido é recusado")
    void duplicateIsbn() {
        assertThrows(IllegalArgumentException.class,
                () -> library.addBook(new Book("111", "Outro", "Alguém")));
    }

    @Test
    @DisplayName("empresta livro disponível e recusa se já emprestado ou inexistente")
    void lend() {
        assertTrue(library.lend("222"));
        assertFalse(refactoring.isAvailable());
        assertFalse(library.lend("222"));
        assertFalse(library.lend("999"));
    }

    @Test
    @DisplayName("devolve só o que estava emprestado")
    void giveBack() {
        assertFalse(library.giveBack("111"), "não estava emprestado");
        library.lend("111");
        assertTrue(library.giveBack("111"));
        assertTrue(cleanCode.isAvailable());
        assertFalse(library.giveBack("999"));
    }

    @Test
    @DisplayName("availableBooks() lista os disponíveis na ordem de cadastro")
    void availableBooks() {
        library.lend("111");
        assertEquals(List.of(refactoring, cleanArchitecture), library.availableBooks());
    }

    @Test
    @DisplayName("findByAuthor() traz emprestados e disponíveis")
    void findByAuthor() {
        library.lend("333");
        assertEquals(List.of(cleanCode, cleanArchitecture), library.findByAuthor("Robert Martin"));
        assertTrue(library.findByAuthor("Ninguém").isEmpty());
    }
}
