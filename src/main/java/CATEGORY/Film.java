package CATEGORY;

import java.util.Random;

public abstract class Film implements Votes{
    private String Title;
    private int votes = 0;
    private boolean rated = false;
    private Star star;


    private int graphics_quality;
    private int sound_quality;
    private int acting_quality;
    private double graphics_rating = 0;
    private double sound_rating = 0;
    private double acting_rating = 0;

    public Film(){
        Random random = new Random();
        this.star = null;
        this.graphics_quality = random.nextInt(0,10);
        this.sound_quality = random.nextInt(0,10);
        this.acting_quality = random.nextInt(0,10);
    }

    public void add_Star(Star star) {
        this.star = star;
    }

    public Star get_star(){return star;}

    public boolean has_Star() {
        if(star != null){
            return true;
        }
        return false;
    }


    public void increment_votes(int votesToAdd) {
        this.votes += votesToAdd;
    }

    public void update_graphics_rating(double new_rating){
        this.graphics_rating = (graphics_rating + new_rating) /2;
    }
    public void update_sound_rating(double new_rating){
        this.sound_rating = (sound_rating + new_rating) /2;
    }
    public void update_acting_rating(double new_rating){
        this.acting_rating = (acting_rating + new_rating) /2;
    }

    public int get_number_of_votes(){return votes;}

    public void add_title(String title){
        this.Title = title;
    }
    public String get_title(){
        return Title;
    }


    public double get_graphics_rating() {
        return graphics_rating;
    }

    public void set_graphics_rating(double graphics_rating) {
        this.graphics_rating = graphics_rating;
    }


    public double get_sound_rating() {
        return sound_rating;
    }

    public void set_sound_rating(double sound_rating) {
        this.sound_rating = sound_rating;
    }

    public double get_acting_rating() {
        return acting_rating;
    }

    public void set_acting_rating(double acting_rating) {
        this.acting_rating = acting_rating;
    }

    public double get_graphics_quality() {
        return graphics_quality;
    }
    public double get_sound_quality() {
        return sound_quality;
    }
    public double get_acting_quality() {
        return acting_quality;
    }

    public boolean isRated() {
        return rated;
    }
    public void setRated(boolean rated) {
        this.rated = rated;
    }

}
