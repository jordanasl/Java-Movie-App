package api;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Admin {
    private Map<String, ArrayList<String>> movies = new HashMap<>();
    private Map<String, Map<String, ArrayList<String>>> series = new HashMap<>();

    public void addMovie(String movieTitle) {
        movies.put(movieTitle, new ArrayList<>());
        System.out.println("Προστέθηκε η ταινία: " + movieTitle);
    }

    public void addSeries(String seriesTitle) {
        series.put(seriesTitle, new HashMap<>());
        System.out.println("Προστέθηκε η σειρά: " + seriesTitle);
    }

    public void addSeason(String seriesTitle, String seasonName) {
        series.get(seriesTitle).put(seasonName, new ArrayList<>());
        System.out.println("Προστέθηκε η σεζόν " + seasonName + " στη σειρά: " + seriesTitle);
    }

    public void addEpisode(String seriesTitle, String seasonName, String episodeTitle) {
        series.get(seriesTitle).get(seasonName).add(episodeTitle);
        System.out.println("Προστέθηκε το επεισόδιο '" + episodeTitle + "' στη σειρά: " + seriesTitle + ", σεζόν " + seasonName);
    }

    public void editMovie(String movieTitle, String newTitle) {
        ArrayList<String> episodes = movies.remove(movieTitle);
        movies.put(newTitle, episodes);
        System.out.println("Επεξεργάστηκε η ταινία: " + movieTitle + " σε: " + newTitle);
    }

    public void editSeries(String seriesTitle, String newTitle) {
        Map<String, ArrayList<String>> seasons = series.remove(seriesTitle);
        series.put(newTitle, seasons);
        System.out.println("Επεξεργάστηκε η σειρά: " + seriesTitle + " σε: " + newTitle);
    }

    public void editSeason(String seriesTitle, String seasonName, String newSeasonName) {
        ArrayList<String> episodes = series.get(seriesTitle).remove(seasonName);
        series.get(seriesTitle).put(newSeasonName, episodes);
        System.out.println("Επεξεργάστηκε η σεζόν " + seasonName + " της σειράς: " + seriesTitle + " σε: " + newSeasonName);
    }

    public void editEpisode(String seriesTitle, String seasonName, String episodeTitle, String newEpisodeTitle) {
        ArrayList<String> episodes = series.get(seriesTitle).get(seasonName);
        int episodeIndex = episodes.indexOf(episodeTitle);
        if (episodeIndex != -1) {
            episodes.set(episodeIndex, newEpisodeTitle);
            System.out.println("Επεξεργάστηκε το επεισόδιο '" + episodeTitle + "' της σειράς: " +
                    seriesTitle + ", σεζόν " + seasonName + " σε: '" + newEpisodeTitle + "'");
        } else {
            System.out.println("Το επεισόδιο '" + episodeTitle + "' δεν βρέθηκε στη σειρά: " +
                    seriesTitle + ", σεζόν " + seasonName);
        }
    }

    public void deleteMovie(String movieTitle) {
        movies.remove(movieTitle);
        System.out.println("Διαγράφηκε η ταινία: " + movieTitle);
    }

    public void deleteSeries(String seriesTitle) {
        series.remove(seriesTitle);
        System.out.println("Διαγράφηκε η σειρά: " + seriesTitle);
    }

    public void deleteSeason(String seriesTitle, String seasonName) {
        series.get(seriesTitle).remove(seasonName);
        System.out.println("Διαγράφηκε η σεζόν " + seasonName + " της σειράς: " + seriesTitle);
    }

    public void deleteEpisode(String seriesTitle, String seasonName, String episodeTitle) {
        series.get(seriesTitle).get(seasonName).remove(episodeTitle);
        System.out.println("Διαγράφηκε το επεισόδιο '" + episodeTitle + "' της σειράς: " + seriesTitle + ", σεζόν " + seasonName);
    }

}
