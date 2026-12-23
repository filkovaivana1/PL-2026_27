package bookreview;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

// Week 8: the service gets its repository from outside, through the constructor.
// Week 9: it refuses bad input with exceptions.
// Week 12 stretch: it is safe for many threads.
// Week 13: a @Component. The Container passes a BookRepository to its constructor.
@Component
public class ReviewService {
    private final BookRepository books;
    // Week 12 stretch: a list that many threads can use at the same time.
    private final List<Review> reviews = new CopyOnWriteArrayList<>();

    public ReviewService(BookRepository books) {
        this.books = books;
    }

    // Week 9: the book, or a BookNotFoundException. Week 10: written with Optional.
    public Book findBook(int bookId) {
        return books.findOptional(bookId).orElseThrow(() -> new BookNotFoundException(bookId));
    }

    // Week 9: bad input is refused with an exception, not with false.
    public void addReview(User user, int bookId, int rating, String text) throws InvalidRatingException {
        if (user == null) {
            throw new IllegalArgumentException("user must not be null");
        }
        Book book = findBook(bookId);
        if (rating < 1 || rating > 5) {
            throw new InvalidRatingException(rating);
        }
        reviews.add(new Review(user, book, rating, text));
    }

    // Week 10, task 3: every method below is one stream pipeline. No for loops.
    public int reviewCount(int bookId) {
        return (int) reviews.stream()
                .filter(r -> r.book().getId() == bookId)
                .count();
    }

    // 0.0 when the book has no review.
    public double averageRating(int bookId) {
        return reviews.stream()
                .filter(r -> r.book().getId() == bookId)
                .mapToInt(Review::rating)
                .average()
                .orElse(0.0);
    }

    // The reviews written by one user, in the order they were added.
    public List<Review> reviewsBy(String username) {
        return reviews.stream()
                .filter(r -> r.user().getUsername().equals(username))
                .toList();
    }

    // Title of the book to its average rating, sorted by title. Books without reviews do not appear.
    public Map<String, Double> averagePerTitle() {
        return reviews.stream()
                .collect(Collectors.groupingBy(r -> r.book().getTitle(), TreeMap::new,
                        Collectors.averagingInt(Review::rating)));
    }

    // The n books with the highest average rating. Equal averages: alphabetical by title.
    // Books without reviews do not appear.
    public List<Book> topRated(int n) {
        return reviews.stream()
                .map(Review::book)
                .distinct()
                .sorted(Comparator.comparingDouble((Book b) -> averageRating(b.getId())).reversed()
                        .thenComparing(Book::getTitle))
                .limit(n)
                .toList();
    }

    // The books of one author, sorted with compareTo of Book.
    public List<Book> booksByAuthorSorted(String author) {
        return books.findByAuthor(author).stream()
                .sorted()
                .toList();
    }

    // Week 10, stretch: the n most used words in all review texts, as "count word".
    // The pipeline of Doug McIlroy from the lecture.
    public List<String> mostUsedWords(int n) {
        return reviews.stream()
                .flatMap(r -> Arrays.stream(r.text().split("[^A-Za-z]+")))
                .filter(w -> !w.isEmpty())
                .map(String::toLowerCase)
                .collect(Collectors.groupingBy(w -> w, TreeMap::new, Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(n)
                .map(e -> e.getValue() + " " + e.getKey())
                .toList();
    }
}
