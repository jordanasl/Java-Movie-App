package api;

import java.io.*;

public class Register {

    private static final String CREDENTIALS_FILE_PATH = "user_credentials.txt"; // Η διαδρομή του αρχείου χρηστών

    /**
     * Καταχωρεί ένα νέο χρήστη.
     * @param fullName Το ονοματεπώνυμο του νέου χρήστη.
     * @param username Το όνομα χρήστη που επιλέγει ο νέος χρήστης.
     * @param password Ο κωδικός πρόσβασης του νέου χρήστη.
     * @param type Ο τύπος του νέου χρήστη (π.χ. διαχειριστής, συνδρομητής κλπ).
     */
    public void registerUser(String fullName, String username, String password, String type) {
        if (checkUsernameExists(username)) {
            System.out.println("Error: Username already exists. Choose a different one.");
        } else {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(CREDENTIALS_FILE_PATH, true))) {
                // Append user credentials to the file
                writer.write("Username");
                writer.newLine();
                writer.write(fullName);
                writer.newLine();
                writer.write(username);
                writer.newLine();
                writer.write(password);
                writer.newLine();
                writer.write(type);
                writer.newLine();
                writer.newLine(); // Blank line to separate entries

                System.out.println("Registration successful!");
            } catch (IOException e) {
                e.printStackTrace();
                System.out.println("Error: Unable to register user.");
            }
        }
    }

    /**
     * Ελέγχει αν το συγκεκριμένο όνομα χρήστη υπάρχει ήδη.
     * @param username Το όνομα χρήστη προς έλεγχο.
     * @return Επιστρέφει true αν το όνομα χρήστη υπάρχει, αλλιώς false.
     */
    public boolean checkUsernameExists(String username) {
        try (BufferedReader reader = new BufferedReader(new FileReader(CREDENTIALS_FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String existingUsername = line.trim();
                if (existingUsername.equals(username)) {
                    return true; // Username already exists
                }
            }
        } catch (IOException e) {
            // File not found, which is fine for registration
        }
        return false; // Username doesn't exist
    }
}
