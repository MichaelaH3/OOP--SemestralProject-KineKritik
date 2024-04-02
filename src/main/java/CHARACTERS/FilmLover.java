package CHARACTERS;

import CATEGORY.Film;

public class FilmLover extends AverageUser{
    /*public FilmLover() {
        this.strenght_of_vote = 2;
    }*/
    @Override
    public void vote(Film films){films.increment_votes(super.strength_of_vote * 2);
    }

}
