package bookreview;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

// Task 2. One test for every sentence of the specification at the top of ReviewSummary.
// A red test is a bug you found. Do not fix the class before the test is red.
class ReviewSummaryTest {
    private final User ana = new User("ana", "ana@uacs.edu.mk");
    private final User marko = new User("marko", "marko@uacs.edu.mk");
    private final Book dune = new EBook("Dune", "Frank Herbert", "Science fiction", 1965, 1.4);

    // A small helper, so that every test stays short.
    private Review review(User user, int rating) {
        return new Review(user, dune, rating, "");
    }

    @Test
    void anAverageOf3Point2IsGood() {
        assertEquals("good", ReviewSummary.label(3.2));
    }

    // TODO average: the mean rating, for example 4.5. An empty list gives 0.0.
    // TODO median: odd count, even count, empty list, and the list of the caller must not change.
    // TODO label: the values exactly on a boundary, and one just below.
    // TODO countBy: the username arrives from outside, for example new String("ana").
}
