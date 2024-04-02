package CHARACTERS;

import CATEGORY.Film;

public class SoundRatingStrategy implements FilmRatingStrategy{
    public void rate_film(Film film, FilmCritic critic){
        film.update_sound_rating((film.get_sound_quality() + critic.get_credibility())/2 + critic.get_individual_rate());
        film.setRated(true);
    }
}
