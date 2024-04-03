package VOTING;

import CATEGORY.*;
import CHARACTERS.AverageUser;
import CHARACTERS.FilmCritic;

import java.util.Random;

public class KineKritik {

    private AverageUser[] average_user;
    private Comedy[] comedies;
    private Action[] actions;
    private AnimatedFilm[] animatedFilms;

    Random random = new Random();


    public void create_users(int n_average_users, int n_film_lovers, int n_film_critics, First_game gameSetup) {
        int sum = n_average_users + n_film_lovers + n_film_critics;
        average_user = new AverageUser[sum];

        gameSetup.setup(average_user, n_average_users, n_film_lovers, n_film_critics, sum);
    }

    public void create_lists() {
        comedies = new Comedy[5];
        actions = new Action[5];
        animatedFilms = new AnimatedFilm[5];


        for (int i = 0; i < 5; i++) {
            comedies[i] = new Comedy();
            actions[i] = new Action();
            animatedFilms[i] = new AnimatedFilm();
        }

        comedies[0].add_title("Happy0");
        comedies[1].add_title("Happy1");
        comedies[2].add_title("Happy2");
        comedies[3].add_title("Happy3");
        comedies[4].add_title("Happy4");

        actions[0].add_title("Action0");
        actions[1].add_title("Action1");
        actions[2].add_title("Action2");
        actions[3].add_title("Action3");
        actions[4].add_title("Action4");

        animatedFilms[0].add_title("Animated0");
        animatedFilms[1].add_title("Animated1");
        animatedFilms[2].add_title("Animated2");
        animatedFilms[3].add_title("Animated3");
        animatedFilms[4].add_title("Animated4");

    }

    public KineKritik() {
    }

    /*public String vypisujem(int n_average_users, int n_film_lovers){
        int sum = n_average_users + n_film_lovers;
        String vypis = "";

        for(int i = 0; i< n_average_users; i++){
            vypis = vypis + average_user[i].get_weight() + "\n";
        }

        for (int i = n_average_users; i<sum; i++){
            vypis = vypis + average_user[i].get_weight() + "\n";
        }

        return vypis;
    }*/


    public String print_after_voting_comedies(int n_average_users, int n_film_lovers, int n_film_critics) {
        String output = "";

        for (int i = 0; i < (n_average_users + n_film_lovers + n_film_critics); i++) {
            int index_of_voting = random.nextInt(5);
            //average_user[i].vote(comedies[index_of_voting]);
            average_user[i].vote_with_tickets(comedies[index_of_voting]);
            if(average_user[i] instanceof FilmCritic) {
                int individual_rate = random.nextInt(5);
                ((FilmCritic) average_user[i]).set_individual_rate(individual_rate);
                ((FilmCritic) average_user[i]).rateFilm(comedies[index_of_voting]);
            }
        }

        for (int i = 0; i < 5; i++) {
            output += "Number of votes for " + comedies[i].get_title() + " = " + comedies[i].get_number_of_votes() + "\n";
            if(comedies[i].isRated()){
                output += "\tOverall rating for this comedy: \n";
                output += "\tGraphics rating = " + String.format("%.2f",comedies[i].get_graphics_rating()) + "\n";
                output += "\tSound rating = " + String.format("%.2f",comedies[i].get_sound_rating()) + "\n";
                output += "\tActing rating = " + String.format("%.2f",comedies[i].get_acting_rating()) + "\n";
            }
        }

        return output;
    }

    public String print_after_voting_actions(int n_average_users, int n_film_lovers, int n_film_critics) {
        String output = "";
        int index_of_voting = random.nextInt(5);
        for (int i = 0; i < (n_average_users + n_film_lovers + n_film_critics); i++) {
           //average_user[i].vote(actions[random.nextInt(5)]);
            average_user[i].vote_with_tickets(actions[random.nextInt(5)]);
            if(average_user[i] instanceof FilmCritic) {
                int individual_rate = random.nextInt(5);
                ((FilmCritic) average_user[i]).set_individual_rate(individual_rate);
                ((FilmCritic) average_user[i]).rateFilm(actions[index_of_voting]);
            }
        }

        for (int i = 0; i < 5; i++) {
            output += actions[i].get_title() + ' ' + actions[i].get_number_of_votes() + "\n";
            if(actions[i].isRated()){
                output += "\tOverall rating for this action: \n";
                output += "\tGraphics rating = " + String.format("%.2f",actions[i].get_graphics_rating()) + "\n";
                output += "\tSound rating = " + String.format("%.2f",actions[i].get_sound_rating()) + "\n";
                output += "\tActing rating = " + String.format("%.2f",actions[i].get_acting_rating()) + "\n";
            }
        }

        return output;
    }

    public String print_after_voting_animated(int n_average_users, int n_film_lovers, int n_film_critics) {
        String output = "";
        int index_of_voting = random.nextInt(5);
        for (int i = 0; i < (n_average_users + n_film_lovers + n_film_critics); i++) {
            //average_user[i].vote(animatedFilms[random.nextInt(5)]);
            average_user[i].vote_with_tickets(animatedFilms[random.nextInt(5)]);
            if(average_user[i] instanceof FilmCritic) {
                int individual_rate = random.nextInt(5);
                ((FilmCritic) average_user[i]).set_individual_rate(individual_rate);
                ((FilmCritic) average_user[i]).rateFilm(animatedFilms[index_of_voting]);
            }
        }

        for (int i = 0; i < 5; i++) {
            output += animatedFilms[i].get_title() + ' ' + animatedFilms[i].get_number_of_votes() + "\n";
            if(animatedFilms[i].isRated()){
                output += "\tOverall rating for this animated film: \n";
                output += "\tGraphics rating = " + String.format("%.2f",animatedFilms[i].get_graphics_rating()) + "\n";
                output += "\tSound rating = " + String.format("%.2f",animatedFilms[i].get_sound_rating()) + "\n";
                output += "\tActing rating = " + String.format("%.2f",animatedFilms[i].get_acting_rating()) + "\n";
            }
        }

        return output;
    }

    public String results() {
        String output = "";

        int index_comedies = 0;
        int index_actions = 0;
        int index_animated = 0;

        int max_comedies = 0;
        int max_actions = 0;
        int max_animated = 0;
        for (int i = 0; i < 5; i++) {
            if (comedies[i].get_number_of_votes() > max_comedies) {
                max_comedies = comedies[i].get_number_of_votes();
                index_comedies = i;
            }
            ;
            if (actions[i].get_number_of_votes() > max_actions) {
                max_actions = actions[i].get_number_of_votes();
                index_actions = i;
            }
            ;
            if (animatedFilms[i].get_number_of_votes() > max_animated) {
                max_animated = animatedFilms[i].get_number_of_votes();
                index_animated = i;
            }
            ;
        }


        output = "The winner in category Comedy: " + comedies[index_comedies].get_title() + "\n" + "The winner in category Action: " + actions[index_actions].get_title() + "\n" + "The winner in category AnimatedFilm: " + animatedFilms[index_animated].get_title() + "\n";
        if (max_comedies > max_animated && max_comedies > max_actions) {
            output += "The best film of all: " + comedies[index_comedies].get_title();
        } else if (max_comedies < max_animated && max_animated > max_actions) {
            output += "The best film of all: " + animatedFilms[index_animated].get_title();
        } else if (max_comedies < max_actions && max_actions > max_animated) {
            output += "The best film of all: " + actions[index_actions].get_title();
        }
        return output;
    }

    /*public String print_Voters(int n_average_users, int n_film_lovers, int n_film_critics) {
        String output = "";
        for (int i = 0; i < n_average_users + n_film_lovers + n_film_critics; i++) {
            int ID = average_user[i].get_ID();
            if (ID >= 0 && ID <= 8000) {
                output += "User - Average:   " + ID + "\n";
            } else if (ID > 8000 && ID <= 10000) {
                output += "User - Film Lover:   " + ID + "\n";
            } else if (ID > 10000 && ID <= 13000) {
                FilmCritic critic = (FilmCritic) average_user[i];
                output += "User - Film Critic (" + critic.get_type() + "):  " + ID + "\n";
            }
        }
        return output;
    }*/
    public String print_Voters(int n_average_users, int n_film_lovers, int n_film_critics) {
        String output = "";
        for (int i = 0; i < n_average_users + n_film_lovers + n_film_critics; i++) {
            int ID = average_user[i].get_ID();
            if (ID >= 0 && ID <= 8000) {
                output += "User - Average:   " + ID + " - "+average_user[i].show_special_vote()+ "\n";
            } else if (ID > 8000 && ID <= 10000) {
                output += "User - Film Lover:   " + ID + " - "+average_user[i].show_special_vote()+"\n";
            } else if (ID > 10000 && ID <= 13000) {
                FilmCritic critic = (FilmCritic) average_user[i];
                output += "User - Film Critic (" + critic.get_type() + "):  " + ID +" - "+ average_user[i].show_special_vote()+"\n";
            }
        }
        return output;
    }

    public String print_Comedies() {
        String output = "";
        for (int i = 0; i < 5; i++) {
            output += comedies[i].get_title() + "\n";
        }
        return output;
    }

    public String print_Actions() {
        String output = "";
        for (int i = 0; i < 5; i++) {
            output += actions[i].get_title() + "\n";
        }
        return output;
    }

    public String print_AnimatedFilms() {
        String output = "";
        for (int i = 0; i < 5; i++) {
            output += animatedFilms[i].get_title() + "\n";
        }
        return output;
    }

}



//aspon 1 hierarchia dedenia, polymorfizmus (super) - prekonavanie metody, agregácia - 1 atribút niektorej z tried bude znova trieda a bude ovplyvnovat niektorú z metód, ktorú tam mám
// používateľské rozhranie má byť oddelené od logiky
// moze byt model view controller
//nejaký zárodok dokumentácie - zadanie + popísanie kde sú splnené podmienky napr. moja hierarchia je... agregácia je v... + oproti prezentácci som dorobila ešte...