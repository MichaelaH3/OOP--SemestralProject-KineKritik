package CHARACTERS;

import CATEGORY.Film;

/**
 * Trieda ActingRatingStrategy implementuje rozhranie FilmRatingStrateg a poskytuje stratégiu hodnotenia filmov z hľadiska hereckého výkonu
 */
public class ActingRatingStrategy implements FilmRatingStrategy{

    /**
     * metóda umožňuje hodnotiť zadaný film kritikom z hľadiska hereckého výkonu
     * hodnotenie filmu je aktualizované na základe kvality hereckého výkonu, dôveryhodnosti kritika a jeho individuálnej hodnoty hodnotenia
     * metóda tiež nastaví príznak, že film už bol ohodnotený
     * @param film - hodnotený film
     * @param critic - kritik, ktorý hodnotí
     */
    public void rate_film(Film film, FilmCritic critic) {
        film.update_acting_rating((film.get_acting_quality() + critic.get_credibility()) / 2 + critic.get_individual_rate());
        film.setRated(true);
    }
}
