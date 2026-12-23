package bookreview;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

// Task 1. ReadingBadge is correct. These tests catch a mistake at any boundary.
class ReadingBadgeTest {

    @Test
    void zeroBooksGiveNoBadge() {
        assertEquals("none", ReadingBadge.badgeFor(0));
    }

    @Test
    void oneBookMakesAReader() {
        assertEquals("reader", ReadingBadge.badgeFor(1));
    }

    @Test
    void fourBooksAreStillAReader() {
        assertEquals("reader", ReadingBadge.badgeFor(4));
    }

    @Test
    void fiveBooksMakeABookworm() {
        assertEquals("bookworm", ReadingBadge.badgeFor(5));
    }

    @Test
    void nineBooksAreStillABookworm() {
        assertEquals("bookworm", ReadingBadge.badgeFor(9));
    }

    @Test
    void tenBooksMakeALegend() {
        assertEquals("legend", ReadingBadge.badgeFor(10));
    }

    @Test
    void aNegativeNumberIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> ReadingBadge.badgeFor(-1));
    }
}
