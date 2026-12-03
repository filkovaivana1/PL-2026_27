package bookreview;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

// Task 2.
class BookQueriesTest {
    private final Book emma = new PrintedBook("Emma", "Jane Austen", "Classic", 1815, 474);
    private final Book persuasion = new PrintedBook("Persuasion", "Jane Austen", "Classic", 1817, 249);
    private final Book dune = new EBook("Dune", "Frank Herbert", "Science fiction", 1965, 1.4);
    private final Book neuromancer = new AudioBook("Neuromancer", "William Gibson", "Science fiction", 1984, 650);
    private final List<Book> books = List.of(persuasion, dune, emma, neuromancer);

    @Test
    void task2_titlesBy() {
        assertEquals(List.of("Emma", "Persuasion"), BookQueries.titlesBy(books, "JANE AUSTEN"));
        assertTrue(BookQueries.titlesBy(books, "Nobody").isEmpty());
    }

    @Test
    void task2_countByGenre() {
        assertEquals("{Classic=2, Science fiction=2}", BookQueries.countByGenre(books).toString());
        assertTrue(BookQueries.countByGenre(List.of()).isEmpty());
    }

    @Test
    void task2_oldest() {
        assertEquals(emma, BookQueries.oldest(books).orElseThrow());
        assertTrue(BookQueries.oldest(List.of()).isEmpty());
    }

    @Test
    void task2_totalPagesCountsOnlyPrintedBooks() {
        assertEquals(723, BookQueries.totalPages(books));
        assertEquals(0, BookQueries.totalPages(List.of(dune, neuromancer)));
    }
}
