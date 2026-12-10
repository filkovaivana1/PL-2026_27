package bookreview;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Task 3.
class ReviewStatsTest {
    private ReviewService service;
    private Book emma;
    private Book dune;
    private Book neuromancer;
    private final User ana = new User("ana", "ana@uacs.edu.mk");
    private final User marko = new User("marko", "marko@uacs.edu.mk");

    @BeforeEach
    void setUp() throws InvalidRatingException {
        BookRepository repository = new InMemoryBookRepository();
        emma = new PrintedBook("Emma", "Jane Austen", "Classic", 1815, 474);
        dune = new EBook("Dune", "Frank Herbert", "Science fiction", 1965, 1.4);
        neuromancer = new AudioBook("Neuromancer", "William Gibson", "Science fiction", 1984, 650);
        repository.add(emma);
        repository.add(dune);
        repository.add(neuromancer);
        repository.add(new PrintedBook("Persuasion", "Jane Austen", "Classic", 1817, 249));
        service = new ReviewService(repository);
        service.addReview(ana, dune.getId(), 5, "");
        service.addReview(marko, dune.getId(), 4, "");
        service.addReview(ana, emma.getId(), 3, "");
        service.addReview(marko, neuromancer.getId(), 5, "");
    }

    @Test
    void task3_countAndAverageStillWork() {
        assertEquals(2, service.reviewCount(dune.getId()));
        assertEquals(4.5, service.averageRating(dune.getId()));
        assertEquals(0.0, service.averageRating(-1));
    }

    @Test
    void task3_reviewsBy() {
        List<Review> byAna = service.reviewsBy("ana");
        assertEquals(2, byAna.size());
        assertEquals(dune, byAna.get(0).book());
        assertEquals(emma, byAna.get(1).book());
        assertTrue(service.reviewsBy("nobody").isEmpty());
    }

    @Test
    void task3_averagePerTitle() {
        assertEquals("{Dune=4.5, Emma=3.0, Neuromancer=5.0}", service.averagePerTitle().toString());
    }

    @Test
    void task3_topRated() {
        assertEquals(List.of(neuromancer, dune), service.topRated(2));
        assertEquals(List.of(neuromancer, dune, emma), service.topRated(10));
        assertTrue(service.topRated(0).isEmpty());
    }
}
