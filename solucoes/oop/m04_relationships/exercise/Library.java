package oop.m04_relationships.exercise;

import java.util.ArrayList;
import java.util.List;

/** Solução do exercício 4.2. */
public class Library {

    private final List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        if (findByIsbn(book.getIsbn()) != null) {
            throw new IllegalArgumentException("ISBN já cadastrado: " + book.getIsbn());
        }
        books.add(book);
    }

    public boolean lend(String isbn) {
        Book book = findByIsbn(isbn);
        return book != null && book.lend();
    }

    public boolean giveBack(String isbn) {
        Book book = findByIsbn(isbn);
        return book != null && book.giveBack();
    }

    public List<Book> availableBooks() {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.isAvailable()) {
                result.add(book);
            }
        }
        return result;
    }

    public List<Book> findByAuthor(String author) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.getAuthor().equals(author)) {
                result.add(book);
            }
        }
        return result;
    }

    private Book findByIsbn(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }
        return null;
    }
}
