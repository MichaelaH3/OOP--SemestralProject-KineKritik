package CATEGORY;

import java.io.Serializable;

/**
 * Trieda AnimatedFilm predstavuje animovaný film, je odvodená od triedy Film a implementuje rozhranie Votes a Serializable kvôli serializácii
 */
public class AnimatedFilm extends Film implements Votes, Serializable {

    /**
     * metóda pridáva názov filmu, pričom prekonáva metódu triedy film tým že pridá k názvu aj názov kategórie filmu
     * @param title názov filmu na pridanie
     */
    public void add_title(String title) {
        super.add_title(title + " (Animated film)");
    }

    /**
     * metóda pridáva k filmu hviezdu
     * @param star hviezda filmu na pridanie
     */
    public void add_Star(Star star) {
        super.add_Star(star);
    }

    /**
     * metóda zisťuje, či má film hviezdu
     * @return True ak má hviezdu, inak False
     */
    @Override
    public boolean has_Star() {
        return super.has_Star();
    }
}
