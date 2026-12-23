package bookreview;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

// The stretch of week 12, now part of the project: ReviewService is safe for many threads.
// Eight threads add 500 reviews each, at the same time. Not one review may be lost.
class ReviewServiceThreadsTest {

    @Test
    void manyThreadsAddReviews() throws Exception {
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
    }
}
