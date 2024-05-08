package VOTING;

import CHARACTERS.*;

import java.util.Random;


/**
 * Trieda SpecialVoteSetup implementuje rozhranie First_game a slúži na nastavenie systému
 */
public class SpecialVoteSetup implements First_game {

    /**
     * pole používateľských mien, na náhodný výber pri vytvorení počiatočných používateľov po spustení systému
     */
    private String[] usernames = {
            "popcornlover",
            "cinemafreak",
            "filmgeek",
            "screenjunkie",
            "moviemaster",
            "cineaste",
            "flickenthusiast",
            "filmaddict",
            "moviebuff",
            "cinephile",
            "silver-screenfan",
            "cinemafanatic",
            "filmcritic",
            "movienerd",
            "bigscreenfan",
            "filmfan",
            "moviegoer",
            "cinemaholic",
            "cinefile",
            "filmlover",
            "moviefan",
            "theaterenthusiast",
            "movielover",
            "cinemania",
            "filmconnoisseur",
            "cinemalover",
            "cineaddict",
            "moviewatcher",
            "cinemafollower",
            "filmdevotee",
            "cinesnob",
            "filmgoer",
            "movieman",
            "cinemaphile",
            "filmaholic",
            "movieenthusiast",
            "cinebuff",
            "filmgoer",
            "filmaficionado",
            "cinephilia",
            "moviewatcher",
            "cinemafan",
            "filmfreak",
            "movieaddict",
            "cineenthusiast",
            "moviejunkie",
            "filmjunkie",
            "cinemafollower",
            "movieenthusiast"
    };
    Random random = new Random();

    /**
     * metóda nastavuje počiatočných používateľov na náhodnej báze
     * @param average_users - pole používateľov
     * @param n_average_users - počet bežných používateľov
     * @param n_film_lovers - počet filmových nadšencov
     * @param n_film_critics - počet filmových kritikov
     * @param sum - celkový počet používateľov
     */
    public void setup(AverageUser[] average_users, int n_average_users, int n_film_lovers, int n_film_critics, int sum) {
        for(int i = 0; i< n_average_users; i++){
            average_users[i] = switch(i%11){
                case 0 -> new AverageUser(new GoldenSpecialVote());
                case 5 -> new AverageUser(new SilverSpecialVote());
                case 8 -> new AverageUser(new SilverSpecialVote());
                default -> new AverageUser(new BronzeSpecialVote());

            };
            /*if(i == 0){
                average_users[i] = new AverageUser(new GoldenSpecialVote());
            }

            else if(i%2 == 0){
                average_users[i] = new AverageUser(new SilverSpecialVote());
            }
            else {
                average_users[i] = new AverageUser(new BronzeSpecialVote());
            }*/

            average_users[i].add_ID(random.nextInt(0,8000));
            average_users[i].set_username(usernames[random.nextInt(0,49)]);
        }

        for (int i = n_average_users; i<n_average_users+n_film_lovers; i++){
            average_users[i] = switch(i%11){
                case 0 -> new FilmLover(new GoldenSpecialVote());
                case 5 -> new FilmLover(new SilverSpecialVote());
                case 8 -> new FilmLover(new SilverSpecialVote());
                default -> new FilmLover(new BronzeSpecialVote());

            };
            /*
            if(i == 0){
                average_users[i] = new FilmLover(new GoldenSpecialVote());
            }

            else if(i%2 == 0){
                average_users[i] = new FilmLover(new SilverSpecialVote());
            }
            else {
                average_users[i] = new FilmLover(new BronzeSpecialVote());
            }*/
            average_users[i].add_ID(random.nextInt(8001,10000));
            average_users[i].set_username(usernames[random.nextInt(0,49)]);
        }

        for (int i = n_average_users + n_film_lovers; i<sum; i++){
            int new_ID = random.nextInt(10001, 13000);
            if (new_ID <= 11000) {
                average_users[i] = new GraphicsCritic(new GoldenSpecialVote());
                average_users[i].add_ID(new_ID);
                average_users[i].set_username(usernames[random.nextInt(0,49)]);
            } else if (new_ID > 11000 && new_ID <= 12000) {
                average_users[i] = new SoundCritic(new SilverSpecialVote());
                average_users[i].add_ID(new_ID);
                average_users[i].set_username(usernames[random.nextInt(0,49)]);
            } else if (new_ID > 12000 && new_ID <= 13000) {
                average_users[i] = new ActingCritic(new BronzeSpecialVote());
                average_users[i].add_ID(new_ID);
                average_users[i].set_username(usernames[random.nextInt(0,49)]);
            }
        }
    }
}