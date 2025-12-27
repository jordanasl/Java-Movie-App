package api;

import api.Review;
import java.util.ArrayList;

public class ReviewStatistics {

    private ArrayList<Review> reviews; // Λίστα αξιολογήσεων

    /**
     * Υπολογίζει τον μέσο όρο των βαθμολογιών από μια λίστα αξιολογήσεων.
     * @param reviews Η λίστα αξιολογήσεων προς υπολογισμό του μέσου όρου.
     * @return Ο μέσος όρος των βαθμολογιών ως διπλός αριθμός.
     */
    public static double calculateAverageRating(ArrayList<Review> reviews) {
        if (reviews == null || reviews.isEmpty()) {
            return 0.0; // Επιστρέφει 0 αν η λίστα είναι κενή ή null
        }

        int totalRatings = 0;
        for (Review review : reviews) {
            totalRatings += review.getRating(); // Προσθήκη των βαθμολογιών
        }

        return (double) totalRatings / reviews.size(); // Υπολογισμός μέσου όρου
    }
}
