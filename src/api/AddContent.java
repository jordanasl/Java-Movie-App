package api;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class AddContent {
    /**
     * Μέθοδος που παίρνει όλες τις παρακάτω παραμέτρους τις βάζει σε μία λίστα και στην συνέχεια τις περνάει σε ένα αρχείο με την μορφή String
     * @param title
     * @param description
     * @param appropriateness
     * @param year
     * @param duration
     * @param category
     * @param actors
     */
    public void addMovie(String title,String description,String appropriateness,String year,String duration,String category,String actors ) {
        ArrayList<String> content = new ArrayList<>();
        content.add("Ταινια,"+title);
        content.add(description);
        content.add(appropriateness);
        content.add(year);
        content.add(duration);
        content.add(category);
        content.add(actors);


        // Specify the file name
        String fileName = "movies_series.txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            // Concatenate elements with commas and write to the file
            String line = String.join(",", content);
            writer.write(line);
            writer.newLine();  // Add a newline character to separate entries

            System.out.println("Data written to " + fileName);
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }
    public void addSeries(String title, String description, String appropriateness, String category, String actors, String number, String year, String episode, String duration) {
        ArrayList<String> content = new ArrayList<>();
        content.add("Σειρά," + title);
        content.add(description);
        content.add(appropriateness);
        content.add(category);
        content.add(actors);
        content.add(number);
        content.add(year);
        content.add(episode);
        content.add(duration);


        String fileName = "movies_series.txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            // Concatenate elements with commas and write to the file
            for (String element : content) {
                writer.write(element);
                writer.newLine();  // Add a newline character to separate entries
            }

            System.out.println("Data written to " + fileName);
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }


}
