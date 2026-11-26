package bookreview;

import java.util.List;

// Week 10 demo: questions about the platform, answered with streams.
public class Main {
    public static void main(String[] args) throws InvalidRatingException {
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
    }
}
