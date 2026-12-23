package bookreview;

import java.util.List;

// Week 12, task 3: imports many books at the same time, with a pool of threads.
// Each line has the format of week 9: kind;title;author;genre;year;size
public class BookImporter {
    private final BookRepository repository;
    private final int threads;

    // The repository must be safe for many threads, for example a SynchronizedBookRepository.
    public BookImporter(BookRepository repository, int threads) {
        this.repository = repository;
        this.threads = threads;
    }

    // TODO
    // 1. Create a pool: try (ExecutorService pool = Executors.newFixedThreadPool(threads)) { ... }
    // 2. For every line, submit a task that reads the line with BookLines.fromLine
    //    and adds the book to the repository. The task returns the boolean of add.
    //    Keep every Future<Boolean> in a list.
    // 3. Go through the futures. get() gives true (imported) or false (duplicate).
    //    A line that could not be read makes get() throw an ExecutionException: count it as failed.
    public ImportResult importAll(List<String> lines) throws InterruptedException {
        return new ImportResult(0, 0, 0);
    }
}
