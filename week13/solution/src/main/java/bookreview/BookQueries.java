package bookreview;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;

// Week 10, task 2: questions about a list of books, each answered with one stream pipeline.
public final class BookQueries {

    private BookQueries() {
    }

    // The titles of the books by this author (any case), sorted alphabetically.
    public static List<String> titlesBy(List<Book> books, String author) {
        return books.stream()
                .filter(b -> b.getAuthor().equalsIgnoreCase(author))
                .map(Book::getTitle)
                .sorted()
                .toList();
    }

    // How many books per genre, sorted by genre.
    public static Map<String, Long> countByGenre(List<Book> books) {
        return books.stream()
                .collect(Collectors.groupingBy(Book::getGenre, TreeMap::new, Collectors.counting()));
    }

    // The oldest book, or an empty Optional for an empty list.
    public static Optional<Book> oldest(List<Book> books) {
        return books.stream()
                .min(Comparator.comparingInt(Book::getYear));
    }

    // The sum of the pages of all printed books. Other kinds are ignored.
    public static int totalPages(List<Book> books) {
        return books.stream()
                .filter(b -> b instanceof PrintedBook)
                .mapToInt(b -> ((PrintedBook) b).getPages())
                .sum();
    }
}
