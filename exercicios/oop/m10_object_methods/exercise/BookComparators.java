package oop.m10_object_methods.exercise;

import java.util.Comparator;

/**
 * Exercício 10.1 (parte 2) — Ordens diferentes para livros, sem mexer na classe Book
 *
 * - byTitle(): ordem alfabética de título.
 * - byAuthorThenNewest(): por autor (alfabética); mesmo autor, do mais novo para o mais antigo.
 *
 * Dica: Comparator.comparing(Book::getAuthor).thenComparing(...) e reversed().
 */
public final class BookComparators {

    private BookComparators() {
    }

    public static Comparator<Book> byTitle() {
        // TODO
        throw new UnsupportedOperationException("TODO: BookComparators.byTitle()");
    }

    public static Comparator<Book> byAuthorThenNewest() {
        // TODO
        throw new UnsupportedOperationException("TODO: BookComparators.byAuthorThenNewest()");
    }
}
