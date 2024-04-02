package CHARACTERS;

public class ActingCritic extends FilmCritic{
    public ActingCritic(){
        super("Acting");
        setRatingStrategy(new ActingRatingStrategy());
    }
}
