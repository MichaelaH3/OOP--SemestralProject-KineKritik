package CHARACTERS;

import CATEGORY.Film;
/**
 * Trieda SoundCritic predstavuje kritika zvukovej stránky filmu a je odvodená od triedy FilmCritic
 */
public class SoundCritic extends FilmCritic{


    /**
     * bezparametrický konštruktor pre vytvorenie objektu SoundCritic
     * nastavuje typ kritika na "Sound" a stratégiu hodnotenia na SoundRatingStrategy
     */
    public SoundCritic(){
        super("Sound");
        setRatingStrategy(new SoundRatingStrategy());
    }


    /**
     * konštruktor pre vytvorenie objektu SoundCritic s určeným špeciálnym hlasom
     * nastavuje typ kritika na "Sound", stratégiu hodnotenia na SoundRatingStrategy a tiež špeciálny hlas podľa parametra
     * @param specialVote - špeciálny hlas
     */
    public SoundCritic(SpecialVote specialVote) {
        super("Sound");
        this.special_vote = specialVote;
        setRatingStrategy(new SoundRatingStrategy());
    }


    /**
     * metóda, ktorá umožňuje zvukovému kritikovi hlasovať za zadaný film, a zároveň prekonáva metódu v nadradenej triede
     * @param films -film za ktorý hlasuje
     */
    public void vote_with_tickets(Film films){
        special_vote.vote_specially(films,this);}
}

