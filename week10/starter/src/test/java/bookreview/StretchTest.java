package bookreview;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

// Stretch. Add to ReviewService: List<String> mostUsedWords(int n).
// It takes the texts of all reviews and returns the n most used words as "count word",
// most used first, equal counts alphabetical. The pipeline of Doug McIlroy from the lecture.
// Hint: flatMap turns every text into a stream of words.
// To activate this test, remove the two comment lines marked below.
class StretchTest {

    @Test
    void stretch_mostUsedWords() throws Exception {
        /* remove this line when mostUsedWords exists
        BookRepository repository = new InMemoryBookRepository();
        Book dune = new EBook("Dune", "Frank Herbert", "Science fiction", 1965, 1.4);
        repository.add(dune);
        ReviewService service = new ReviewService(repository);
        User ana = new User("ana", "ana@uacs.edu.mk");
        service.addReview(ana, dune.getId(), 5, "A great book, a great world");
        service.addReview(ana, dune.getId(), 4, "Great, but long");
        assertEquals(List.of("3 great", "2 a", "1 book"), service.mostUsedWords(3));
        remove this line when mostUsedWords exists */
    }
}
