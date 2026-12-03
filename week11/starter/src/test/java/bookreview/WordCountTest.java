package bookreview;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

// The stretch of week 10, now part of the project: the n most used words in all reviews.
class WordCountTest {

    @Test
    void mostUsedWords() throws Exception {
        BookRepository repository = new InMemoryBookRepository();
        Book dune = new EBook("Dune", "Frank Herbert", "Science fiction", 1965, 1.4);
        repository.add(dune);
        ReviewService service = new ReviewService(repository);
        User ana = new User("ana", "ana@uacs.edu.mk");
        service.addReview(ana, dune.getId(), 5, "A great book, a great world");
        service.addReview(ana, dune.getId(), 4, "Great, but long");
        assertEquals(List.of("3 great", "2 a", "1 book"), service.mostUsedWords(3));
    }
}
