package bookreview;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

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

    public ImportResult importAll(List<String> lines) throws InterruptedException {
        List<Future<Boolean>> results = new ArrayList<>();
        try (ExecutorService pool = Executors.newFixedThreadPool(threads)) {
            for (String line : lines) {
                results.add(pool.submit(() -> repository.add(BookLines.fromLine(line))));
            }
            int imported = 0;
            int duplicates = 0;
            int failed = 0;
            for (Future<Boolean> result : results) {
                try {
                    if (result.get()) {
                        imported++;
                    } else {
                        duplicates++;
                    }
                } catch (ExecutionException e) {
                    failed++;
                }
            }
            return new ImportResult(imported, duplicates, failed);
        }
    }
}
