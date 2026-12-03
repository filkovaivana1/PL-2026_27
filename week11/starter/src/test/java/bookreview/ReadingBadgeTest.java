package bookreview;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

// Task 1. ReadingBadge is correct. Write the tests that would catch a mistake at any boundary.
class ReadingBadgeTest {

    @Test
    void zeroBooksGiveNoBadge() {
        assertEquals("none", ReadingBadge.badgeFor(0));
    }

    // TODO one test for each boundary: 1, 4, 5, 9 and 10.
    // TODO one test that a negative number is refused. Use assertThrows.
}
