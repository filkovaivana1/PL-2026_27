package bookreview;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

// Stretch. ONE parameterized test for every boundary of ReadingBadge.
class StretchTest {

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
