package api;

import api.Episode;
import java.util.ArrayList;

public class Season {
    private int seasonNumber; // Αριθμός εποχής
    private int year; // Έτος προβολής
    private ArrayList<Episode> episodes; // Λίστα με τα επεισόδια της εποχής

    /**
     * Constructor που αρχικοποιεί τον αριθμό εποχής, το έτος και τα επεισόδια.
     * @param seasonNumber Ο αριθμός της εποχής.
     * @param year Το έτος προβολής.
     * @param episodes Η λίστα με τα επεισόδια της εποχής.
     */
    public Season(int seasonNumber, int year, ArrayList<Episode> episodes) {
        this.seasonNumber = seasonNumber;
        this.year = year;
        this.episodes = episodes;
    }

    /**
     * Επιστρέφει τον αριθμό της εποχής.
     * @return Ο αριθμός της εποχής.
     */
    public int getSeasonNumber() {
        return seasonNumber;
    }

    /**
     * Επιστρέφει το έτος προβολής.
     * @return Το έτος προβολής.
     */
    public int getYear() {
        return year;
    }

    /**
     * Επιστρέφει τη λίστα με τα επεισόδια της εποχής.
     * @return Η λίστα με τα επεισόδια της εποχής.
     */
    public ArrayList<Episode> getEpisodes() {
        return episodes;
    }

    /**
     * Ορίζει τον αριθμό της εποχής.
     * @param seasonNumber Ο αριθμός της εποχής.
     */
    public void setSeasonNumber(int seasonNumber) {
        this.seasonNumber = seasonNumber;
    }

    /**
     * Ορίζει το έτος προβολής.
     * @param year Το έτος προβολής.
     */
    public void setYear(int year) {
        this.year = year;
    }

    /**
     * Ορίζει τη λίστα με τα επεισόδια της εποχής.
     * @param episodes Η λίστα με τα επεισόδια της εποχής.
     */
    public void setEpisodes(ArrayList<Episode> episodes) {
        this.episodes = episodes;
    }
}
