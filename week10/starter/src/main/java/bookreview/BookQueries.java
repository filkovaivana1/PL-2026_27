package bookreview;

import java.util.*;
import java.util.stream.Collectors;

// Task 2: questions about a list of books. Answer each one with ONE stream pipeline, no for loop.
public final class BookQueries {

    private BookQueries() {
    }

    // The titles of the books by this author (any case), sorted alphabetically.
    public static List<String> titlesBy(List<Book> books, String author) {

        return books.stream().filter(b -> b.getAuthor().equals(author))
                .map(Book::getTitle)
                .sorted()
                .toList();
    }

    // How many books per genre, sorted by genre. Hint: groupingBy with TreeMap::new and counting().
    public static Map<String, Long> countByGenre(List<Book> books) {
        return books.stream()
                .collect(Collectors.groupingBy(Book::getGenre, TreeMap::new, Collectors.counting()));

    }

    // The oldest book, or an empty Optional for an empty list. Hint: min with a Comparator.
    public static Optional<Book> oldest(List<Book> books) {
        return books.stream()
                .min(Comparator.comparingInt(Book::getYear));

    }

    // The sum of the pages of all printed books. Other kinds are ignored. Hint: mapToInt and sum.
    public static int totalPages(List<Book> books) {
        return books.stream()
                .filter(book -> book instanceof PrintedBook)
                .mapToInt(b -> ((PrintedBook) b).getPages())
                .sum();
    }
}
