package api;

import java.util.ArrayList;

public class Content {
    private String title; // Τίτλος του περιεχομένου
    private String description; // Περιγραφή του περιεχομένου
    private boolean appropriateness; // Κατάλληλοτητα του περιεχομένου
    private String category; // Κατηγορία του περιεχομένου
    private ArrayList<String> main_actors; // Κύριοι ηθοποιοί του περιεχομένου

    // Κενός constructor
    public Content(){
    }

    /** Constructor που αρχικοποιεί όλα τα πεδία της κλάσης
     * @param title Τίτλος του περιεχομένου
     * @param description Περιγραφή του περιεχομένου
     * @param appropriateness Κατάλληλοτητα του περιεχομένου
     * @param  category Κατηγορία του περιεχομένου
     * @param main_actors Κύριοι ηθοποιοί του περιεχομένου
     */

    public Content(String title, String description, Boolean appropriateness, String category, ArrayList<String> main_actors) {
        this.title = title;
        this.description = description;
        this.appropriateness = appropriateness;
        this.category = category;
        this.main_actors = main_actors;
    }

    /**
     * Επιστρέφει τον τίτλο του περιεχομένου.
     * @return Τον τίτλο του περιεχομένου σε μορφή String.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Επιστρέφει την περιγραφή του περιεχομένου.
     * @return Την περιγραφή του περιεχομένου σε μορφή String.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Επιστρέφει την κατάλληλοτητα του περιεχομένου.
     * @return Την κατάλληλοτητα του περιεχομένου ως boolean.
     */
    public boolean isAppropriateness() {
        return appropriateness;
    }

    /**
     * Επιστρέφει την κατηγορία του περιεχομένου.
     * @return Την κατηγορία του περιεχομένου σε μορφή String.
     */
    public String getCategory(){
        return category;
    }

    /**
     * Επιστρέφει τους κύριους ηθοποιούς του περιεχομένου.
     * @return Τη λίστα των κύριων ηθοποιών σε μορφή ArrayList<String>.
     */
    public ArrayList<String> getMain_actors() {
        return main_actors;
    }

    /**
     * Ορίζει τον τίτλο του περιεχομένου.
     * @param title Ο τίτλος του περιεχομένου σε μορφή String.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Ορίζει την περιγραφή του περιεχομένου.
     * @param description Η περιγραφή του περιεχομένου σε μορφή String.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Ορίζει την κατάλληλοτητα του περιεχομένου.
     * @param appropriateness Η κατάλληλοτητα του περιεχομένου ως boolean.
     */
    public void setAppropriateness(boolean appropriateness) {
        this.appropriateness = appropriateness;
    }

    /**
     * Ορίζει την κατηγορία του περιεχομένου.
     * @param category Η κατηγορία του περιεχομένου σε μορφή String.
     */
    public void setCategory(String category) {
        this.category = category;
    }

    /**
     * Ορίζει τους κύριους ηθοποιούς του περιεχομένου.
     * @param main_actors Η λίστα των κύριων ηθοποιών σε μορφή ArrayList<String>.
     */
    public void setMain_actors(ArrayList<String> main_actors) {
        this.main_actors = main_actors;
    }
}
