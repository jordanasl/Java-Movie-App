package api;

import api.Series;
import api.Movie;

import java.util.ArrayList;
import java.util.List;

public class Favorite {
    private ArrayList<String> favoriteList; // Λίστα με τα αγαπημένα στοιχεία

    /**
     * Constructor που αρχικοποιεί τη λίστα των αγαπημένων.
     * @param favoriteList Η λίστα με τα αγαπημένα στοιχεία.
     */
    public Favorite(ArrayList<String> favoriteList) {
        this.favoriteList = favoriteList;
    }

    /**
     * Προσθέτει ένα στοιχείο στη λίστα των αγαπημένων.
     * @param title Το στοιχείο που πρόκειται να προστεθεί στα αγαπημένα.
     */
    public void addFavorite(String title) {
        favoriteList.add(title);
    }

    /**
     * Αφαιρεί ένα στοιχείο από τη λίστα των αγαπημένων.
     * @param title Το στοιχείο που πρόκειται να αφαιρεθεί από τα αγαπημένα.
     */
    public void removeFavorite(String title) {
        favoriteList.remove(title);
    }

    /**
     * Επιστρέφει τη λίστα των αγαπημένων στοιχείων.
     * @return Η λίστα των αγαπημένων στοιχείων σε μορφή List<String>.
     */
    public List<String> getFavorites() {
        return favoriteList;
    }

    /**
     * Ορίζει τη λίστα των αγαπημένων στοιχείων.
     * @param favoriteList Η λίστα των αγαπημένων στοιχείων.
     */
    public void setFavoriteList(ArrayList<String> favoriteList) {
        this.favoriteList = favoriteList;
    }
}
