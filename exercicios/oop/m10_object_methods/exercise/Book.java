package oop.m10_object_methods.exercise;

/**
 * Exercício 10.1 — Livro com igualdade pelo ISBN
 *
 * - Dois livros são iguais quando têm o mesmo ISBN, mesmo que título ou ano estejam diferentes
 *   (ex.: cadastro com erro de digitação).
 * - hashCode coerente com equals.
 * - toString(): "Clean Code (Robert Martin, 2008)"
 *
 * Teste: testes/oop/m10_object_methods/exercise/BookTest.java
 */
public class Book {

    private final String isbn;
    private final String title;
    private final String author;
    private final int year;

    public Book(String isbn, String title, String author, int year) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.year = year;
    }

    // TODO: sobrescrever equals(Object o)

    // TODO: sobrescrever hashCode()

    // TODO: sobrescrever toString()

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }
}
