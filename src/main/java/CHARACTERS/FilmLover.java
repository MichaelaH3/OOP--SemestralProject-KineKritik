package CHARACTERS;

import CATEGORY.Film;

/**
 * Trieda FilmLover predstavuje filmového nadšenca a je odvodená od triedy AverageUser
 */
public class FilmLover extends AverageUser{

    /**
     * bezparametrický konštruktor pre vytvorenie objektu FilmLover
     */
    public FilmLover() {
    }

    /**
     * konštruktor pre vytvorenie objektu FilmLover s určeným špeciálnym hlasom
     * @param specialVote Špeciálny hlas používateľa
     */
    public FilmLover(SpecialVote specialVote) {
        super(specialVote);
    }

    /**
     * metóda (getter) vráti silu hlasu používateľa
     * @return sila hlasu
     */
    public int get_strength_of_vote(){return super.strength_of_vote*2;}


    /*public void vote(Film films){films.increment_votes(super.strength_of_vote * 2);
    }*/

    /**
     * hlasuje za zadaný film s použitím špeciálneho hlasu
     * @param films -film
     */
    public void vote_with_tickets(Film films){
        special_vote.vote_specially(films,this);}



}
