package CHARACTERS;

import CATEGORY.Film;

public interface FilmRatingStrategy {
    void rate_film(Film film, FilmCritic critic);
}
