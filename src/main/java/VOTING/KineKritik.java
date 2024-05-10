package VOTING;

import CATEGORY.*;
import CHARACTERS.*;
import OTHER.Error;
import OTHER.Serialisation;
import OTHER.Voting_Results_Observer;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Random;

/**
 * Trieda predstavuje main resp. model aplikácie
 */
public class KineKritik implements Serializable {

    /**
     * pole používateľov
     */
   transient private AverageUser[] average_user;

    /**
     * pole komédií
     */
    transient private Comedy[] comedies;

    /**
     * pole akčných filmov
     */
    transient private Action[] actions;

    /**
     * pole animovaných filmov
     */
    transient private AnimatedFilm[] animatedFilms;

    /**
     * atribút admina
     */
    transient private Admin admin;

    /**
     * atribút počtu bežných používateľov
     */
    transient private int n_average_users;
    /**
     * atribút počtu filmových nadšencov
     */
    transient private int n_film_lovers;
    /**
     * atribút počtu filmových kritikov
     */
    transient private int n_film_critics;
    /**
     * atribút počtu komédií
     */
    transient private int n_comedies;
    /**
     * atribút počtu akčných filmov
     */
    transient private int n_actions;
    /**
     * atribút počtu animovaných filmov
     */
    transient private int n_animated;

    /**
     * observer pre víťaza
     */
    transient private Voting_Results_Observer<Film> votingObserver;

    /**
     * pole novopridaných komédií
     */
    private Comedy[] comedies_S;
    /**
     * pole novopridaných akčných filmov
     */
    private Action[] actions_S;
    /**
     * pole novopridaných animovaných filmov
     */
    private AnimatedFilm[] animatedFilms_S;

    /**
     * atribút počtu novopridaných komédií
     */
    private int n_comedies_S;
    /**
     * atribút počtu novopridaných akčných filmov
     */
    private int n_actions_S;
    /**
     * atribút počtu novopridaných animovaných filmov
     */
    private int n_animated_S;



    /**
     * konštruktor pre triedu KineKritik, ktorý inicializuje observera pre víťaza
     */
    public KineKritik() {
        votingObserver = new Voting_Results_Observer<>();
    }

    /**
     * metóda (setter) nastaví počet používateľov
     * @param n_average_users - bežní
     * @param n_film_lovers - nadšenci
     * @param n_film_critics - kritici
     */
    public void set_n_users(int n_average_users, int n_film_lovers, int n_film_critics){
        this.n_average_users = n_average_users;
        this.n_film_lovers = n_film_lovers;
        this.n_film_critics = n_film_critics;
    }

    /**
     * metóda (setter) nastaví počet filmov jednotlivých kategórií
     * @param n_comedies - komédie
     * @param n_actions - akčné
     * @param n_animated - animované
     */
    public void set_n_films(int n_comedies, int n_actions, int n_animated){
        this.n_comedies = n_comedies;
        this.n_actions = n_actions;
        this.n_animated = n_animated;
    }

    /**
     * metóda (setter) nastaví pole komédií
     * @param comedies - pole komédií
     */
    public void setComedies(Comedy[] comedies) {
        this.comedies = comedies;
        n_comedies++;
    }

    /**
     * metóda (setter) nastaví pole akčných filmov
     * @param actions - pole akčných filmov
     */
    public void setActions(Action[] actions) {
        this.actions = actions;
        n_actions++;
    }

    /**
     * metóda (setter) nastaví pole animovaných filmov
     * @param animatedFilms - pole animovaných filmov
     */
    public void setAnimatedFilms(AnimatedFilm[] animatedFilms) {
        this.animatedFilms = animatedFilms;
        n_animated++;
    }

    /**
     * metóda (setter) nastaví pole novopridaných komédií
     * @param comedies_S - pole novopridaných komédií
     */
    public void setComedies_S(Comedy[] comedies_S) {
        this.comedies_S = comedies_S;
        n_comedies_S++;
    }

    /**
     * metóda (setter) nastaví pole novopridaných akčných filmov
     * @param actions_S - pole novopridaných akčných filmov
     */
    public void setActions_S(Action[] actions_S) {
        this.actions_S = actions_S;
        n_actions_S++;
    }

    /**
     * metóda (setter) nastaví pole novopridaných animovaných filmov
     * @param animatedFilms_S - pole novopridaných animovaných filmov
     */
    public void setAnimatedFilms_S(AnimatedFilm[] animatedFilms_S) {
        this.animatedFilms_S = animatedFilms_S;
        n_animated_S++;
    }

    /**
     * metóda (getter) vráti počet novopridaných komédií
     * @return počet novopridaných komédií
     */
    public int get_n_comedies_S(){return n_comedies_S;}

    /**
     * metóda (getter) vráti počet novopridaných akčných filmov
     * @return počet novopridaných akčných filmov
     */
    public int get_n_actions_S(){return n_actions_S;}

    /**
     * metóda (getter) vráti počet novopridaných animovaných filmov
     * @return počet novopridaných animovaných filmov
     */
    public int get_n_animated_S(){return n_animated_S;}

    /**
     * metóda (getter) vráti pole novopridaných komédií
     * @return pole novopridaných komédií
     */
    public Comedy[] get_Comedies_S() {
        return comedies_S;
    }

    /**
     * metóda (getter) vráti pole novopridaných akčných filmov
     * @return pole novopridaných akčných filmov
     */
    public Action[] get_Actions_S() {
        return actions_S;
    }

    /**
     * metóda (getter) vráti pole novopridaných animovaných filmov
     * @return  pole novopridaných animovaných filmov
     */
    public AnimatedFilm[] get_AnimatedFilms_S() {
        return animatedFilms_S;
    }

    /**
     * metóda (getter) vráti počet bežných používateľov
     * @return počet bežných používateľov
     */
    public int get_N_average_users(){
        return n_average_users;
    }

    /**
     * metóda (getter) vráti počet filmových nadšencov
     * @return počet filmových nadšencov
     */
    public int get_N_film_lovers(){
        return n_film_lovers;
    }

    /**
     * metóda (getter) vráti počet filmových kritikov
     * @return počet filmových kritikov
     */
    public int get_N_film_critics(){
        return n_film_critics;
    }

    /**
     * metóda (getter) vráti počet komédií
     * @return počet komédií
     */
    public int get_n_comedies(){
        return n_comedies;
    }

    /**
     * metóda (getter) vráti počet akčných filmov
     * @return počet akčných filmov
     */
    public int get_n_actions(){
        return n_actions;
    }

    /**
     * metóda (getter) vráti počet animovaných filmov
     * @return počet animovaných filmov
     */
    public int get_n_animated(){
        return n_animated;
    }

    /**
     * atribút pre náhodné generovanie
     */
    Random random = new Random();

    /**
     * metóda vytvára prvotných používateľov po spustení systému a umožní nastavenie setupu
     * @param n_average_users - počet bežných používateľov
     * @param n_film_lovers - počet filmových nadšencov
     * @param n_film_critics - počet filmových kritikov
     * @param gameSetup - nastavenie systému
     */
    public void create_users(int n_average_users, int n_film_lovers, int n_film_critics, First_game gameSetup) {
        int sum = n_average_users + n_film_lovers + n_film_critics;
        average_user = new AverageUser[sum];
        admin = new Admin(this);
        gameSetup.setup(average_user, n_average_users, n_film_lovers, n_film_critics, sum);
    }

    /**
     * metóda vytvára prvotné zoznamy filmov všetkých kategórií, aj s pridaním konkrétnych filmov do zoznamov
     */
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


    /**
     * metóda zabezpečuje prvotné hlasovanie náhodne vytvorených používateľov za náhodne vybrané filmy vo všetkých kategóriách
     * @param n_average_users - počet bežných používateľov
     * @param n_film_lovers - počet filmových nadšencov
     * @param n_film_critics - počet filmových kritikov
     */
    public void first_random_voting(int n_average_users, int n_film_lovers, int n_film_critics){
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

    /**
     * metóda zabezpečí výpis zoznamu komédií po hlasovaní, teda už aj s priebežným počtom hlasov a stavom hodnotenia pre každý film
     * @param n_comedies - počet komédií
     * @return výpis zoznamu komédií podľa opisu
     */
    public String print_after_voting_comedies(int n_comedies) {
        String output = "";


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

    /**
     * metóda zabezpečí výpis zoznamu akčných filmov po hlasovaní, teda už aj s priebežným počtom hlasov a stavom hodnotenia pre každý film
     * @param n_actions - počet akčných filmov
     * @return výpis zoznamu akčných filmov podľa opisu
     */
    public String print_after_voting_actions(int n_actions) {
        String output = "";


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

    /**
     * metóda zabezpečí výpis zoznamu animovaných filmov po hlasovaní, teda už aj s priebežným počtom hlasov a stavom hodnotenia pre každý film
     * @param n_animated - počet animovaných filmov
     * @return výpis zoznamu akčných filmov podľa opisu
     */
    public String print_after_voting_animated(int n_animated) {
        String output = "";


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

    /**
     * metóda, zistí a vypíše výsledky hlasovania v každej kategórii, teda pre každú kategóriu vypíše film s najvyšším počtom hlasov
     * metóda tiež volá observera, ktorý má informáciu o celkovom víťazovi
     * @param n_comedies - počet komédií
     * @param n_actions - počet akčných filmov
     * @param n_animated - počet animovaných filmov
     * @return výpis víťaza v každej kategórii + celkového víťaza pomocou observera
     */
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

        output += votingObserver.display_Winner();
        return output;
    }



    /**
     * metóda prechádza zoznamom používateľov a umožňuje ich výpis doplnený používateľským menom, typom používateľa a typom špeciálneho hlasu používateľa
     * @param n_average_users - počet bežných používateľov
     * @param n_film_lovers - počet filmových nadšencov
     * @param n_film_critics - počet filmových kritikov
     * @return výpis všetkých používateľov
     */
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




    /**
     * metóda prechádza zoznamom komédií a umožňuje ich výpis doplnený informáciou o hviezde filmu, ak bol ňou film ocenený
     * @return výpis komédií
     */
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

    /**
     * metóda prechádza zoznamom akčných filmov a umožňuje ich výpis doplnený informáciou o hviezde filmu, ak bol ňou film ocenený
     * @return výpis akčných filmov
     */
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

    /**
     * metóda prechádza zoznamom animovaných filmov a umožňuje ich výpis doplnený informáciou o hviezde filmu, ak bol ňou film ocenený
     * @return výpis animovaných filmov
     */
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


    /**
     * metóda umožňuje pridanie nového používateľa do zoznamu používateľov so zadaným ID a používateľským menom
     * @param ID - ID prihláseného používateľa
     * @param username - používateľské meno prihláseného používateľa
     */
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

    /**
     * metóda generuje náhodný objekt specialvote, ktorý je potom priradený novoprihlásenému používateľovi
     * @param random - objekt na generovanie náhodných čísel
     * @return - náhodne vygenerovaný objekt specialvote
     */
    private SpecialVote getRandomSpecialVote(Random random) {
        int choice = random.nextInt(3);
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


    /**
     * metóda umožňuje prihlásenému používateľovi hlasovať za film v každej kategórii a zároveň informuje observera aby  aktualizoval hlasy v jednotlivých kategóriách filmov
     * @param comedy_number - číslo komédie, ktorej posiela hlas
     * @param action_number - číslo akčného filmu, ktorému posiela hlas
     * @param animated_number - číslo animovaného filmu, ktorému posiela hlas
     */
    public void vote_as_logged_in(int comedy_number, int action_number, int animated_number){
        average_user[average_user.length-1].vote_with_tickets(comedies[comedy_number-1]);
        average_user[average_user.length-1].vote_with_tickets(actions[action_number-1]);
        average_user[average_user.length-1].vote_with_tickets(animatedFilms[animated_number-1]);

        votingObserver.update_Votes(comedies[comedy_number - 1]);
        votingObserver.update_Votes(actions[action_number - 1]);
        votingObserver.update_Votes(animatedFilms[animated_number - 1]);

    }


    /**
     * metóda umožňuje prihlásenému používateľovi typu filmový kritik hlasovať za film v každej kategórii a zároveň dané filmy aj hodnotiť
     * metóda tiež informuje observera aby aktualizoval hlasy v jednotlivých kategóriách filmov
     * @param comedy_number - číslo komédie, ktorej posiela hlas
     * @param comedy_rate  - hodnotenie pre komédiu
     * @param action_number - číslo akčného filmu, ktorému posiela hlas
     * @param action_rate - hodnotenie pre akčný film
     * @param animated_number - číslo animovaného filmu, ktorému posiela hlas
     * @param animated_rate - hodnotenie pre animovaný film
     */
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


    /**
     * metóda, ktorá umožňuje prostredníctvom admina pridať nový film do zoznamu podľa názvu a kategórie
     * @param title - názov filmu na pridanie
     * @param category - kategória filmu na pridanie
     */
    public void add(String title, String category){
        admin.add_new_Film(title, category, comedies,actions,animatedFilms, comedies_S, actions_S, animatedFilms_S);
    }


    /**
     * metóda ktorá umožňuje prostredníctvom admina pridať hviezdu filmu podľa názvu a kategórie
     * je možné pridať rôzny typ hviezdy pričom sa akoby hodnota hviezdy zvyšuje
     * @param film_title - názov filmu, ktorému bude pridaná hviezda
     * @param category - kategória filmu, ktorému bude pridaná hviezda
     */
    public void add_S(String film_title, String category) {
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
            String title = film_title + additional_title;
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


    /**
     * metóda na spracovanie chyby na základe zadaného reťazca
     * @param i reťazec, na základe ktorého sa vyhodnocuje chyba
     * @return hodnota, ktorá indikuje typ chyby
     */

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

    /**
     * metóda pre ukladanie aktuálneho stavu triedy KineKritik do súboru pomocou triedy Serialisation
     */
    public void saving(){
        Serialisation serialisation = new Serialisation();
        serialisation.save(this);

    }

    /**
     * metóda pre načítanie uloženého stavu triedy KineKritik zo súboru pomocou triedy Serialisation
     */
    public void loading(){
        Serialisation serialisation = new Serialisation();
        KineKritik saved = serialisation.load();



        if(saved.comedies_S != null){
            Comedy[] temp_c = new Comedy[n_comedies + saved.get_n_comedies_S()];
            System.arraycopy(comedies, 0,temp_c,0,n_comedies);
            for(int i =0; i<saved.get_n_comedies_S(); i++) {
                temp_c[n_comedies + i] = saved.get_Comedies_S()[i];
            }
            comedies= temp_c;
        }

        if(saved.actions_S != null){
            Action[] temp_c = new Action[n_actions + saved.get_n_actions_S()];
            System.arraycopy(actions, 0,temp_c,0,n_actions);
            for(int i =0; i<saved.get_n_actions_S(); i++) {
                temp_c[n_actions + i] = saved.get_Actions_S()[i];
            }
            actions= temp_c;
        }

        if(saved.animatedFilms_S != null){
            AnimatedFilm[] temp_c = new AnimatedFilm[n_animated + saved.get_n_animated_S()];
            System.arraycopy(animatedFilms, 0,temp_c,0,n_animated);
            for(int i =0; i<saved.get_n_animated_S(); i++) {
                temp_c[n_animated + i] = saved.get_AnimatedFilms_S()[i];
            }
            animatedFilms= temp_c;
        }



        this.n_comedies += saved.get_n_comedies_S();
        this.n_actions += saved.get_n_actions_S();
        this.n_animated += saved.get_n_animated_S();
    }

}

