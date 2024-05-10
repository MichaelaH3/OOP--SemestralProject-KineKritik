package CHARACTERS;

import CATEGORY.*;

/**
 * Trieda AverageUser predstavuje priemerného používateľa a implementuje rozhranie User
 */
public class AverageUser implements User{
    /**
     * identifikačné číslo používateľa
     */
    private int ID;
    /**
     * používatlské meno používateľa
     */
    private String username;
    /**
     * sila hlasu používateľa
     */
    protected int strength_of_vote = 1;
    /**
     * špeciálny hlas používateľa
     */
    protected SpecialVote special_vote;

    /**
     * bezparametrický konštruktor pre vytvorenie objektu AverageUser
     */
    public AverageUser() {
    }

    /**
     * konštruktor pre vytvorenie objektu AverageUser s určeným špeciálnym hlasom
     * @param specialVote Špeciálny hlas používateľa
     */
    public AverageUser(SpecialVote specialVote) {
        this.special_vote = specialVote;

    }

    /**
     * metóda (getter) vráti silu hlasu používateľa
     * @return sila hlasu
     */
    public int get_strength_of_vote(){return strength_of_vote;}

    /**
     * metóda (getter) vráti ID používateľa
     * @return ID
     */
    public int get_ID(){return ID;}

    /**
     * metóda (setter) nastaví ID používateľa
     * @param id - id používateľa
     */
    public void add_ID(int id){
        this.ID = id;
    }

    /**
     * metóda (getter) vráti používateľské meno
     * @return username
     */
    public String get_username(){return username;}

    /**
     * metóda (setter) nastaví používateľské meno
     * @param username - používateľské meno
     */
    public void set_username(String username){this.username = username;}

    /**
     * zobrazí typ špeciálneho hlasu používateľa
     * @return typ špeciálneho hlasu
     */
    public String show_special_vote(){
        return special_vote.get_type();
    }

    /**
     * hlasuje za zadaný film
     * @param films - film
     */
    public void vote(Film films){films.increment_votes(strength_of_vote);
    }

    /**
     * hlasuje za zadaný film s použitím špeciálneho hlasu
     * @param films -film
     */
    public void vote_with_tickets(Film films){
        special_vote.vote_specially(films,this);}
}
