package api;

import java.util.ArrayList;

public class Series extends Content {

    private ArrayList<Season> seasons; // Λίστα με τις εποχές της σειράς

    /**
     * Constructor που αρχικοποιεί τα στοιχεία της σειράς και τις εποχές της.
     * @param title Ο τίτλος της σειράς.
     * @param description Η περιγραφή της σειράς.
     * @param appropriateness Η κατάλληλοτητα της σειράς.
     * @param category Η κατηγορία της σειράς.
     * @param main_actors Οι κύριοι ηθοποιοί της σειράς.
     * @param seasons Η λίστα με τις εποχές της σειράς.
     */
    public Series(String title, String description, Boolean appropriateness, String category, ArrayList<String> main_actors, ArrayList<Season> seasons) {
        super(title, description, appropriateness, category, main_actors);
        this.seasons = seasons;
    }

    /**
     * Επιστρέφει τις εποχές της σειράς.
     * @return Η λίστα με τις εποχές της σειράς.
     */
    public ArrayList<Season> getSeasons() {
        return seasons;
    }

    /**
     * Ορίζει τις εποχές της σειράς.
     * @param seasons Η λίστα με τις εποχές της σειράς.
     */
    public void setSeasons(ArrayList<Season> seasons) {
        this.seasons = seasons;
    }
}
