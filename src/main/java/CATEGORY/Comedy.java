package CATEGORY;

import java.util.List;
import java.util.ArrayList;

public class Comedy extends Film implements Votes {

    /*private List<Film> movies;

    public Comedy() {
        movies = new ArrayList<>();
        initializeMovies();
    }

    private void initializeMovies() {
        movies.add(new Film("The Hangover", "Comedy"));
        movies.add(new Film("Superbad", "Comedy"));
        movies.add(new Film("Dumb and Dumber", "Comedy"));
        movies.add(new Film("Anchorman", "Comedy"));
        movies.add(new Film("Bridesmaids", "Comedy"));
    }

    public List<Film> getMovies() {
        return movies;
    }*/

    public void add_title(String title) {
        super.add_title(title + " (Comedy)");
    }
    public void add_Star(Star star) {
        super.add_Star(star);
    }
    @Override
    public boolean has_Star() {
        return super.has_Star();
    }

}
