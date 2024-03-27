package CHARACTERS;

import CATEGORY.*;

public class AverageUser {
    public int ID;
    protected int sila_hlasu = 1;

    public int get_weight(){return sila_hlasu;}
    public int get_ID(){return ID;}

    public void add_ID(int id){
        this.ID = id;
    }

    public void hlasuj(Film films){films.votes += sila_hlasu;
    }
}
