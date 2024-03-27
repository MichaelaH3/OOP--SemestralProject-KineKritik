package VOTING;

import CATEGORY.*;
import CHARACTERS.AverageUser;

import java.util.Random;

public class KineKritik {

    private AverageUser[] average_user;
    private Comedy[] comedies;
    private Action[] actions;
    private AnimatedFilm[] animatedFilms;

    Random random = new Random();


    public void create_users(int n_average_users, int n_film_lovers, First_game gameSetup) {
        int sum = n_average_users + n_film_lovers;
        average_user = new AverageUser[sum];

        gameSetup.setup(average_user, n_average_users, n_film_lovers, sum);
    }

    public void create_lists() {
        comedies = new Comedy[5];
        actions = new Action[5];
        animatedFilms = new AnimatedFilm[5];


        for(int i =0;i<5;i++){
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

    public KineKritik(){}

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



    public String vypisujem_hlas_comedies(int n_average_users, int n_film_lovers){
        String vypis = "";

        for(int i = 0; i< (n_average_users + n_film_lovers); i++){
            average_user[i].hlasuj(comedies[random.nextInt(5)]);
        }

        for(int i = 0; i< 5; i++){
            vypis += comedies[i].get_title() + ' ' +  comedies[i].get_number_of_votes() + "\n";
        }

        return vypis;
    }

    public String vypisujem_hlas_actions(int n_average_users, int n_film_lovers){
        String vypis = "";

        for(int i = 0; i< (n_average_users + n_film_lovers); i++){
            average_user[i].hlasuj(actions[random.nextInt(5)]);
        }

        for(int i = 0; i< 5; i++){
            vypis += actions[i].get_title() + ' ' +  actions[i].get_number_of_votes() + "\n";
        }

        return vypis;
    }

    public String vypisujem_hlas_animated(int n_average_users, int n_film_lovers){
        String vypis = "";

        for(int i = 0; i< (n_average_users + n_film_lovers); i++){
            average_user[i].hlasuj(animatedFilms[random.nextInt(5)]);
        }

        for(int i = 0; i< 5; i++){
            vypis += animatedFilms[i].get_title() + ' ' +  animatedFilms[i].get_number_of_votes() + "\n";
        }

        return vypis;
    }

    public String vysledky(){
        String vypis = "";

        int index_comedies=0;
        int index_actions = 0;
        int index_animated = 0;

        int max_comedies = 0;
        int max_actions = 0;
        int max_animated = 0;
        for(int i = 0; i<5;i++){
            if(comedies[i].get_number_of_votes() > max_comedies){
                max_comedies = comedies[i].get_number_of_votes();
                index_comedies = i;
            };
            if(actions[i].get_number_of_votes() > max_actions){
                max_actions = actions[i].get_number_of_votes();
                index_actions = i;
            };
            if(animatedFilms[i].get_number_of_votes() > max_animated){
                max_animated = animatedFilms[i].get_number_of_votes();
                index_animated = i;
            };
        }



        vypis = "The winner in category Comedy: " + comedies[index_comedies].get_title() + "\n" + "The winner in category Action: " + actions[index_actions].get_title() + "\n" + "The winner in category AnimatedFilm: " + animatedFilms[index_animated].get_title() + "\n";
        if(max_comedies>max_animated && max_comedies> max_actions){
            vypis += "The best film of all: " + comedies[index_comedies].get_title();
        }
        else if(max_comedies<max_animated && max_animated> max_actions){
            vypis += "The best film of all: " + animatedFilms[index_animated].get_title();
        }
        else if(max_comedies<max_actions && max_actions> max_animated){
            vypis += "The best film of all: " + actions[index_actions].get_title();
        }
        return vypis;
    }

    public String print_Voters(int n_average_users, int n_film_lovers){
        String vypis = "";
        for(int i = 0; i<n_average_users+n_film_lovers; i++){
            int ID = average_user[i].get_ID();
            if(ID>=0 && ID<=8000) {
                vypis += "User - Average:   " + ID + "\n";
                }
            else if(ID>8000 && ID<=10000){
                vypis += "User - Film Lover:   " + ID + "\n";
            }
        }
        return vypis;
    }

    public String print_Comedies(){
        String vypis = "";
        for (int i = 0; i<5;i++){
            vypis += comedies[i].get_title() + "\n";
        }
        return vypis;
    }

    public String print_Actions(){
        String vypis = "";
        for (int i = 0; i<5;i++){
            vypis += actions[i].get_title() + "\n";
        }
        return vypis;
    }

    public String print_AnimatedFilms(){
        String vypis = "";
        for (int i = 0; i<5;i++){
            vypis += animatedFilms[i].get_title() + "\n";
        }
        return vypis;
    }

}
