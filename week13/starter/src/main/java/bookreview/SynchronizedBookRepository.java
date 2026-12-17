package bookreview;

import java.util.List;

// Week 12, task 2: a repository that many threads can use at the same time.
// It wraps another repository and passes every call on to it (a decorator, like the stretch of week 8).
// Every method is synchronized: one lock, the object itself, so only one thread at a time is inside.
// add is the method that needs it most: "contains, then add" must happen as one step.
public class SynchronizedBookRepository implements BookRepository {
    private final BookRepository inner;

    public SynchronizedBookRepository(BookRepository inner) {
        this.inner = inner;
    }

    @Override
    public synchronized boolean add(Book book) {
        return inner.add(book);
    }

    @Override
    public synchronized Book findById(int id) {
        return inner.findById(id);
    }

    @Override
    public synchronized List<Book> findAll() {
        return inner.findAll();
    }

    @Override
    public synchronized List<Book> findByAuthor(String author) {
        return inner.findByAuthor(author);
    }

    @Override
    public synchronized int count() {
        return inner.count();
    }
}
