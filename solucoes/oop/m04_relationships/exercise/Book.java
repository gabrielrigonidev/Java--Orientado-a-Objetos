package oop.m04_relationships.exercise;

/** Classe pronta. Usada pela biblioteca. */
public class Book {

    private final String isbn;
    private final String title;
    private final String author;
    private boolean available = true;

    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
    }

    public boolean isAvailable() {
        return available;
    }

    /** Marca como emprestado. Devolve false se já estava emprestado. */
    public boolean lend() {
        if (!available) {
            return false;
        }
        available = false;
        return true;
    }

    /** Marca como devolvido. Devolve false se não estava emprestado. */
    public boolean giveBack() {
        if (available) {
            return false;
        }
        available = true;
        return true;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }
}
