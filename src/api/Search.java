package api;

import java.util.ArrayList;

public class Search {
    private String title; // Τίτλος του αντικειμένου που αναζητείται
    private String type; // Τύπος του αντικειμένου (π.χ. ταινία, σειρά κλπ)
    private String mainActor; // Κύριος ηθοποιός του αντικειμένου
    private boolean appropriateness; // Κατάλληλοτητα του αντικειμένου
    private String category; // Κατηγορία του αντικειμένου
    private double minRating; // Ελάχιστη βαθμολογία

    /**
     * Constructor που αρχικοποιεί τα κριτήρια αναζήτησης.
     * @param title Ο τίτλος του αντικειμένου.
     * @param type Ο τύπος του αντικειμένου.
     * @param mainActor Ο κύριος ηθοποιός του αντικειμένου.
     * @param appropriateness Η κατάλληλοτητα του αντικειμένου.
     * @param category Η κατηγορία του αντικειμένου.
     * @param minRating Η ελάχιστη βαθμολογία.
     */
    public Search(String title, String type, String mainActor, boolean appropriateness, String category, double minRating) {
        this.title = title.toLowerCase();
        this.type = type.toLowerCase();
        this.mainActor = mainActor.toLowerCase();
        this.appropriateness = appropriateness;
        this.category = category.toLowerCase();
        this.minRating = minRating;
    }

    /**
     * Κάνει αναζήτηση στη λίστα ανάλογα με τα κριτήρια και επιστρέφει τα αποτελέσματα.
     * @param mediaList Η λίστα αντικειμένων προς αναζήτηση.
     * @return Λίστα με τους τίτλους των αντικειμένων που πληρούν τα κριτήρια αναζήτησης.
     */
    public ArrayList<String> makeSearch(ArrayList<Search> mediaList) {
        ArrayList<String> results = new ArrayList<>();
        for (Search media : mediaList) {
            if (media.title.toLowerCase().equals(this.title) ||
                    media.type.toLowerCase().equals(this.type) ||
                    media.mainActor.toLowerCase().equals(this.mainActor) ||
                    media.appropriateness == this.appropriateness ||
                    media.category.toLowerCase().equals(this.category) ||
                    media.minRating >= this.minRating) {
                results.add(media.title);
            }
        }
        return results;
    }
}
