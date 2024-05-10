package OTHER;

import CATEGORY.Film;

import java.util.HashMap;
import java.util.Map;

/**
 * Trieda Voting_Results_Observer implementuje rozhranie Voting_Observer a sleduje výsledky hlasovania
 * Táto trieda uchováva víťazné filmy podľa ich kategórií a poskytuje metódy na aktualizáciu a zobrazenie výsledkov hlasovania
 * Trieda je generická a pracuje so špecifickým typom filmu T, ktorý musí byť podtypom triedy Film a implementovať rozhranie Votes
 * @param <T> - typ filmu
 */
public class Voting_Results_Observer <T extends Film> implements Voting_Observer<T> {
    private Map<Class<? extends T>, T> winningFilms = new HashMap<>();


    /**
     * metóda aktualizuje priebeh hlasovania pre zadaný film
     * ak film ešte nie je v zozname víťazov alebo má viac hlasov ako existujúci víťaz, aktualizuje zoznam víťazov
     * @param film - film s ktorým pracuje
     */
    public void update_Votes(T film) {
        Class<? extends T> category = (Class<? extends T>) film.getClass();
        if (!winningFilms.containsKey(category) || film.get_number_of_votes() > winningFilms.get(category).get_number_of_votes()) {
            winningFilms.put(category, film);
        }
    }

    /**
     * metóda zobrazuje víťaza hlasovania
     * @return reťazec s informáciou o víťazovi v každej kategórii alebo o absencii víťaza
     */
    @Override
    public String display_Winner() {

        T winner = null;
        int maxVotes = 0;

        for (T film : winningFilms.values()) {
            if (film.get_number_of_votes() > maxVotes) {
                maxVotes = film.get_number_of_votes();
                winner = film;
            }
        }

        if (winner != null) {
            return "Winner is: " + winner.get_title() + " with " + winner.get_number_of_votes() + " votes!";
        }
        else
            return "There is no winner";
    }
}
