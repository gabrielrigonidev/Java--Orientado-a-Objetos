package oop.m10_object_methods.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Aula 10 · Exercício 10.1 · Book equals/hashCode/toString e Comparators")
class BookTest {

    private final Book cleanCode = new Book("978-0132350884", "Clean Code", "Robert Martin", 2008);
    private final Book cleanCodeTypo = new Book("978-0132350884", "Clean Cod", "R. Martin", 2009);
    private final Book refactoring = new Book("978-0134757599", "Refactoring", "Martin Fowler", 2018);
    private final Book cleanArch = new Book("978-0134494166", "Clean Architecture", "Robert Martin", 2017);

    @Test
    @DisplayName("mesmo ISBN = mesmo livro, mesmo com outros dados diferentes")
    void equalsByIsbn() {
        assertEquals(cleanCode, cleanCodeTypo);
        assertNotEquals(cleanCode, refactoring);
    }

    @Test
    @DisplayName("equals lida com null, outro tipo e o próprio objeto")
    void equalsEdgeCases() {
        assertEquals(cleanCode, cleanCode);
        assertNotEquals(null, cleanCode);
        assertNotEquals(cleanCode, "Clean Code");
    }

    @Test
    @DisplayName("hashCode coerente: HashSet não aceita duplicado e HashMap acha pela chave")
    void hashCodeConsistent() {
        assertEquals(cleanCode.hashCode(), cleanCodeTypo.hashCode());
        Set<Book> set = new HashSet<>(List.of(cleanCode, cleanCodeTypo, refactoring));
        assertEquals(2, set.size());
        Map<Book, Integer> stock = new HashMap<>();
        stock.put(cleanCode, 3);
        assertEquals(3, stock.get(cleanCodeTypo));
    }

    @Test
    @DisplayName("toString no formato 'Título (Autor, Ano)'")
    void toStringFormat() {
        assertEquals("Clean Code (Robert Martin, 2008)", cleanCode.toString());
    }

    @Test
    @DisplayName("contains() de List usa equals")
    void listContainsUsesEquals() {
        assertTrue(List.of(cleanCode).contains(cleanCodeTypo));
    }

    @Test
    @DisplayName("byTitle() ordena por título")
    void byTitle() {
        List<Book> books = new ArrayList<>(List.of(refactoring, cleanCode, cleanArch));
        books.sort(BookComparators.byTitle());
        assertEquals(List.of(cleanArch, cleanCode, refactoring), books);
    }

    @Test
    @DisplayName("byAuthorThenNewest() ordena por autor e, no mesmo autor, do mais novo")
    void byAuthorThenNewest() {
        List<Book> books = new ArrayList<>(List.of(cleanCode, refactoring, cleanArch));
        books.sort(BookComparators.byAuthorThenNewest());
        assertEquals(List.of(refactoring, cleanArch, cleanCode), books);
    }
}
