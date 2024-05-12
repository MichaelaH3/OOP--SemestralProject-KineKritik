package CATEGORY;

import OTHER.Serialisation;

import java.io.Serializable;
import java.util.Random;

/**
 * Abstraktná trieda Film predstavuje film a implementuje rozhranie Votes a Serializable kvôli serializácii
 */
public abstract class Film implements Votes, Serializable {

    /**
     * názov filmu
     */
    private String Title;
    /**
     * počet hlasov pre film
     */
    private int votes = 0;
    /**
     * príznak, či je film ohodnotený
     */
    private boolean rated = false;
    /**
     * hviezda filmu
     */
    private Star star;

    /**
     * kvalita grafiky
     */
    private int graphics_quality;
    /**
     * kvalita zvuku
     */
    private int sound_quality;
    /**
     * kvalita hereckého výkonu
     */
    private int acting_quality;

    /**
     * priemerné hodnotenie grafiky
     */
    private double graphics_rating = 0;
    /**
     * priemerné hodnotenie zvuku
     */
    private double sound_rating = 0;
    /**
     * priemerné hodnotenie hereckého výkonu
     */
    private double acting_rating = 0;

    /**
     * konštruktor vytvára nový objekt Film s náhodne vygenerovanými hodnotami kvality
     */
    public Film(){
        Random random = new Random();
        this.star = null;
        this.graphics_quality = random.nextInt(0,10);
        this.sound_quality = random.nextInt(0,10);
        this.acting_quality = random.nextInt(0,10);
    }

    /**
     * metoda (setter) pridáva hviezdu filmu
     * @param star - hviezda na pridanie
     */
    public void add_Star(Star star) {
        this.star = star;
    }

    /**
     * metóda (getter) získava hviezdu filmu
     * @return star - hviezda filmu
     */
    public Star get_star(){return star;}

    /**
     * metóda kontroluje, či má film hviezdu
     * @return True, ak má film priradenú hviezdu, inak False
     */
    public boolean has_Star() {
        if(star != null){
            return true;
        }
        return false;
    }

    /**
     * metóda inkrementuje počet hlasov filmu
     * @param votesToAdd počet hlasov na pridanie
     */
    public void increment_votes(int votesToAdd) {
        this.votes += votesToAdd;
    }

    /**
     * metóda aktualizuje hodnotenie grafiky filmu
     * @param new_rating nové hodnotenie grafiky filmu
     */
    public void update_graphics_rating(double new_rating){
        this.graphics_rating = (graphics_rating + new_rating) /2;
    }

    /**
     * metóda aktualizuje hodnotenie zvuku filmu
     * @param new_rating nové hodnotenie zvuku filmu
     */
    public void update_sound_rating(double new_rating){
        this.sound_rating = (sound_rating + new_rating) /2;
    }

    /**
     * metóda aktualizuje hodnotenie hereckého výkonu filmu
     * @param new_rating nové hodnotenie hereckého výkonu filmu
     */
    public void update_acting_rating(double new_rating){
        this.acting_rating = (acting_rating + new_rating) /2;
    }

    /**
     * metóda (getter) vráti počet hlasov filmu
     * @return počet hlasov filmu
     */
    public int get_number_of_votes(){return votes;}

    /**
     * metóda (setter) pridá filmu nadpis
     * @param title -nadpis
     */
    public void add_title(String title){
        this.Title = title;
    }

    /**
     * metóda (getter) vracia nadpis filmu
     * @return nadpis
     */
    public String get_title(){
        return Title;
    }

    /**
     * metóda (getter) vracia grafické hodnotenie filmu
     * @return grafické hodnotenie
     */
    public double get_graphics_rating() {
        return graphics_rating;
    }

    /**
     * metóda (setter) určí grafické hodnotenie filmu
     * @param graphics_rating - grafické hodnotenie
     */
    public void set_graphics_rating(double graphics_rating) {
        this.graphics_rating = graphics_rating;
    }

    /**
     * metóda (getter) vracia zvukové hodnotenie filmu
     * @return zvukové hodnotenie
     */
    public double get_sound_rating() {
        return sound_rating;
    }

    /**
     * metóda (setter) určí zvukové hodnotenie filmu
     * @param sound_rating - zvukové hodnotenie
     */
    public void set_sound_rating(double sound_rating) {
        this.sound_rating = sound_rating;
    }

    /**
     * metóda (getter) vracia herecké hodnotenie filmu
     * @return herecké hodnotenie
     */
    public double get_acting_rating() {
        return acting_rating;
    }

    /**
     * metóda (setter) určí herecké hodnotenie filmu
     * @param acting_rating - herecké hodnotenie
     */
    public void set_acting_rating(double acting_rating) {
        this.acting_rating = acting_rating;
    }

    /**
     * metóda (getter) vracia grafickú kvalitu filmu
     * @return grafická kvalita
     */
    public double get_graphics_quality() {
        return graphics_quality;
    }

    /**
     * metóda (getter) vracia zvukovú kvalitu filmu
     * @return zvuková kvalita
     */
    public double get_sound_quality() {
        return sound_quality;
    }

    /**
     * metóda (getter) vracia herecké hodnotenie filmu
     * @return herecké hodnotenie
     */
    public double get_acting_quality() {
        return acting_quality;
    }

    /**
     * metóda zisťuje, či je film už ohodnotený
     * @return True ak je ohodnotený, inak False
     */
    public boolean isRated() {
        return rated;
    }

    /**
     * nastavuje príznak, ohodnotenosti filmu
     * @param rated True ak bol ohodnotený, inak False
     */
    public void setRated(boolean rated) {
        this.rated = rated;
    }

}
