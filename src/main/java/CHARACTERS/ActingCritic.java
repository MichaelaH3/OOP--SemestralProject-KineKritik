package CHARACTERS;

import CATEGORY.Film;

public class ActingCritic extends FilmCritic{
    public ActingCritic(){
        super("Acting");
        setRatingStrategy(new ActingRatingStrategy());
    }

    public ActingCritic(SpecialVote specialVote) {
        super("Acting");
        this.special_vote = specialVote;
        setRatingStrategy(new ActingRatingStrategy());
    }
    public void vote_with_tickets(Film films){
        special_vote.vote_specially(films,this);}
}
