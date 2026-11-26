package bookreview;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

// Week 8: the service gets its repository from outside, through the constructor.
// Week 9: it refuses bad input with exceptions.
public class ReviewService {
    private final BookRepository books;
    private final List<Review> reviews = new ArrayList<>();

    public ReviewService(BookRepository books) {
        this.books = books;
    }

    // Task 1: rewrite this method in one line with books.findOptional(bookId) and orElseThrow.
    public Book findBook(int bookId) {
        return books.findOptional(bookId).orElseThrow(() -> new BookNotFoundException(bookId));
//        Book book = books.findById(bookId);
//        if (book == null) {
//            throw new BookNotFoundException(bookId);
//        }
//        return book;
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

    // Task 3: write every method below as one stream pipeline. No for loops.
    // reviewCount and averageRating still work with loops from week 9: rewrite them too.
    public int reviewCount(int bookId) {

        return (int) reviews.stream()
                .filter(review -> review.book().getId() == bookId)
                .count();

        //        int count = 0;
//        for (Review review : reviews) {
//            if (review.book().getId() == bookId) {
//                count++;
//            }
//        }
//        return count;
    }

    // 0.0 when the book has no review.
    public double averageRating(int bookId) {
        return reviews.stream()
                .filter(r -> r.book().getId() == bookId)
                .mapToInt(Review::rating)
                .average()
                .orElse(0.0);

//        int sum = 0;
//        int count = 0;
//        for (Review review : reviews) {
//            if (review.book().getId() == bookId) {
//                sum += review.rating();
//                count++;
//            }
//        }
//        if (count == 0) {
//            return 0.0;
//        }
//        return (double) sum / count;
    }

    // The reviews written by one user, in the order they were added.
    public List<Review> reviewsBy(String username) {
        return re
    }

    // Title of the book to its average rating, sorted by title. Books without reviews do not appear.
    public Map<String, Double> averagePerTitle() {
        return new TreeMap<>(); // TODO
    }

    // The n books with the highest average rating. Equal averages: alphabetical by title.
    // Books without reviews do not appear.
    public List<Book> topRated(int n) {
        return List.of(); // TODO
    }

    // The books of one author, sorted with compareTo of Book.
    public List<Book> booksByAuthorSorted(String author) {
        return books.findByAuthor(author).stream()
                .sorted()
                .toList();
    }
}
