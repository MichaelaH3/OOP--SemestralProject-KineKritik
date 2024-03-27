package CATEGORY;

public class Film implements Votes{
    private String Title;
    public int votes = 0;
    private double graphics_rating;
    private double sound_rating;
    private double acting_rating;

    public int get_number_of_votes(){return votes;}

    public void add_title(String title){
        this.Title = title;
    }
    public String get_title(){
        return Title;
    }




   /* // Gettery a settery pro hodnocení grafiky
    public double getGraphicsRating() {
        return graphics_rating;
    }

    public void setGraphicsRating(double graphics_rating) {
        this.graphics_rating = graphics_rating;
    }

    // Gettery a settery pro hodnocení zvuku
    public double getSoundRating() {
        return sound_rating;
    }

    public void setSoundRating(double sound_rating) {
        this.sound_rating = sound_rating;
    }

    // Gettery a settery pro hodnocení hereckého výkonu
    public double getActingRating() {
        return acting_rating;
    }

    public void setActingRating(double acting_rating) {
        this.acting_rating = acting_rating;
    }

    public String getTitle() {
        return Title;
    }

    public int getVotes() {
        return votes;
    }*/


}
