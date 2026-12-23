package bookreview;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

// Task 2. Three classes are marked as components, and the container accepts only those.
class ComponentTest {

    @Test
    void threeClassesAreComponents() {
        assertTrue(InMemoryBookRepository.class.isAnnotationPresent(Component.class));
        assertTrue(MapBookRepository.class.isAnnotationPresent(Component.class));
        assertTrue(ReviewService.class.isAnnotationPresent(Component.class));
    }

    @Test
    void registerAcceptsAComponent() {
        Container container = new Container();
        assertDoesNotThrow(() -> container.register(ReviewService.class));
    }

    @Test
    void registerRefusesAClassWithoutComponent() {
        Container container = new Container();
        assertThrows(IllegalArgumentException.class, () -> container.register(User.class));
    }
}
