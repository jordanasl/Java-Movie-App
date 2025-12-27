package api;


import java.util.ArrayList;
import java.util.List;

public class User {

    private String fullName; // Πλήρες όνομα του χρήστη
    private String username; // Όνομα χρήστη
    private String password; // Κωδικός πρόσβασης
    private String role; // Ρόλος του χρήστη (π.χ. διαχειριστής, συνδρομητής)

    private List<Movie> movies; // Λίστα με τις ταινίες που έχει προσθέσει ο χρήστης
    private List<Series> series; // Λίστα με τις σειρές που έχει προσθέσει ο χρήστης

    // Κενός constructor
    public User() {
    }

    /**
     * Constructor που αρχικοποιεί τα πεδία του χρήστη.
     *
     * @param fullName Το πλήρες όνομα του χρήστη.
     * @param username Το όνομα χρήστη.
     * @param password Ο κωδικός πρόσβασης.
     * @param role     Ο ρόλος του χρήστη.
     */
    public User(String fullName, String username, String password, String role) {
        this.fullName = fullName;
        this.username = username;
        this.password = password;
        this.role = role;
        movies = new ArrayList<>(); // Δημιουργία νέας λίστας ταινιών
        series = new ArrayList<>(); // Δημιουργία νέας λίστας σειρών
    }

    /**
     * Επιστρέφει το πλήρες όνομα του χρήστη.
     *
     * @return Το πλήρες όνομα του χρήστη.
     */
    public String getFullName() {
        return fullName;
    }

    /**
     * Επιστρέφει το όνομα χρήστη.
     *
     * @return Το όνομα χρήστη.
     */
    public String getUsername() {
        return username;
    }

    /**
     * Επιστρέφει τον κωδικό πρόσβασης του χρήστη.
     *
     * @return Ο κωδικός πρόσβασης του χρήστη.
     */
    public String getPassword() {
        return password;
    }

    /**
     * Επιστρέφει το ρόλο του χρήστη.
     *
     * @return Ο ρόλος του χρήστη.
     */
    public String getRole() {
        return role;
    }

    /**
     * Επιστρέφει τη λίστα με τις ταινίες που έχει προσθέσει ο χρήστης.
     *
     * @return Η λίστα με τις ταινίες του χρήστη.
     */
    public List<Movie> getMovies() {
        return movies;
    }

    /**
     * Επιστρέφει τη λίστα με τις σειρές που έχει προσθέσει ο χρήστης.
     *
     * @return Η λίστα με τις σειρές του χρήστη.
     */
    public List<Series> getSeries() {
        return series;
    }

    /**
     * Ορίζει το πλήρες όνομα του χρήστη.
     *
     * @param fullName Το νέο πλήρες όνομα του χρήστη.
     */
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    /**
     * Ορίζει το όνομα χρήστη.
     *
     * @param username Το νέο όνομα χρήστη.
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Ορίζει τον κωδικό πρόσβασης του χρήστη.
     *
     * @param password Ο νέος κωδικός πρόσβασης του χρήστη.
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Ορίζει το ρόλο του χρήστη.
     *
     * @param role Ο νέος ρόλος του χρήστη.
     */
    public void setRole(String role) {
        this.role = role;
    }

    /**
     * Ορίζει τη λίστα με τις ταινίες του χρήστη.
     *
     * @param movies Η νέα λίστα με τις ταινίες του χρήστη.
     */
    public void setMovies(List<Movie> movies) {
        this.movies = movies;
    }

    /**
     * Ορίζει τη λίστα με τις σειρές του χρήστη.
     *
     * @param series Η νέα λίστα με τις σειρές του χρήστη.
     */
    public void setSeries(List<Series> series) {
        this.series = series;
    }
}