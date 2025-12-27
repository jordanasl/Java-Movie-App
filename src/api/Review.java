package api;

import java.util.ArrayList;
import java.util.List;

public class Review {
    private String reviewText; // Κείμενο αξιολόγησης
    private int rating; // Βαθμολογία

    /**
     * Constructor που αρχικοποιεί το κείμενο αξιολόγησης και τη βαθμολογία.
     * @param reviewText Το κείμενο αξιολόγησης.
     * @param rating Η βαθμολογία.
     */
    public Review(String reviewText, int rating) {
        this.reviewText = reviewText;
        this.rating = rating;
    }

    /**
     * Επιστρέφει το κείμενο αξιολόγησης.
     * @return Το κείμενο αξιολόγησης σε μορφή String.
     */
    public String getReviewText() {
        return reviewText;
    }

    /**
     * Επιστρέφει τη βαθμολογία.
     * @return Η βαθμολογία ως ακέραιος αριθμός.
     */
    public int getRating() {
        return rating;
    }

    /**
     * Ορίζει το κείμενο αξιολόγησης.
     * @param reviewText Το κείμενο αξιολόγησης σε μορφή String.
     */
    public void setReviewText(String reviewText) {
        this.reviewText = reviewText;
    }

    /**
     * Ορίζει τη βαθμολογία.
     * @param rating Η βαθμολογία ως ακέραιος αριθμός.
     */
    public void setRating(int rating) {
        this.rating = rating;
    }

}
