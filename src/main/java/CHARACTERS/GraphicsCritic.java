package CHARACTERS;

import CATEGORY.Film;

public class GraphicsCritic extends FilmCritic{
    public GraphicsCritic(){
        super("Graphics");
        setRatingStrategy(new GraphicsRatingStrategy());
    }
}
