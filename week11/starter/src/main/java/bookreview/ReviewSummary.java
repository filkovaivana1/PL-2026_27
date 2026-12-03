package bookreview;

import java.util.Comparator;
import java.util.List;

// Week 11, task 2: an AI assistant wrote this class. It compiles, it looks clean, and it has bugs.
//
// The task that was given to the AI assistant (this is the specification):
// 1. average: the mean rating of the reviews, for example 4.5. An empty list gives 0.0.
// 2. median: the middle rating. For an even count, the mean of the two middle ratings.
//    An empty list gives 0.0. The list of the caller must not change.
// 3. label: "excellent" from 4.5 up, "good" from 3.0 up, "weak" below 3.0.
// 4. countBy: how many of the reviews were written by the user with this username.
//
// Write a test for every sentence of the specification. A red test is a bug you found.
// Then fix the class, one bug at a time, until every test is green.
public class ReviewSummary {

    public static double average(List<Review> reviews) {
        int sum = 0;
        for (Review r : reviews) {
            sum += r.rating();
        }
        return sum / reviews.size();
    }

    public static double median(List<Review> reviews) {
        if (reviews.isEmpty()) {
            return 0.0;
        }
        reviews.sort(Comparator.comparingInt(Review::rating));
        int mid = reviews.size() / 2;
        if (reviews.size() % 2 == 0) {
            return (reviews.get(mid - 1).rating() + reviews.get(mid).rating()) / 2.0;
        }
        return reviews.get(mid).rating();
    }

    public static String label(double average) {
        if (average > 4.5) {
            return "excellent";
        }
        if (average >= 3.0) {
            return "good";
        }
        return "weak";
    }

    public static int countBy(List<Review> reviews, String username) {
        int count = 0;
        for (Review r : reviews) {
            if (r.user().getUsername() == username) {
                count++;
            }
        }
        return count;
    }
}
