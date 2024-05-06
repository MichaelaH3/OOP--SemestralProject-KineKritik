package CHARACTERS;

import CATEGORY.*;

public class AverageUser implements User{
    private int ID;
    private String username;
    protected int strength_of_vote = 1;
    protected SpecialVote special_vote;

    public AverageUser() {
    }
    public AverageUser(SpecialVote specialVote) {
        this.special_vote = specialVote;

    }


    public int get_strength_of_vote(){return strength_of_vote;}
    public int get_ID(){return ID;}

    public void add_ID(int id){
        this.ID = id;
    }

    public String get_username(){return username;}
    public void set_username(String username){this.username = username;}

    public String show_special_vote(){
        return special_vote.get_type();
    }

    public void vote(Film films){films.increment_votes(strength_of_vote);
    }

    public void vote_with_tickets(Film films){
        special_vote.vote_specially(films,this);}
}
