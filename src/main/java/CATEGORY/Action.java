package CATEGORY;

import java.io.Serializable;

/**
 * Trieda Action predstavuje akčný film, je odvodená od triedy Film a implementuje rozhranie Votes a Serializable kvôli serializácii
 */
public class Action extends Film implements Votes, Serializable {

    /**
     * metóda pridáva názov filmu, pričom prekonáva metódu triedy film tým že pridá k názvu aj názov kategórie filmu
     * @param title názov filmu na pridanie
     */
    public void add_title(String title) {
        super.add_title(title + " (Action)");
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
    public boolean has_Star() {
        return super.has_Star();
    }
}
