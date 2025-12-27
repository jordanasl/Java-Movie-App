package api;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Login {

    private static final String CREDENTIALS_FILE_PATH = "user_credentials.txt";
    private static final String USERNAME_KEYWORD = "Username";

    /**
     * Μέθοδος μέσω της οποίας δίνοντας ένα username και password ανοίγει το αρχέιο "user_credentials.txt" και παίρνει τα αντοίστοιχα username και
     * password μέχρι να βρεί τα matching με αυτά που δόθηκαν ως είσοδος η να μην τα βρει και εν τέλει να μην κάνει authεnticate
     * @param username
     * @param password
     * @return true/false
     */
    public boolean authenticateUser(String username, String password) {
        try (BufferedReader reader = new BufferedReader(new FileReader(CREDENTIALS_FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().equals(USERNAME_KEYWORD)) {
                    reader.readLine(); //Αγνωώ το  ονοματεπώνυμο
                    String existingUsername = reader.readLine(); // κρατάω username
                    String existingPassword = reader.readLine(); // κραταω password



                    if (existingUsername != null && existingPassword != null &&
                            existingUsername.trim().equals(username) && existingPassword.trim().equals(password)) {

                        return true;
                    }
                }
            }

        } catch (IOException e) {
            // File not found or other IO issues
            e.printStackTrace();
            System.out.println("Error during login.");
        }
        return false;
    }

    /**
     * Μέθοδος μέσω της οποίας δίνοντας ένα username ψάχνουμε μέσα στο αρχείο "user_credentials_txt" και εφόσον βρούμε το αντοίστιχο username στο αρχείο
     * εξετάζουμε τον ρόλο του Διαχειριστή εφόσον η λέξη στο αρχείο μας είναι Διαχειρηστής επιστρέφει true αλλιώς false άρα ξέρουμε οτι είναι συνδρομητής
     * @param usernameToCheck
     * @return true/false
     */
    public boolean isAdmin(String usernameToCheck) {


        try (BufferedReader reader = new BufferedReader(new FileReader(CREDENTIALS_FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().equals(USERNAME_KEYWORD)) { // βρίσκω το keyword username έτσι ώστε να αναγνωρίζει τα πακέτα
                    reader.readLine(); // αγνωώ ονοματεπώνυμο
                    String currentUsername = reader.readLine().trim(); // κρατάω username
                    reader.readLine(); // αγνωώ κωδικό
                    String role = reader.readLine().trim(); // κρατάω ρόλο

                    if (currentUsername.equals(usernameToCheck) && role.equals("Διαχειριστής")) {
                        return true;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return false; // Δεν είναι διαχειριστής
    }
}
