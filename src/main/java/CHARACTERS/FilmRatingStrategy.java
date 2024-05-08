package CHARACTERS;

import CATEGORY.Film;

/**
 * Rozhranie FilmRatingStrategy definuje metódu na hodnotenie filmu kritikom
 */
public interface FilmRatingStrategy {

    /**
     * metóda hodnotenia filmu kritikom
     * @param film - hodnotený film
     * @param critic - kritik, ktorý hodnotí
     */
    void rate_film(Film film, FilmCritic critic);
}
