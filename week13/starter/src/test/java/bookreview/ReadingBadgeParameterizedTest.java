package bookreview;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

// The stretch of week 11, now part of the project: every boundary of ReadingBadge in one test.
class ReadingBadgeParameterizedTest {

    @ParameterizedTest
    @CsvSource({
        "0, none",
        "1, reader",
        "4, reader",
        "5, bookworm",
        "9, bookworm",
        "10, legend"
    })
    void theBadgeAtEveryBoundary(int booksRead, String badge) {
        assertEquals(badge, ReadingBadge.badgeFor(booksRead));
    }
}
