package CATEGORY;

/**
 * Rozhranie definuje metódy pre prácu s počtom hlasov, názvom filmu, aj s hodnotením filmu
 */
public interface Votes {

    /**
     * vráti počet hlasov filmu
     * @return počet hlasov
     */
    int get_number_of_votes();

    /**
     * pridáva názov filmu
     * @param title názov filmu na pridanie
     */
    void add_title(String title);

    /**
     * vráti názov filmu
     * @return názov filmu
     */
    String get_title();

    /**
     * pridáva hviezdu filmu
     * @param star hviezda filmu na pridanie
     */
    void add_Star(Star star);

    /**
     * vráti hviezdu filmu
     * @return hviezda filmu
     */
    Star get_star();

    /**
     * overuje, či film má priradenú hviezdu
     * @return True, ak film má priradenú hviezdu, inak False
     */
    boolean has_Star();

    /**
     * inkrementuje počet hlasov filmu
     * @param votesToAdd hodnota na pridanie k počtu hlasov filmu
     */
    void increment_votes(int votesToAdd);

    /**
     * aktualizuje hodnotenie grafiky filmu
     * @param new_rating nové hodnotenie grafiky filmu
     */
    void update_graphics_rating(double new_rating);

    /**
     * aktualizuje hodnotenie zvuku filmu
     * @param new_rating nové hodnotenie zvuku filmu
     */
    void update_sound_rating(double new_rating);

    /**
     * aktualizuje hodnotenie hereckého výkonu filmu
     * @param new_rating nové hodnotenie hereckého výkonu filmu
     */
    void update_acting_rating(double new_rating);

    /**
     * vráti hodnotenie grafiky filmu
     * @return hodnotenie grafiky filmu
     */
    double get_graphics_rating();

    /**
     * nastavuje hodnotenie grafiky filmu
     * @param graphics_rating nové hodnotenie grafiky filmu
     */
    void set_graphics_rating(double graphics_rating);

    /**
     * vráti hodnotenie zvuku filmu
     * @return hodnotenie zvuku filmu
     */
    double get_sound_rating();

    /**
     * nastavuje hodnotenie zvuku filmu
     * @param sound_rating nové hodnotenie zvuku filmu
     */
    void set_sound_rating(double sound_rating);

    /**
     * vráti hodnotenie hereckého výkonu filmu
     * @return hodnotenie hereckého výkonu filmu
     */
    double get_acting_rating();

    /**
     * nastavuje hodnotenie hereckého výkonu filmu
     * @param acting_rating nové hodnotenie hereckého výkonu filmu
     */
    void set_acting_rating(double acting_rating);

    /**
     * vráti kvalitu grafiky filmu
     * @return kvalita grafiky filmu
     */
    double get_graphics_quality();

    /**
     * vráti kvalitu zvuku filmu
     * @return kvalita zvuku filmu
     */
    double get_sound_quality();

    /**
     * vráti kvalitu hereckého výkonu filmu
     * @return kvalita hereckého výkonu filmu
     */
    double get_acting_quality();

    /**
     * overuje, či bol film ohodnotený
     * @return True, ak bol film ohodnotený, inak False
     */
    boolean isRated();

    /**
     * nastavuje príznak, či bol film ohodnotený
     * @param rated True, ak bol film ohodnotený, inak False
     */
    void setRated(boolean rated);
}


