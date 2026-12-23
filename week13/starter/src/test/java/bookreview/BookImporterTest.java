package bookreview;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

// Task 3. BookImporter reads many lines at the same time, with a pool of threads.
class BookImporterTest {

    @Test
    void importsManyLinesInParallel() throws InterruptedException {
        BookRepository repository = new SynchronizedBookRepository(new InMemoryBookRepository());
        List<String> lines = new ArrayList<>();
        for (int i = 1; i <= 500; i++) {
            lines.add("ebook;Book " + i + ";Author " + i + ";Genre;2000;1.0");
        }
        ImportResult result = new BookImporter(repository, 4).importAll(lines);
        assertEquals(new ImportResult(500, 0, 0), result);
        assertEquals(500, repository.count());
    }

    @Test
    void countsDuplicatesAndBadLines() throws InterruptedException {
        BookRepository repository = new SynchronizedBookRepository(new InMemoryBookRepository());
        List<String> lines = List.of(
                "printed;Emma;Jane Austen;Classic;1815;474",
                "ebook;Dune;Frank Herbert;Science fiction;1965;1.4",
                "printed;Emma;Jane Austen;Classic;1815;474",
                "this is not a book",
                "audio;Neuromancer;William Gibson;Science fiction;1984;not a number");
        ImportResult result = new BookImporter(repository, 3).importAll(lines);
        assertEquals(new ImportResult(2, 1, 2), result);
        assertEquals(2, repository.count());
    }

    @Test
    void anEmptyListImportsNothing() throws InterruptedException {
        BookRepository repository = new SynchronizedBookRepository(new InMemoryBookRepository());
        assertEquals(new ImportResult(0, 0, 0), new BookImporter(repository, 2).importAll(List.of()));
    }
}
