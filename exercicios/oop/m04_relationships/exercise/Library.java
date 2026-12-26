package oop.m04_relationships.exercise;

import java.util.ArrayList;
import java.util.List;

/**
 * Exercício 4.2 — Biblioteca
 *
 * A biblioteca AGREGA livros: eles são criados fora e só registrados aqui (Book já está pronta).
 *
 * Regras:
 * - addBook(book): registra o livro. Um ISBN já cadastrado → IllegalArgumentException.
 * - lend(isbn): empresta. Devolve false se o ISBN não existe ou o livro já está emprestado.
 * - giveBack(isbn): devolve. Devolve false se o ISBN não existe ou o livro não estava emprestado.
 * - availableBooks(): livros disponíveis, na ordem de cadastro.
 * - findByAuthor(author): livros desse autor (disponíveis ou não), na ordem de cadastro.
 *
 * Dica: crie um método private findByIsbn(String isbn) que devolve o Book ou null,
 * e use nos três métodos que recebem ISBN.
 *
 * Teste: testes/oop/m04_relationships/exercise/LibraryTest.java
 */
public class Library {

    private final List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        // TODO
        throw new UnsupportedOperationException("TODO: Library.addBook()");
    }

    public boolean lend(String isbn) {
        // TODO
        throw new UnsupportedOperationException("TODO: Library.lend()");
    }

    public boolean giveBack(String isbn) {
        // TODO
        throw new UnsupportedOperationException("TODO: Library.giveBack()");
    }

    public List<Book> availableBooks() {
        // TODO
        throw new UnsupportedOperationException("TODO: Library.availableBooks()");
    }

    public List<Book> findByAuthor(String author) {
        // TODO
        throw new UnsupportedOperationException("TODO: Library.findByAuthor()");
    }
}
