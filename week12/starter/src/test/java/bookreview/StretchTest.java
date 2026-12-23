package bookreview;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

// Stretch. Make ReviewService safe for many threads.
// Its list of reviews is an ArrayList: two threads that add at the same time can lose a review.
// Hint: java.util.concurrent.CopyOnWriteArrayList is a List that many threads can use,
// and the stream pipelines of week 10 keep working on it.
// To activate this test, remove the two comment lines marked below.
class StretchTest {

    @Test
    void stretch_manyThreadsAddReviews() throws Exception {
        /* remove this line when ReviewService is safe for many threads
        BookRepository repository = new InMemoryBookRepository();
        Book dune = new EBook("Dune", "Frank Herbert", "Science fiction", 1965, 1.4);
        repository.add(dune);
        ReviewService service = new ReviewService(repository);
        List<Thread> threads = new ArrayList<>();
        for (int t = 0; t < 8; t++) {
            User user = new User("user" + t, "user" + t + "@uacs.edu.mk");
            Thread thread = new Thread(() -> {
                for (int i = 0; i < 500; i++) {
                    try {
                        service.addReview(user, dune.getId(), 5, "");
                    } catch (InvalidRatingException e) {
                        throw new IllegalStateException(e);
                    }
                }
            });
            thread.start();
            threads.add(thread);
        }
        for (Thread thread : threads) {
            thread.join();
        }
        assertEquals(4_000, service.reviewCount(dune.getId()));
        remove this line when ReviewService is safe for many threads */
    }
}
