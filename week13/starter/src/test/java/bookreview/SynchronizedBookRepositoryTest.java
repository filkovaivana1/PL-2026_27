package bookreview;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.IntConsumer;
import org.junit.jupiter.api.Test;

// Task 2. The rules of every repository (the contract of week 8), plus two tests with many threads.
class SynchronizedBookRepositoryTest extends BookRepositoryContract {

    @Override
    protected BookRepository createRepository() {
        return new SynchronizedBookRepository(new InMemoryBookRepository());
    }

    @Test
    void manyThreadsAddDifferentBooks() throws InterruptedException {
        runTogether(4, t -> {
            for (int i = 0; i < 2_000; i++) {
                repository.add(new EBook("Book " + t + "." + i, "Author", "Genre", 2000, 1.0));
            }
        });
        assertEquals(8_000, repository.count());
    }

    @Test
    void manyThreadsAddTheSameBookButOnlyOneWins() throws InterruptedException {
        for (int round = 0; round < 200; round++) {
            BookRepository fresh = createRepository();
            AtomicInteger accepted = new AtomicInteger();
            runTogether(8, t -> {
                if (fresh.add(new EBook("Dune", "Frank Herbert", "Science fiction", 1965, 1.4))) {
                    accepted.incrementAndGet();
                }
            });
            assertEquals(1, accepted.get(), "books accepted in round " + round);
            assertEquals(1, fresh.count());
        }
    }

    // Starts n threads that run the job at the same moment, and waits until all are finished.
    // The job gets the number of its thread: 0, 1, 2 ...
    private static void runTogether(int n, IntConsumer job) throws InterruptedException {
        CountDownLatch start = new CountDownLatch(1);
        List<Thread> threads = new ArrayList<>();
        for (int t = 0; t < n; t++) {
            int number = t;
            Thread thread = new Thread(() -> {
                try {
                    start.await();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                job.accept(number);
            });
            thread.start();
            threads.add(thread);
        }
        start.countDown();
        for (Thread thread : threads) {
            thread.join();
        }
    }
}
