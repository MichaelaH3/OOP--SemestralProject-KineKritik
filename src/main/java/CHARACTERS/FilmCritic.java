package CHARACTERS;

import CATEGORY.Film;

import java.util.Random;

/**
 * Abstraktná trieda FilmCritic predstavuje filmového kritika a je odvodená od triedy AverageUser
 */
public abstract class FilmCritic extends AverageUser{

    /**
     * dôverihodnosť filmového kritika
     */
    private int credibility;

    /**
     * individuálne hodnotenie kritika
     */
    private int individual_rate;

    /**
     * typ kritika
     */
    protected String type;

    /**
     * stratégia hodnotenia kritika
     */
    private FilmRatingStrategy ratingStrategy;

    /**
     * bezparametrický konštruktor pre vytvorenie objektu FilmCritic
     */
    public FilmCritic() {
        Random random = new Random();
        this.credibility = random.nextInt(10);
    }

    /**
     * konštruktor pre vytvorenie objektu FilmCritic s určeným špeciálnym hlasom a stratégiou hodnotenia
     * @param specialVote - špeciálny hlas používateľa
     * @param ratingStrategy - stratégia hodnotenia
     */
    public FilmCritic(SpecialVote specialVote, FilmRatingStrategy ratingStrategy) {
        this.special_vote = specialVote;
        this.ratingStrategy = ratingStrategy;
    }

    /**
     * konštruktor pre vytvorenie objektu FilmCritic s určenou stratégiou hodnotenia
     * @param ratingStrategy - stratégia hodnotenia kritika
     */
    public FilmCritic(FilmRatingStrategy ratingStrategy) {
        this.ratingStrategy = ratingStrategy;

    }

    /**
     * konštruktor pre vytvorenie objektu FilmCritic s určeným typom filmového kritika
     * @param type - typ
     */
    public FilmCritic(String type) {
        this();
        this.type = type;
    }


    /**
     * konštruktor pre vytvorenie objektu FilmCritic s určeným typom filmového kritika a stratégiou hodnotenia
     * @param type - typ
     * @param ratingStrategy - stratégia
     */
    public FilmCritic(String type, FilmRatingStrategy ratingStrategy) {
        this(type);
        this.ratingStrategy = ratingStrategy;
    }

    /**
     * metóda (getter) vráti silu hlasu kritika
     * @return sila hlasu
     */
    public int get_strength_of_vote(){return super.strength_of_vote*5;}

    /**
     * metóda (setter) nastaví stratégiu hodnotenia kritika
     * @param ratingStrategy - stratégia hodnotenia
     */
    public void setRatingStrategy(FilmRatingStrategy ratingStrategy) {
        this.ratingStrategy = ratingStrategy;
    }

    /**
     * metóda (getter) vráti stratégiu hodnotenia
     * @return stratégia hodnotenia
     */
    public FilmRatingStrategy getRatingStrategy(){
        return ratingStrategy;
    }

    /**
     * metóda (getter) vráti dôverihodnosť kritika
     * @return dôverihodnosť
     */
    public int get_credibility() {
        return credibility;
    }

    /**
     * metóda (getter) vráti indviduálne hodnotenie kritika
     * @return individuálne hodnotenie
     */
    public int get_individual_rate(){
        return individual_rate;
    }

    /**
     * metóda (setter) nastaví individuálne hodnotenie kritika
     * @param individual_rate - individuálne hodnotenie
     */
    public void set_individual_rate(int individual_rate){
        this.individual_rate = individual_rate;
    }

    /**
     * metóda (getter) vráti typ kritika
     * @return typ
     */
    public String get_type(){
        return type;
    }


    /**
     * metóda (setter) nastaví typ kritika
     * @param type - typ
     */
    public void set_type(String type){
        this.type = type;
    }



   /* public void vote(Film films){films.increment_votes(super.strength_of_vote * 5);
    }*/


    /**
     * metóda, ktorá umožňuje kritikovi hodnotiť daný film podľa zvolenej stratégie hodnotenia
     * @param film - film na ohodnotenie
     */
    public void rateFilm(Film film) {
        if (ratingStrategy != null) {
            ratingStrategy.rate_film(film, this);
        }
    }






}
