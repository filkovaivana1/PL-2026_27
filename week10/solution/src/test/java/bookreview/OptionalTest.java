package bookreview;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Optional;
import org.junit.jupiter.api.Test;

// Task 1 (warm up). This file does not compile until BookRepository has the default method findOptional.
class OptionalTest {

    @Test
    void task1_findOptionalWorksForEveryRepository() {
        Book emma = new PrintedBook("Emma", "Jane Austen", "Classic", 1815, 474);
        for (BookRepository repository : new BookRepository[] {new InMemoryBookRepository(), new MapBookRepository()}) {
            repository.add(emma);
            Optional<Book> found = repository.findOptional(emma.getId());
            assertTrue(found.isPresent());
            assertEquals("Emma", found.get().getTitle());
            assertTrue(repository.findOptional(-1).isEmpty());
        }
    }

    @Test
    void task1_findBookUsesTheOptional() {
        BookRepository repository = new MapBookRepository();
        Book dune = new EBook("Dune", "Frank Herbert", "Science fiction", 1965, 1.4);
        repository.add(dune);
        ReviewService service = new ReviewService(repository);
        assertEquals(dune, service.findBook(dune.getId()));
        assertThrows(BookNotFoundException.class, () -> service.findBook(-1));
    }
}
