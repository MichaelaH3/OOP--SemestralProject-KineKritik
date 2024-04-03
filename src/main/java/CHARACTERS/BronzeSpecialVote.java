package CHARACTERS;

import CATEGORY.Film;

public class BronzeSpecialVote extends SpecialVote{
    protected String type = "BRONZE VOTE";
    public void vote_specially(Film film, AverageUser average_user){
        film.increment_votes(average_user.get_strength_of_vote());
    }
    public void vote_specially(Film film, FilmLover film_lover){
        film.increment_votes(film_lover.get_strength_of_vote());
    }
    public void vote_specially(Film film, GraphicsCritic graphics_critic){
        film.increment_votes(graphics_critic.get_strength_of_vote());
    }
    public void vote_specially(Film film, SoundCritic sound_critic){
        film.increment_votes(sound_critic.get_strength_of_vote());
    }
    public void vote_specially(Film film, ActingCritic acting_critic){
        film.increment_votes(acting_critic.get_strength_of_vote());
    }
    /*public void vote_specially(Film film, FilmLover film_lover){
        film.increment_votes(film_lover.get_strength_of_vote());

    }
    public void vote_specially(Film film, FilmCritic film_critic){
        film.increment_votes(film_critic.get_strength_of_vote());

    }*/
    public String get_type(){return type;}
}
