import api.Admin;
import api.Content;
import api.Episode;
import api.Favorite;
import api.Login;
import api.Movie;
import api.Register;
import api.Review;
import api.ReviewStatistics;
import api.Search;
import api.Season;
import api.Series;
import api.Subscriber;
import api.User;
import gui.LoginGUI;


import javax.swing.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;


public class Main {
    private static final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {
        Register register = new Register();

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new LoginGUI();
            }
        });

       register.registerUser("admin1","admin1","password1","admin");
       register.registerUser("admin2","admin2","password2","admin");

        ArrayList<Search> mediaList = new ArrayList<>();
        mediaList.add(new Search("Inception", "ταινία", "Leonardo DiCaprio", false, "δράση", 4.5));
        mediaList.add(new Search("Friends", "σειρά", "Jennifer Aniston", true, "κωμωδία", 4.8));

        Search searchQuery = new Search("", "", "Leonardo DiCaprio", false, "", 4.0);
        ArrayList<String> results = searchQuery.makeSearch(mediaList);

        if (results.isEmpty()) {
            System.out.println("Δεν βρέθηκαν αποτελέσματα.");
        } else {
            System.out.println("Αποτελέσματα αναζήτησης:");
            for (String title : results) {
                System.out.println("- " + title);
            }
        }
    }
}
