package bookreview;

import java.util.List;

// Week 12, task 2: a repository that many threads can use at the same time.
// It wraps another repository and passes every call on to it (a decorator, like the stretch of week 8).
// It already works with one thread. Make it safe for many threads.
// TODO: make every method synchronized, so that only one thread at a time is inside the repository.
public class SynchronizedBookRepository implements BookRepository {
    private final BookRepository inner;

    public SynchronizedBookRepository(BookRepository inner) {
        this.inner = inner;
    }

    @Override
    public boolean add(Book book) {
        return inner.add(book);
    }

    @Override
    public Book findById(int id) {
        return inner.findById(id);
    }

    @Override
    public List<Book> findAll() {
        return inner.findAll();
    }

    @Override
    public List<Book> findByAuthor(String author) {
        return inner.findByAuthor(author);
    }

    @Override
    public int count() {
        return inner.count();
    }
}
