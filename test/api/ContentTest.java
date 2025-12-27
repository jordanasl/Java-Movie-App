package api;
import org.junit.*;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import java.util.ArrayList; // Προσθήκη της αναφοράς στο ArrayList
import java.util.Arrays;

public class ContentTest {

    @Test
    public void testGettersAndSetters() {
        // Arrange
        String title = "MovieTitle";
        String description = "MovieDescription";
        boolean appropriateness = true;
        int duration = 120;
        String category = "Action";
        ArrayList<String> mainActors = new ArrayList<>(Arrays.asList("Actor1", "Actor2")); // Αλλαγή του τύπου σε ArrayList

        // Act
        Content content = new Content(title, description, appropriateness, category, mainActors);

        // Assert
        assertEquals(title, content.getTitle());
        assertEquals(description, content.getDescription());
        assertEquals(appropriateness, content.isAppropriateness());
        assertEquals(category, content.getCategory());
        assertEquals(mainActors, content.getMain_actors());

        // Modify and test setters
        String newTitle = "NewMovieTitle";
        String newDescription = "NewMovieDescription";
        boolean newAppropriateness = false;
        int newDuration = 90;
        String newCategory = "Comedy";
        ArrayList<String> newMainActors = new ArrayList<>(Arrays.asList("NewActor1", "NewActor2")); // Αλλαγή του τύπου σε ArrayList

        content.setTitle(newTitle);
        content.setDescription(newDescription);
        content.setAppropriateness(newAppropriateness);
        content.setCategory(newCategory);
        content.setMain_actors(newMainActors);

        assertEquals(newTitle, content.getTitle());
        assertEquals(newDescription, content.getDescription());
        assertEquals(newAppropriateness, content.isAppropriateness());
        assertEquals(newCategory, content.getCategory());
        assertEquals(newMainActors, content.getMain_actors());
    }
}
