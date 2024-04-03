package CHARACTERS;

import CATEGORY.Film;

public class GraphicsCritic extends FilmCritic{
    public GraphicsCritic(){
        this.type = "Graphics";
        setRatingStrategy(new GraphicsRatingStrategy());
    }

    public GraphicsCritic(SpecialVote specialVote) {
        super("Graphics");
        this.special_vote = specialVote;
        setRatingStrategy(new GraphicsRatingStrategy());
    }

    public void vote_with_tickets(Film films){
        special_vote.vote_specially(films,this);}



}
