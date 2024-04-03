package CHARACTERS;

import CATEGORY.Film;

public class SoundCritic extends FilmCritic{
    public SoundCritic(){
        super("Sound");
        setRatingStrategy(new SoundRatingStrategy());
    }

    public SoundCritic(SpecialVote specialVote) {
        super("Sound");
        this.special_vote = specialVote;
        setRatingStrategy(new SoundRatingStrategy());
    }
    public void vote_with_tickets(Film films){
        special_vote.vote_specially(films,this);}
}

