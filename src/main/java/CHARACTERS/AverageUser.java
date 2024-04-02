package CHARACTERS;

import CATEGORY.*;

public class AverageUser {
    private int ID;
    protected int strength_of_vote = 1;


    public int get_strength_of_vote(){return strength_of_vote;}
    public int get_ID(){return ID;}

    public void add_ID(int id){
        this.ID = id;
    }

    public void vote(Film films){films.increment_votes(strength_of_vote);
    }
}
