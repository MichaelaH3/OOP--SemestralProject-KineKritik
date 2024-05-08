package CHARACTERS;

import CATEGORY.Film;

/**
 * Trieda GraphicsRatingStrategy implementuje rozhranie FilmRatingStrategy a poskytuje stratégiu hodnotenia filmov z hľadiska grafiky
 */
public class GraphicsRatingStrategy implements FilmRatingStrategy {

    /**
     * metóda umožňuje hodnotiť zadaný film kritikom z hľadiska grafiky
     * hodnotenie filmu je aktualizované na základe kvality grafiky, dôveryhodnosti kritika a jeho individuálnej hodnoty hodnotenia
     * metóda tiež nastaví príznak, že film už bol ohodnotený
     * @param film - hodnotený film
     * @param critic - kritik, ktorý hodnotí daný film
     */
    public void rate_film(Film film, FilmCritic critic) {
        film.update_graphics_rating((film.get_graphics_quality() + critic.get_credibility())/2 + critic.get_individual_rate());
        film.setRated(true);
    }
}