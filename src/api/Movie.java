package api;
import java.util.List;
import java.util.ArrayList;

/**
 * Κλάση Ταινία
 */

public class Movie extends Content{
    int year;


    public Movie(String title, String description, Boolean appropriateness, Integer duration, String category, ArrayList<String> main_actors, int year){
        super(title, description, appropriateness,category, main_actors);
        this.year = year;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }




}
