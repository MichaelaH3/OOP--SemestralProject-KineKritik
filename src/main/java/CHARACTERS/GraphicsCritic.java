package CHARACTERS;

import CATEGORY.Film;

/**
 * Trieda GraphicsCritic predstavuje kritika grafickej stránky filmu a je odvodená od triedy FilmCritic
 */
public class GraphicsCritic extends FilmCritic{

    /**
     * bezparametrický konštruktor pre vytvorenie objektu GraphicsCritic
     * nastavuje typ kritika na "Graphics" a stratégiu hodnotenia na GraphicsRatingStrategy
     */
    public GraphicsCritic(){
        this.type = "Graphics";
        setRatingStrategy(new GraphicsRatingStrategy());
    }


    /**
     * konštruktor pre vytvorenie objektu GraphicsCritic s určeným špeciálnym hlasom
     * Nastavuje typ kritika na "Graphics", stratégiu hodnotenia na GraphicsRatingStrategy a tiež špeciálny hlas podľa parametra
     * @param specialVote - špeciálny hlas
     */
    public GraphicsCritic(SpecialVote specialVote) {
        super("Graphics");
        this.special_vote = specialVote;
        setRatingStrategy(new GraphicsRatingStrategy());
    }


    /**
     * metóda, ktorá umožňuje grafickému kritikovi hlasovať za zadaný film, a zároveň prekonáva metódu v nadradenej triede
     * @param films -film za ktorý hlasuje
     */
    public void vote_with_tickets(Film films){
        special_vote.vote_specially(films,this);
    }

}
