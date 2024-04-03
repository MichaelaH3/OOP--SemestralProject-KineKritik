package CHARACTERS;

import CATEGORY.Film;
import com.example.kinekritik.Graphics;

public class GoldenSpecialVote extends SpecialVote{
    protected String type = "GOLDEN VOTE";
    public void vote_specially(Film film, AverageUser average_user){
        film.increment_votes(average_user.get_strength_of_vote()*5);
    }

    public void vote_specially(Film film, FilmLover film_lover){
        film.increment_votes(film_lover.get_strength_of_vote()*5);
    }
    public void vote_specially(Film film, GraphicsCritic graphics_critic){
        film.increment_votes(graphics_critic.get_strength_of_vote()*5);
    }
    public void vote_specially(Film film, SoundCritic sound_critic){
        film.increment_votes(sound_critic.get_strength_of_vote()*5);
    }
    public void vote_specially(Film film, ActingCritic acting_critic){
        film.increment_votes(acting_critic.get_strength_of_vote()*5);
    }

    /*public void vote_specially(Film film, FilmLover film_lover){

    }
    public void vote_specially(Film film, FilmCritic film_critic){

    }*/

    public String get_type(){return type;}
}
