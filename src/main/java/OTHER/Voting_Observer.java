package OTHER;

import CATEGORY.Film;
import CATEGORY.Votes;


/**
 * Rozhranie Voting_Observer definuje metódy, ktoré oberver hlasovania musí implementovať
 * Toto rozhranie je generické, pričom typ T musí byť podtypom triedy Film a implementovať rozhranie Votes
 * @param <T> typ filmu
 */
public interface Voting_Observer<T extends Film & Votes> {
    /**
     * metóda aktualizuje priebeh hlasovania pre zadaný film
     * @param film - zadaný film
     */
    void update_Votes(T film);

    /**
     * metóda zobrazuje víťaza hlasovania
     * @return správa o víťazovi
     */
    String display_Winner();
}
