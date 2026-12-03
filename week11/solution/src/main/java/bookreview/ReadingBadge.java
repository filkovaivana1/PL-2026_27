package bookreview;

// Week 11, task 1: this class is correct. Your job is to prove it with tests.
public class ReadingBadge {

    // The badge a user earns for the number of books read:
    // 0 gives "none", 1 to 4 give "reader", 5 to 9 give "bookworm", 10 or more give "legend".
    // A negative number is refused with an IllegalArgumentException.
    public static String badgeFor(int booksRead) {
        if (booksRead < 0) {
            throw new IllegalArgumentException(
                    "booksRead cannot be negative: " + booksRead);
        }
        if (booksRead >= 10) {
            return "legend";
        }
        if (booksRead >= 5) {
            return "bookworm";
        }
        if (booksRead >= 1) {
            return "reader";
        }
        return "none";
    }
}
