package CHARACTERS;

public class SoundCritic extends FilmCritic{
    public SoundCritic(){
        super("Sound");
        setRatingStrategy(new SoundRatingStrategy());
    }
}

