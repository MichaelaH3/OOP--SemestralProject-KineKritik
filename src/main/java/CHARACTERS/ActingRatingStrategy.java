package CHARACTERS;

import CATEGORY.Film;

public class ActingRatingStrategy implements FilmRatingStrategy{
    @Override
    public void rate_film(Film film, FilmCritic critic) {
        film.update_acting_rating((film.get_acting_quality() + critic.get_credibility()) / 2 + critic.get_individual_rate());
        film.setRated(true);
    }
}
