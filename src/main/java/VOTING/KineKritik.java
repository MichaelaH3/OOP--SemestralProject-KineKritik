package VOTING;

import CATEGORY.*;
import CHARACTERS.*;

import java.util.Random;
import java.util.Arrays;

public class KineKritik {

    private AverageUser[] average_user;
    private Comedy[] comedies;
    private Action[] actions;
    private AnimatedFilm[] animatedFilms;
    private Admin admin;

    private int n_average_users;
    private int n_film_lovers;
    private int n_film_critics;
    private int n_comedies;
    private int n_actions;
    private int n_animated;
    private Voting_Results_Observer<Film> votingObserver;
    public KineKritik() {
        votingObserver = new Voting_Results_Observer<>();
    }

    public void set_n_users(int n_average_users, int n_film_lovers, int n_film_critics){
        this.n_average_users = n_average_users;
        this.n_film_lovers = n_film_lovers;
        this.n_film_critics = n_film_critics;
    }

    public void set_n_films(int n_comedies, int n_actions, int n_animated){
        this.n_comedies = n_comedies;
        this.n_actions = n_actions;
        this.n_animated = n_animated;
    }

    public void setComedies(Comedy[] comedies) {
        this.comedies = comedies;
        n_comedies++;
    }

    public void setActions(Action[] actions) {
        this.actions = actions;
        n_actions++;
    }

    public void setAnimatedFilms(AnimatedFilm[] animatedFilms) {
        this.animatedFilms = animatedFilms;
        n_animated++;
    }


    public int get_N_average_users(){
        return n_average_users;
    }
    public int get_N_film_lovers(){
        return n_film_lovers;
    }
    public int get_N_film_critics(){
        return n_film_critics;
    }


    public int get_n_comedies(){
        return n_comedies;
    }

    public int get_n_actions(){
        return n_actions;
    }

    public int get_n_animated(){
        return n_animated;
    }

    Random random = new Random();


    public void create_users(int n_average_users, int n_film_lovers, int n_film_critics, First_game gameSetup) {
        int sum = n_average_users + n_film_lovers + n_film_critics;
        average_user = new AverageUser[sum];
        admin = new Admin(this);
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

        comedies[0].add_title("The Hangover");
        comedies[1].add_title("Superbad");
        comedies[2].add_title("Bridesmaids");
        comedies[3].add_title("Anchorman");
        comedies[4].add_title("Dumb and Dumber");

        actions[0].add_title("Die Hard");
        actions[1].add_title("Mad Max: Fury Road");
        actions[2].add_title("The Dark Knight");
        actions[3].add_title("John Wick");
        actions[4].add_title("Terminator");

        animatedFilms[0].add_title("Toy Story");
        animatedFilms[1].add_title("Finding Nemo");
        animatedFilms[2].add_title("The Lion King");
        animatedFilms[3].add_title("Shrek");
        animatedFilms[4].add_title("Frozen");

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

    public void firs_random_voting(int n_average_users, int n_film_lovers, int n_film_critics){
        for (int i = 0; i < (n_average_users + n_film_lovers + n_film_critics); i++) {
            int index_of_voting = random.nextInt(5);
            //average_user[i].vote(comedies[index_of_voting]);
            average_user[i].vote_with_tickets(comedies[index_of_voting]);
            if(average_user[i] instanceof FilmCritic) {
                int individual_rate = random.nextInt(5);
                ((FilmCritic) average_user[i]).set_individual_rate(individual_rate);
                ((FilmCritic) average_user[i]).rateFilm(comedies[index_of_voting]);
            }
            votingObserver.update_Votes(comedies[index_of_voting]);
        }

        for (int i = 0; i < (n_average_users + n_film_lovers + n_film_critics); i++) {
            int index_of_voting = random.nextInt(5);
            //average_user[i].vote(actions[random.nextInt(5)]);
            average_user[i].vote_with_tickets(actions[random.nextInt(5)]);
            if(average_user[i] instanceof FilmCritic) {
                int individual_rate = random.nextInt(5);
                ((FilmCritic) average_user[i]).set_individual_rate(individual_rate);
                ((FilmCritic) average_user[i]).rateFilm(actions[index_of_voting]);
            }
            votingObserver.update_Votes(actions[index_of_voting]);
        }

        for (int i = 0; i < (n_average_users + n_film_lovers + n_film_critics); i++) {
            int index_of_voting = random.nextInt(5);
            //average_user[i].vote(animatedFilms[random.nextInt(5)]);
            average_user[i].vote_with_tickets(animatedFilms[random.nextInt(5)]);
            if(average_user[i] instanceof FilmCritic) {
                int individual_rate = random.nextInt(5);
                ((FilmCritic) average_user[i]).set_individual_rate(individual_rate);
                ((FilmCritic) average_user[i]).rateFilm(animatedFilms[index_of_voting]);
            }
            votingObserver.update_Votes(animatedFilms[index_of_voting]);
        }


    }

    public String print_after_voting_comedies(int n_comedies) {
        String output = "";

        /*for (int i = 0; i < (n_average_users + n_film_lovers + n_film_critics); i++) {
            int index_of_voting = random.nextInt(5);
            //average_user[i].vote(comedies[index_of_voting]);
            average_user[i].vote_with_tickets(comedies[index_of_voting]);
            if(average_user[i] instanceof FilmCritic) {
                int individual_rate = random.nextInt(5);
                ((FilmCritic) average_user[i]).set_individual_rate(individual_rate);
                ((FilmCritic) average_user[i]).rateFilm(comedies[index_of_voting]);
            }
        }*/

        for (int i = 0; i < n_comedies; i++) {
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

    public String print_after_voting_actions(int n_actions) {
        String output = "";

       /* for (int i = 0; i < (n_average_users + n_film_lovers + n_film_critics); i++) {
            int index_of_voting = random.nextInt(5);
           //average_user[i].vote(actions[random.nextInt(5)]);
            average_user[i].vote_with_tickets(actions[random.nextInt(5)]);
            if(average_user[i] instanceof FilmCritic) {
                int individual_rate = random.nextInt(5);
                ((FilmCritic) average_user[i]).set_individual_rate(individual_rate);
                ((FilmCritic) average_user[i]).rateFilm(actions[index_of_voting]);
            }
        }*/

        for (int i = 0; i < n_actions; i++) {
            output += "Number of votes for " + actions[i].get_title() + " = " + actions[i].get_number_of_votes() + "\n";
            if(actions[i].isRated()){
                output += "\tOverall rating for this action: \n";
                output += "\tGraphics rating = " + String.format("%.2f",actions[i].get_graphics_rating()) + "\n";
                output += "\tSound rating = " + String.format("%.2f",actions[i].get_sound_rating()) + "\n";
                output += "\tActing rating = " + String.format("%.2f",actions[i].get_acting_rating()) + "\n";
            }
        }

        return output;
    }

    public String print_after_voting_animated(int n_animated) {
        String output = "";
        /*for (int i = 0; i < (n_average_users + n_film_lovers + n_film_critics); i++) {
            int index_of_voting = random.nextInt(5);
            //average_user[i].vote(animatedFilms[random.nextInt(5)]);
            average_user[i].vote_with_tickets(animatedFilms[random.nextInt(5)]);
            if(average_user[i] instanceof FilmCritic) {
                int individual_rate = random.nextInt(5);
                ((FilmCritic) average_user[i]).set_individual_rate(individual_rate);
                ((FilmCritic) average_user[i]).rateFilm(animatedFilms[index_of_voting]);
            }
        }*/

        for (int i = 0; i < n_animated; i++) {
            output += "Number of votes for " + animatedFilms[i].get_title() + " = " + animatedFilms[i].get_number_of_votes() + "\n";
            if(animatedFilms[i].isRated()){
                output += "\tOverall rating for this animated film: \n";
                output += "\tGraphics rating = " + String.format("%.2f",animatedFilms[i].get_graphics_rating()) + "\n";
                output += "\tSound rating = " + String.format("%.2f",animatedFilms[i].get_sound_rating()) + "\n";
                output += "\tActing rating = " + String.format("%.2f",animatedFilms[i].get_acting_rating()) + "\n";
            }
        }

        return output;
    }

    public String results(int n_comedies, int n_actions, int n_animated) {
        String output = "";

        int index_comedies = 0;
        int index_actions = 0;
        int index_animated = 0;

        int max_comedies = 0;
        int max_actions = 0;
        int max_animated = 0;
        for (int i = 0; i < n_comedies; i++) {
            if (comedies[i].get_number_of_votes() > max_comedies) {
                max_comedies = comedies[i].get_number_of_votes();
                index_comedies = i;
            }
        }
        for (int i = 0; i < n_actions; i++) {
            if (actions[i].get_number_of_votes() > max_actions) {
                max_actions = actions[i].get_number_of_votes();
                index_actions = i;
            }
        }
        for (int i = 0; i < n_animated; i++) {
            if (animatedFilms[i].get_number_of_votes() > max_animated) {
                max_animated = animatedFilms[i].get_number_of_votes();
                index_animated = i;
            }
        }

        output = "The winner in category Comedy: " + comedies[index_comedies].get_title() + "\n" + "The winner in category Action: " + actions[index_actions].get_title() + "\n" + "The winner in category AnimatedFilm: " + animatedFilms[index_animated].get_title() + "\n";
        /*if (max_comedies > max_animated && max_comedies > max_actions) {
            output += "The best film of all: " + comedies[index_comedies].get_title();
        } else if (max_comedies < max_animated && max_animated > max_actions) {
            output += "The best film of all: " + animatedFilms[index_animated].get_title();
        } else if (max_comedies < max_actions && max_actions > max_animated) {
            output += "The best film of all: " + actions[index_actions].get_title();
        }*/
        output += votingObserver.display_Winner();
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
                    output += "User -> " + average_user[i].get_username()+ "- Average:   " + ID + " - "+average_user[i].show_special_vote()+ "\n";
                } else if (ID > 8001 && ID <= 10000) {
                    output += "User -> " + average_user[i].get_username()+ "- Film Lover:   " + ID + " - "+average_user[i].show_special_vote()+"\n";
                } else if (ID > 10001 && ID <= 13000) {
                    FilmCritic critic = (FilmCritic) average_user[i];
                    output += "User -> " + average_user[i].get_username()+ " - Film Critic (" + critic.get_type() + "):  " + ID + " - "+ average_user[i].show_special_vote()+"\n";
                }

        }
        return output;
    }

   /* public String print_Comedies() {
        String output = "______________Comedies:_______________ \n";
        for (int i = 0; i < n_comedies; i++) {
            output += (i+1)+". " +comedies[i].get_title() + "\n";
        }
        return output;
    }

    public String print_Actions() {
        String output = "______________Actions:_______________\n";
        for (int i = 0; i < n_actions; i++) {
            output += (i+1) + ". " + actions[i].get_title() + "\n";
        }
        return output;
    }

    public String print_AnimatedFilms() {
        String output = "______________Animated:_______________\n";
        for (int i = 0; i < n_animated; i++) {
            output += (i+1)+". "+ animatedFilms[i].get_title() + "\n";
        }
        return output;
    }*/

    public String print_Comedies() {
        String output = "______________Comedies:_______________ \n";
        for (int i = 0; i < n_comedies; i++) {
            String filmTitle = comedies[i].get_title();
            if (comedies[i].has_Star()) {
                filmTitle += " - awarded with * (" + comedies[i].get_star().get_type() + ")";
            }
            output += (i + 1) + ". " + filmTitle + "\n";
        }
        return output;
    }

    public String print_Actions() {
        String output = "______________Actions:_______________\n";
        for (int i = 0; i < n_actions; i++) {
            String filmTitle = actions[i].get_title();
            if (actions[i].has_Star()) {
                filmTitle += " - awarded with * (" + actions[i].get_star().get_type() + ")";
            }
            output += (i + 1) + ". " + filmTitle + "\n";
        }
        return output;
    }

    public String print_AnimatedFilms() {
        String output = "______________Animated:_______________\n";
        for (int i = 0; i < n_animated; i++) {
            String filmTitle = animatedFilms[i].get_title();
            if (animatedFilms[i].has_Star()) {
                filmTitle += " - awarded with * (" + animatedFilms[i].get_star().get_type() + ")";
            }
            output += (i + 1) + ". " + filmTitle + "\n";
        }
        return output;
    }


    public void addUser(int ID, String username) {
        AverageUser user = null;
        Random random = new Random();
        SpecialVote specialVote = null;
        specialVote = getRandomSpecialVote(random);

        if (ID >= 0 && ID < 8000) {
            user = new AverageUser(specialVote);
            n_average_users++;
            user.add_ID(ID);
            user.set_username(username);
        } else if (ID >= 8001 && ID <= 10000) {
            user = new FilmLover(specialVote);
            n_film_lovers++;
            user.add_ID(ID);
            user.set_username(username);
        } else if (ID > 10001 && ID <= 13000) {
            if (ID <= 11000){
                user = new GraphicsCritic(specialVote);
            } else if (ID > 11001 && ID <= 12000) {
                user = new SoundCritic(specialVote);
            } else if (ID > 12001 && ID <= 13000){
                user = new ActingCritic(specialVote);
            }
            n_film_critics++;
            user.add_ID(ID);
            user.set_username(username);
        } else {
            return;
        }


        AverageUser[] temp = new AverageUser[average_user.length + 1];
        System.arraycopy(average_user, 0, temp, 0, average_user.length);
        temp[temp.length - 1] = user;
        average_user = temp;

    }

    private SpecialVote getRandomSpecialVote(Random random) {
        int choice = random.nextInt(3); // Generate a random number between 0 and 2
        switch (choice) {
            case 0:
                return new GoldenSpecialVote();
            case 1:
                return new SilverSpecialVote();
            case 2:
                return new BronzeSpecialVote();
            default:
                return null;
        }
    }

    public void vote_as_logged_in(int comedy_number, int action_number, int animated_number){
        average_user[average_user.length-1].vote_with_tickets(comedies[comedy_number-1]);
        average_user[average_user.length-1].vote_with_tickets(actions[action_number-1]);
        average_user[average_user.length-1].vote_with_tickets(animatedFilms[animated_number-1]);

        votingObserver.update_Votes(comedies[comedy_number - 1]);
        votingObserver.update_Votes(actions[action_number - 1]);
        votingObserver.update_Votes(animatedFilms[animated_number - 1]);

    }
    public void vote_rate_as_logged_in(int comedy_number, int comedy_rate, int action_number, int action_rate, int animated_number, int animated_rate){
        ((FilmCritic) average_user[average_user.length-1]).set_individual_rate(comedy_rate);
        average_user[average_user.length-1].vote_with_tickets(comedies[comedy_number-1]);
        ((FilmCritic) average_user[average_user.length-1]).rateFilm(comedies[comedy_number-1]);

        ((FilmCritic) average_user[average_user.length-1]).set_individual_rate(action_rate);
        average_user[average_user.length-1].vote_with_tickets(actions[action_number-1]);
        ((FilmCritic) average_user[average_user.length-1]).rateFilm(actions[action_number-1]);

        ((FilmCritic) average_user[average_user.length-1]).set_individual_rate(animated_rate);
        average_user[average_user.length-1].vote_with_tickets(animatedFilms[animated_number-1]);
        ((FilmCritic) average_user[average_user.length-1]).rateFilm(animatedFilms[animated_number-1]);

        votingObserver.update_Votes(comedies[comedy_number - 1]);
        votingObserver.update_Votes(actions[action_number - 1]);
        votingObserver.update_Votes(animatedFilms[animated_number - 1]);

    }

    public void add(String title, String category){
        admin.add_new_Film(title, category, comedies,actions,animatedFilms);
    }

    public void add_S(String filmTitle, String category) {
        Film[] films = null;
        String additional_title = null;
        if (category.equalsIgnoreCase("comedy")) {
            films = comedies;
            additional_title = " (Comedy)";
        } else if (category.equalsIgnoreCase("action")) {
            films = actions;
            additional_title = " (Action)";
        } else if (category.equalsIgnoreCase("animated")) {
            films = animatedFilms;
            additional_title = " (Animated film)";
        }

        if (films != null) {
            String title = filmTitle + additional_title;
            for (Film film : films) {
                if (film != null && film.get_title().equalsIgnoreCase(title)) {
                    if(!film.has_Star()){
                        admin.add_Star_To_Film(new Star("Bronze"), film);
                    }
                    else{
                        if(film.get_star().get_type().equals("Bronze")){
                            admin.add_Star_To_Film(new Star("Silver"), film);
                        }
                        else if(film.get_star().get_type().equals("Silver")){
                            admin.add_Star_To_Film(new Star("Golden"), film);
                        }
                        else if(film.get_star().get_type().equals("Golden")){
                            admin.add_Star_To_Film(new Star("Golden"), film);
                        }
                    }
                    //admin.add_Star_To_Film(new Star(), film);
                    return;
                }
            }
        }
    }




    public int Error(String i){
        int ret = 0;
        try{
            if(i.equals("1")){
                ret =1;
                throw new Error(0);
            }
            else if(!i.equals(admin.get_Password())){
                ret = 1;
                throw new Error(1);
            }
        }
        catch (Error e){
            e.show_Allert();
        }
        return ret;
    }

}

