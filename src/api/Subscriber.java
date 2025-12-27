package api;

import java.io.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

public class Subscriber {
    private ArrayList<String> favorites; // Λίστα με τα αγαπημένα
    private HashMap<String, String> reviews; // Χαρτογραφημένες αξιολογήσεις (τίτλος - κείμενο αξιολόγησης)
    private HashMap<String, Integer> ratings; // Χαρτογραφημένες βαθμολογίες (τίτλος - βαθμολογία)

    public Subscriber(ArrayList<String> favorites, HashMap<String, String> reviews, HashMap<String, Integer> ratings ) {
        this.favorites = favorites;
        this.reviews = reviews;
        this.ratings = ratings;
    }

    public void addReview(String text, int rating) {
        ArrayList<String> reviewContent = new ArrayList<>();
        reviewContent.add("Review: " + text);
        reviewContent.add("Rating: " + rating);

        // Specify the file name
        String fileName = "reviews.txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            // Concatenate elements with line breaks and write to the file
            for (String line : reviewContent) {
                writer.write(line);
                writer.newLine();  // Add a newline character to separate entries
            }

            System.out.println("Review added to " + fileName);
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }

    public void editReview(String textToEdit, String newText, int newRating) {
        try {
            File inputFile = new File("reviews.txt");
            File tempFile = new File("tempReviews.txt");

            BufferedReader reader = new BufferedReader(new FileReader(inputFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));

            String currentLine;

            while ((currentLine = reader.readLine()) != null) {
                if (currentLine.contains(textToEdit)) {
                    writer.write("Review: " + newText);
                    writer.newLine();
                    writer.write("Rating: " + newRating);
                    writer.newLine();
                    System.out.println("Review edited in reviews.txt");
                } else {
                    writer.write(currentLine);
                    writer.newLine();
                }
            }

            writer.close();
            reader.close();

            boolean successful = tempFile.renameTo(inputFile);
            if (!successful) {
                System.out.println("Failed to edit review.");
            }
        } catch (IOException e) {
            System.err.println("Error editing review: " + e.getMessage());
        }
    }

    public void deleteReview(String textToDelete) {
        try {
            File inputFile = new File("reviews.txt");
            File tempFile = new File("tempReviews.txt");

            BufferedReader reader = new BufferedReader(new FileReader(inputFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));

            String currentLine;

            while ((currentLine = reader.readLine()) != null) {
                if (currentLine.contains(textToDelete)) {
                    // Skip this line and the next one (which contains the rating)
                    reader.readLine();
                    continue;
                }
                writer.write(currentLine);
                writer.newLine();
            }

            writer.close();
            reader.close();

            boolean successful = tempFile.renameTo(inputFile);
            if (!successful) {
                System.out.println("Failed to delete review.");
            } else {
                System.out.println("Review deleted from reviews.txt");
            }
        } catch (IOException e) {
            System.err.println("Error deleting review: " + e.getMessage());
        }
    }

    public void addToFavorites(String item) {
        try {
            FileWriter writer = new FileWriter("favorites.txt", true);
            writer.write(item + System.lineSeparator());
            writer.close();
            System.out.println(item + " added to favorites.");
        } catch (IOException e) {
            System.err.println("Error adding to favorites: " + e.getMessage());
        }
    }

    public void viewFavorites() {
        System.out.println("Favorites:");
        for (String favorite : favorites) {
            System.out.println("- " + favorite);
        }
    }
}
