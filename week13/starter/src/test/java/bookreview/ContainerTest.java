package bookreview;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Task 3. The container creates objects, wires them together, and creates each one only once.
class ContainerTest {
    private Container container;

    @BeforeEach
    void setUp() {
        container = new Container();
    }

    @Test
    void getCreatesAComponent() {
        container.register(InMemoryBookRepository.class);
        InMemoryBookRepository repository = container.get(InMemoryBookRepository.class);
        assertEquals(0, repository.count());
    }

    @Test
    void getFindsTheImplementationOfAnInterface() {
        container.register(InMemoryBookRepository.class);
        assertInstanceOf(InMemoryBookRepository.class, container.get(BookRepository.class));
    }

    @Test
    void getReturnsTheSameObjectEveryTime() {
        container.register(InMemoryBookRepository.class);
        BookRepository first = container.get(BookRepository.class);
        assertSame(first, container.get(BookRepository.class));
        assertSame(first, container.get(InMemoryBookRepository.class));
    }

    @Test
    void getWiresTheRepositoryIntoTheService() throws Exception {
        container.register(ReviewService.class);
        container.register(InMemoryBookRepository.class);
        ReviewService service = container.get(ReviewService.class);
        Book dune = new EBook("Dune", "Frank Herbert", "Science fiction", 1965, 1.4);
        container.get(BookRepository.class).add(dune);
        assertSame(dune, service.findBook(dune.getId()));
    }

    @Test
    void anUnknownTypeIsRefused() {
        assertThrows(IllegalStateException.class, () -> container.get(ReviewService.class));
    }

    @Test
    void aMissingDependencyIsRefused() {
        container.register(ReviewService.class);
        assertThrows(IllegalStateException.class, () -> container.get(ReviewService.class));
    }

    @Test
    void twoCandidatesAreRefused() {
        container.register(InMemoryBookRepository.class);
        container.register(MapBookRepository.class);
        assertThrows(IllegalStateException.class, () -> container.get(BookRepository.class));
    }
}
