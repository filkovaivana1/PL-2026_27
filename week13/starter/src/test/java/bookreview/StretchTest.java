package bookreview;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

// Stretch. Build the heart of JUnit: an annotation @Check and a class MiniRunner
// with public static List<String> run(Class<?> checks).
// run creates a new object for every method marked with @Check, calls the method,
// and returns one line per check, sorted by method name: "passed name" or "FAILED name: message".
// The lecture example MiniJUnit.java shows the idea.
// To activate this test, remove the four comment lines marked below.
class StretchTest {
    /* remove this line when Check and MiniRunner exist
    public static class SampleChecks {
        @Check
        public void works() {
        }

        @Check
        public void broken() {
            throw new AssertionError("boom");
        }

        public void notACheck() {
            throw new AssertionError("this must never run");
        }
    }
    remove this line when Check and MiniRunner exist */

    @Test
    void stretch_miniRunner() {
        /* remove this line when Check and MiniRunner exist
        assertEquals(List.of("FAILED broken: boom", "passed works"), MiniRunner.run(SampleChecks.class));
        remove this line when Check and MiniRunner exist */
    }
}
