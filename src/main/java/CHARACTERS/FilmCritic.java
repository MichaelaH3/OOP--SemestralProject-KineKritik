package CHARACTERS;

import CATEGORY.Film;

import java.util.Random;

public abstract class FilmCritic extends AverageUser{
    private int credibility;
    private int individual_rate;
    protected String type;
    private FilmRatingStrategy ratingStrategy;


    public FilmCritic() {
        Random random = new Random();
        this.credibility = random.nextInt(10);
    }
    public FilmCritic(SpecialVote specialVote, FilmRatingStrategy ratingStrategy) {
        this.special_vote = specialVote;
        this.ratingStrategy = ratingStrategy;
    }

    // Constructor with rating strategy
    public FilmCritic(FilmRatingStrategy ratingStrategy) {
        this.ratingStrategy = ratingStrategy;

    }

    // Constructor with type
    public FilmCritic(String type) {
        this();
        this.type = type;
    }

    public FilmCritic(String type, FilmRatingStrategy ratingStrategy) {
        this(type);
        this.ratingStrategy = ratingStrategy;
    }

    public int get_strength_of_vote(){return super.strength_of_vote*5;}


    public void setRatingStrategy(FilmRatingStrategy ratingStrategy) {
        this.ratingStrategy = ratingStrategy;
    }

    public FilmRatingStrategy getRatingStrategy(){
        return ratingStrategy;
    }


    public int get_credibility() {
        return credibility;
    }

    public int get_individual_rate(){
        return individual_rate;
    }

    public void set_individual_rate(int individual_rate){
        this.individual_rate = individual_rate;
    }

    public String get_type(){
        return type;
    }

    public void set_type(String type){
        this.type = type;
    }



   /* public void vote(Film films){films.increment_votes(super.strength_of_vote * 5);
    }*/

    public void rateFilm(Film film) {
        if (ratingStrategy != null) {
            ratingStrategy.rate_film(film, this);
        }
    }






}
