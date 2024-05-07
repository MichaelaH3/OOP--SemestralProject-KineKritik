package VOTING;

import CATEGORY.Film;

import java.util.HashMap;
import java.util.Map;

public class Voting_Results_Observer <T extends Film> implements Voting_Observer<T> {
    private Map<Class<? extends T>, T> winningMovies = new HashMap<>();

    public void updateVotes(T movie) {
        // @SuppressWarnings("unchecked")
        Class<? extends T> category = (Class<? extends T>) movie.getClass();
        if (!winningMovies.containsKey(category) || movie.get_number_of_votes() > winningMovies.get(category).get_number_of_votes()) {
            winningMovies.put(category, movie);
        }
    }


    @Override
    public String displayWinner() {

        T winner = null;
        int maxVotes = 0;

        for (T movie : winningMovies.values()) {
            if (movie.get_number_of_votes() > maxVotes) {
                maxVotes = movie.get_number_of_votes();
                winner = movie;
            }
        }

        if (winner != null) {
            return "Winner is: " + winner.get_title() + " with " + winner.get_number_of_votes() + " votes!";
        }
        else
            return "There is no winner";
    }
}
