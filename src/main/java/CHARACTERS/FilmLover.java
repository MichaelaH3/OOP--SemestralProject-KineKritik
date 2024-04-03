package CHARACTERS;

import CATEGORY.Film;

public class FilmLover extends AverageUser{
    /*public FilmLover() {
        this.strenght_of_vote = 2;
    }*/
    public FilmLover() {
    }
    public FilmLover(SpecialVote specialVote) {
        super(specialVote);
    }

    public int get_strength_of_vote(){return super.strength_of_vote*2;}


    /*public void vote(Film films){films.increment_votes(super.strength_of_vote * 2);
    }*/

    public void vote_with_tickets(Film films){
        special_vote.vote_specially(films,this);}



}
