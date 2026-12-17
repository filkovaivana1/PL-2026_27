package bookreview;

import java.util.ArrayList;
import java.util.List;

// Week 13 demo: the platform so far. At the end, the container creates and wires the service.
public class Main {
    public static void main(String[] args) throws InvalidRatingException, InterruptedException {
        BookRepository repository = new InMemoryBookRepository();
        Book emma = new PrintedBook("Emma", "Jane Austen", "Classic", 1815, 474);
        Book persuasion = new PrintedBook("Persuasion", "Jane Austen", "Classic", 1817, 249);
        Book dune = new EBook("Dune", "Frank Herbert", "Science fiction", 1965, 1.4);
        Book neuromancer = new AudioBook("Neuromancer", "William Gibson", "Science fiction", 1984, 650);
        for (Book b : List.of(emma, persuasion, dune, neuromancer)) {
            repository.add(b);
        }

        List<Book> all = repository.findAll();
        System.out.println("By Jane Austen: " + BookQueries.titlesBy(all, "jane austen"));
        System.out.println("Per genre: " + BookQueries.countByGenre(all));
        System.out.println("Oldest: " + BookQueries.oldest(all).map(Book::getTitle).orElse("none"));
        System.out.println("Printed pages: " + BookQueries.totalPages(all));
        System.out.println("Book 999: " + repository.findOptional(999).map(Book::getTitle).orElse("not found"));

        ReviewService service = new ReviewService(repository);
        User ana = new User("ana", "ana@uacs.edu.mk");
        User marko = new User("marko", "marko@uacs.edu.mk");
        service.addReview(ana, dune.getId(), 5, "A great book, a great world");
        service.addReview(marko, dune.getId(), 4, "Great, but long");
        service.addReview(ana, emma.getId(), 3, "Good dialogue");
        service.addReview(marko, neuromancer.getId(), 5, "The book that named cyberspace");

        System.out.println("Average per title: " + service.averagePerTitle());
        System.out.println("Top 2: " + service.topRated(2).stream().map(Book::getTitle).toList());
        System.out.println("Reviews by ana: " + service.reviewsBy("ana").size());

        // Week 11: badges and the summary of all reviews.
        List<Review> everyReview = new ArrayList<>(service.reviewsBy("ana"));
        everyReview.addAll(service.reviewsBy("marko"));
        System.out.println("Badge of ana: " + ReadingBadge.badgeFor(service.reviewsBy("ana").size()));
        System.out.println("Average of every review: " + ReviewSummary.average(everyReview));
        System.out.println("Median of every review: " + ReviewSummary.median(everyReview));
        System.out.println("Label: " + ReviewSummary.label(ReviewSummary.average(everyReview)));

        // Week 12: five lines imported by a pool of four threads.
        BookRepository shared = new SynchronizedBookRepository(new InMemoryBookRepository());
        List<String> lines = List.of(
                "printed;Emma;Jane Austen;Classic;1815;474",
                "ebook;Dune;Frank Herbert;Science fiction;1965;1.4",
                "audio;Neuromancer;William Gibson;Science fiction;1984;650",
                "printed;Emma;Jane Austen;Classic;1815;474",
                "a line that is not a book");
        ImportResult result = new BookImporter(shared, 4).importAll(lines);
        System.out.println("Import: " + result);
        System.out.println("Books in the shared repository: " + shared.count());

        // Week 13: no new, no manual wiring. The container creates both objects and connects them.
        Container container = new Container();
        container.register(ReviewService.class);
        container.register(InMemoryBookRepository.class);
        ReviewService wired = container.get(ReviewService.class);
        BookRepository wiredBooks = container.get(BookRepository.class);
        Book ulysses = new PrintedBook("Ulysses", "James Joyce", "Classic", 1922, 730);
        wiredBooks.add(ulysses);
        System.out.println("The service finds: " + wired.findBook(ulysses.getId()).getTitle());
        System.out.println("Fields of User: " + Inspector.fieldNames(User.class));
    }
}
