package CHARACTERS;

import CATEGORY.Film;

public class GraphicsRatingStrategy implements FilmRatingStrategy {
    public void rate_film(Film film, FilmCritic critic) {
        film.update_graphics_rating((film.get_graphics_quality() + critic.get_credibility())/2 + critic.get_individual_rate());
        film.setRated(true);
    }
}