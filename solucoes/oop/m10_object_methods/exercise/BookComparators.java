package oop.m10_object_methods.exercise;

import java.util.Comparator;

/** Solução do exercício 10.1 (parte 2). */
public final class BookComparators {

    private BookComparators() {
    }

    public static Comparator<Book> byTitle() {
        return Comparator.comparing(Book::getTitle);
    }

    public static Comparator<Book> byAuthorThenNewest() {
        return Comparator.comparing(Book::getAuthor)
                .thenComparing(Comparator.comparingInt(Book::getYear).reversed());
    }
}
