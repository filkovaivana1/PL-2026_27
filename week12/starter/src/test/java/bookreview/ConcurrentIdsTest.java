package bookreview;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import org.junit.jupiter.api.Test;

// Task 1. Every book gets its own id, even when many threads create books at the same time.
// A race does not happen in every run. This test tries five times.
class ConcurrentIdsTest {
    private static final int THREADS = 4;
    private static final int BOOKS_PER_THREAD = 10_000;

    @Test
    void idsStayUniqueWhenThreadsCreateBooksTogether() throws InterruptedException {
        for (int round = 1; round <= 5; round++) {
            Set<Integer> ids = ConcurrentHashMap.newKeySet();
            CountDownLatch start = new CountDownLatch(1);
            List<Thread> threads = new ArrayList<>();
            for (int t = 0; t < THREADS; t++) {
                Thread thread = new Thread(() -> {
                    awaitQuietly(start);
                    for (int i = 0; i < BOOKS_PER_THREAD; i++) {
                        ids.add(new EBook("Title", "Author", "Genre", 2000, 1.0).getId());
                    }
                });
                thread.start();
                threads.add(thread);
            }
            start.countDown();
            for (Thread thread : threads) {
                thread.join();
            }
            assertEquals(THREADS * BOOKS_PER_THREAD, ids.size(), "different ids in round " + round);
        }
    }

    // All threads wait here, so that they really start at the same moment.
    private static void awaitQuietly(CountDownLatch latch) {
        try {
            latch.await();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
