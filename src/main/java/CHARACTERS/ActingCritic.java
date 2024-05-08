package CHARACTERS;

import CATEGORY.Film;

/**
 * Trieda ActingCritic predstavuje kritika hereckej stránky filmu a je odvodená od triedy FilmCritic
 */
public class ActingCritic extends FilmCritic{

    /**
     * bezparametrický konštruktor pre vytvorenie objektu ActingCritic
     * nastavuje typ kritika na "Acting" a stratégiu hodnotenia na ActingRatingStrategy
     */
    public ActingCritic(){
        super("Acting");
        setRatingStrategy(new ActingRatingStrategy());
    }

    /**
     * konštruktor pre vytvorenie objektu ActingCritic s určeným špeciálnym hlasom
     * nastavuje typ kritika na "Acting", stratégiu hodnotenia na ActingRatingStrategy a tiež špeciálny hlas podľa parametra
     * @param specialVote - špeciálny hlas
     */
    public ActingCritic(SpecialVote specialVote) {
        super("Acting");
        this.special_vote = specialVote;
        setRatingStrategy(new ActingRatingStrategy());
    }


    /**
     * metóda, ktorá umožňuje hereckému kritikovi hlasovať za zadaný film, a zároveň prekonáva metódu v nadradenej triede
     * @param films -film za ktorý hlasuje
     */
    public void vote_with_tickets(Film films){
        special_vote.vote_specially(films,this);}
}
