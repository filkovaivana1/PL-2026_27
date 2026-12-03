package bookreview;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

// Task 2. One test for every sentence of the specification at the top of ReviewSummary.
// Against the class of the AI assistant, five of these tests are red, one for each bug.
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

    // Bug 1: int division.
    @Test
    void theAverageOf5And4Is4Point5() {
        List<Review> reviews = List.of(review(ana, 5), review(marko, 4));
        assertEquals(4.5, ReviewSummary.average(reviews));
    }

    // Bug 2: 0 / 0 with int values.
    @Test
    void theAverageOfNoReviewsIs0() {
        assertEquals(0.0, ReviewSummary.average(List.of()));
    }

    @Test
    void theMedianOfAnOddCountIsTheMiddle() {
        List<Review> reviews = new ArrayList<>(List.of(review(ana, 5), review(ana, 1), review(ana, 4)));
        assertEquals(4.0, ReviewSummary.median(reviews));
    }

    @Test
    void theMedianOfAnEvenCountIsTheMeanOfTheTwoMiddles() {
        List<Review> reviews = new ArrayList<>(
                List.of(review(ana, 5), review(ana, 1), review(ana, 4), review(ana, 2)));
        assertEquals(3.0, ReviewSummary.median(reviews));
    }

    @Test
    void theMedianOfNoReviewsIs0() {
        assertEquals(0.0, ReviewSummary.median(new ArrayList<>()));
    }

    // Bug 3: the list of the caller was sorted.
    @Test
    void theMedianDoesNotChangeTheList() {
        List<Review> reviews = new ArrayList<>(List.of(review(ana, 5), review(ana, 1), review(ana, 4)));
        List<Review> before = List.copyOf(reviews);
        ReviewSummary.median(reviews);
        assertEquals(before, reviews);
    }

    // Bug 4: > instead of >=.
    @Test
    void exactly4Point5IsExcellent() {
        assertEquals("excellent", ReviewSummary.label(4.5));
    }

    @Test
    void exactly3IsGood() {
        assertEquals("good", ReviewSummary.label(3.0));
    }

    @Test
    void justBelow3IsWeak() {
        assertEquals("weak", ReviewSummary.label(2.9));
    }

    // Bug 5: == on strings. A username typed in a form is a new String object.
    @Test
    void countByFindsTheUserByTheTextOfTheName() {
        List<Review> reviews = List.of(review(ana, 5), review(marko, 4), review(ana, 3));
        String typed = new String("ana");
        assertEquals(2, ReviewSummary.countBy(reviews, typed));
    }

    @Test
    void countByAnUnknownUserIs0() {
        List<Review> reviews = List.of(review(ana, 5));
        assertEquals(0, ReviewSummary.countBy(reviews, "nobody"));
    }
}
