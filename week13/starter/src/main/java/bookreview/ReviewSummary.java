package bookreview;

import java.util.List;

// Week 11, task 2: the class written by an AI assistant, after the tests found its five bugs.
//
// The specification:
// 1. average: the mean rating of the reviews, for example 4.5. An empty list gives 0.0.
// 2. median: the middle rating. For an even count, the mean of the two middle ratings.
//    An empty list gives 0.0. The list of the caller must not change.
// 3. label: "excellent" from 4.5 up, "good" from 3.0 up, "weak" below 3.0.
// 4. countBy: how many of the reviews were written by the user with this username.
public class ReviewSummary {

    // Bug 1 was int division: 9 / 2 gave 4, not 4.5.
    // Bug 2 was the empty list: 0 / 0 with int values throws an ArithmeticException.
    public static double average(List<Review> reviews) {
        if (reviews.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        for (Review r : reviews) {
            sum += r.rating();
        }
        return (double) sum / reviews.size();
    }

    // Bug 3 was sorting the list of the caller. Now we sort a copy of the ratings.
    public static double median(List<Review> reviews) {
        if (reviews.isEmpty()) {
            return 0.0;
        }
        List<Integer> sorted = reviews.stream().map(Review::rating).sorted().toList();
        int mid = sorted.size() / 2;
        if (sorted.size() % 2 == 0) {
            return (sorted.get(mid - 1) + sorted.get(mid)) / 2.0;
        }
        return sorted.get(mid);
    }

    // Bug 4 was > instead of >=: exactly 4.5 was only "good".
    public static String label(double average) {
        if (average >= 4.5) {
            return "excellent";
        }
        if (average >= 3.0) {
            return "good";
        }
        return "weak";
    }

    // Bug 5 was == on two strings: it compares the objects, not the text.
    public static int countBy(List<Review> reviews, String username) {
        int count = 0;
        for (Review r : reviews) {
            if (r.user().getUsername().equals(username)) {
                count++;
            }
        }
        return count;
    }
}
