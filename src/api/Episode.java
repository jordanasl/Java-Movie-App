package api;

public class Episode {
    private int duration; // Διάρκεια του επεισοδίου σε λεπτά

    private int episodeNumber; // Αριθμός του επεισοδίου

    /**
     * Constructor που αρχικοποιεί τη διάρκεια και τον αριθμό του επεισοδίου.
     * @param duration Η διάρκεια του επεισοδίου σε λεπτά.
     * @param episodeNumber Ο αριθμός του επεισοδίου.
     */
    public Episode(int duration, int episodeNumber) {
        this.duration = duration;
        this.episodeNumber = episodeNumber;
    }

    /**
     * Επιστρέφει τη διάρκεια του επεισοδίου.
     * @return Η διάρκεια του επεισοδίου σε λεπτά.
     */
    public int getDuration() {
        return duration;
    }

    /**
     * Επιστρέφει τον αριθμό του επεισοδίου.
     * @return Ο αριθμός του επεισοδίου.
     */
    public int getEpisodeNumber() {
        return episodeNumber;
    }

    /**
     * Ορίζει τη διάρκεια του επεισοδίου.
     * @param duration Η διάρκεια του επεισοδίου σε λεπτά.
     */
    public void setDuration(int duration) {
        this.duration = duration;
    }

    /**
     * Ορίζει τον αριθμό του επεισοδίου.
     * @param episodeNumber Ο αριθμός του επεισοδίου.
     */
    public void setEpisodeNumber(int episodeNumber) {
        this.episodeNumber = episodeNumber;
    }
}
