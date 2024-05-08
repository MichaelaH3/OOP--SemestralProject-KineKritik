package CHARACTERS;

import CATEGORY.Film;

/**
 * Trieda SoundRatingStrategy implementuje rozhranie FilmRatingStrategy a poskytuje stratégiu hodnotenia filmov z hľadiska kvality zvuku
 */
public class SoundRatingStrategy implements FilmRatingStrategy{

    /**
     * metóda umožňuje hodnotiť zadaný film kritikom z hľadiska zvuku
     * hodnotenie filmu je aktualizované na základe kvality zvuku, dôveryhodnosti kritika a jeho individuálnej hodnoty hodnotenia
     * metóda tiež nastaví príznak, že film už bol ohodnotený
     * @param film - hodnotený film
     * @param critic - kritik, ktorý hodnotí
     */
    public void rate_film(Film film, FilmCritic critic){
        film.update_sound_rating((film.get_sound_quality() + critic.get_credibility())/2 + critic.get_individual_rate());
        film.setRated(true);
    }
}
