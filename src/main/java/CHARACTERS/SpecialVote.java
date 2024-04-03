package CHARACTERS;

import CATEGORY.*;

public abstract class SpecialVote {
   protected String type;


    public abstract void vote_specially(Film film, AverageUser average_user);
        /*int voteStrength = user.get_strength_of_vote() * 10;

        film.increment_votes(voteStrength);*/

    public abstract void vote_specially(Film film, FilmLover film_lover);
    public abstract void vote_specially(Film film, GraphicsCritic graphics_critic);
    public abstract void vote_specially(Film film, SoundCritic sound_critic);
    public abstract void vote_specially(Film film, ActingCritic acting_critic);




    public String get_type(){return type;}

}
