package MVC_set;

import CHARACTERS.Admin;
import VOTING.KineKritik;
import com.example.kinekritik.*;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.stage.Stage;

/**
 * Trieda controller riadi interakciu medzi modelom a view aplikácie
 */
public class Controller implements EventHandler<ActionEvent> {

    /**
     * atribút modelu aplikácie
     */
    private KineKritik model;

    /**
     * atribút admina aplikácie
     */
    private Admin admin;


    /**
     * atribút pre view úvodnej strany
     */

    private Gui_1 view_1;
    /**
     * atribút pre view prihlásenia
     */
    private GUI_login view_login;
    /**
     * atribút pre view prihlásenia admina
     */
    private GUI_login_admin view_login_admin;
    /**
     * atribút pre view prihlásenia používateľa
     */
    private GUI_login_user view_login_user;
    /**
     * atribút pre view používateľa
     */
    private GUI_User view_user;
    /**
     * atribút pre view kritika
     */
    private GUI_Critic view_critic;
    /**
     * atribút pre view admina
     */
    private GUI_Admin view_admin;

    private GUI_graphs view_graphs;



    /**
     * konštruktor triedy controller s referenciami na objekt modelu a objekty view
     * @param model - trieda KineKritik
     * @param view_1 - pohľad 1
     * @param view_login - pohľad pre prihlásenie
     * @param view_login_admin - pohľad pre prihlásenie admina
     * @param view_login_user - pohľad pre prihlásenie používateľa
     * @param view_user - pohľad pre používateľa
     * @param view_critic - pohľad pre kritika
     * @param view_admin - pohľad pre admina
     */
    public Controller(KineKritik model, Gui_1 view_1, GUI_login view_login, GUI_login_admin view_login_admin, GUI_login_user view_login_user, GUI_User view_user,GUI_Critic view_critic, GUI_Admin view_admin, GUI_graphs view_graphs){
        this.model = model;
        this.view_1 = view_1;
        this.view_login = view_login;
        this.view_login_admin = view_login_admin;
        this.view_login_user = view_login_user;
        this.view_user = view_user;
        this.view_critic = view_critic;
        this.view_admin = view_admin;
        this.view_graphs = view_graphs;
    }

    /**
     * metóda pre spracovanie udalostí používateľských interakcií
     * @param event - udalosť
     */
    public void handle(ActionEvent event){
        if(event.getSource() == view_1.getLoginButton()){
            view_login.show();
            Stage view_1_stage = (Stage)view_1.getpane().getScene().getWindow();
            view_1_stage.close();
        }
        else if(event.getSource() == view_login.get_admin_log_button()){
            view_login_admin.show();
            view_login.close();
        }
        else if(event.getSource() == view_login.get_user_log_button()){
            view_login_user.show();
            view_login.close();

        }
        else if(event.getSource() == view_login_user.get_user_log_in()){
            int userID = Integer.parseInt(view_login_user.getID());
            String userUsername = view_login_user.getUSERNAME();

            if(userID > 10000 && userID<13001){
                view_critic.show();
            } else {
                view_user.show();
            }
            //view_user.show();
            model.addUser(userID,userUsername);
            view_login_user.close();
        }

        else if(event.getSource() == view_login_admin.get_admin_log_in()){

            int a = 0;
            if(view_login_admin.getPASSWORD().isEmpty()||view_login_admin.getID().isEmpty()){
                a = model.Error("1");
            }else if(!(view_login_admin.getPASSWORD().isEmpty() && view_login_admin.getID().isEmpty())){
                a = model.Error(view_login_admin.getPASSWORD());
            }
            if(a ==0){
                view_admin.show();
                view_login_admin.close();
            }

        }



        else if(event.getSource() == view_user.get_user_lists()){
            view_user.clear_films();
           // view_user.show_films(model.print_Comedies(model.get_n_comedies()) + model.print_Actions(model.get_n_actions()) + model.print_AnimatedFilms(model.get_n_animated()));
            //view_user.show_films(model.print_Voters(model.get_N_average_users(), model.get_N_film_lovers(), model.get_N_film_critics()));
            view_user.show_films(model.print_Comedies() + model.print_Actions() + model.print_AnimatedFilms());
        }
        else if(event.getSource() == view_user.get_user_results()){
            view_user.clear_votes();
            view_user.show_results(model.print_after_voting_comedies(model.get_n_comedies()) + model.print_after_voting_actions(model.get_n_actions()) + model.print_after_voting_animated(model.get_n_animated()));
            //view_user.show_results(model.print_Voters(model.get_N_average_users(), model.get_N_film_lovers(), model.get_N_film_critics()));
        }
        else if(event.getSource() == view_user.get_user_send()){
            model.vote_as_logged_in(Integer.parseInt(view_user.get_comedy_vote()),Integer.parseInt(view_user.get_action_vote()),Integer.parseInt(view_user.get_animated_vote()));
            view_user.get_user_send().setVisible(false);
        }
        else if(event.getSource() == view_critic.get_user_send()){
            model.vote_rate_as_logged_in(Integer.parseInt(view_critic.get_comedy_vote()),Integer.parseInt(view_critic.get_comedy_rate()),Integer.parseInt(view_critic.get_action_vote()),Integer.parseInt(view_critic.get_action_rate()),Integer.parseInt(view_critic.get_animated_vote()),Integer.parseInt(view_critic.get_animated_rate()));
            view_critic.get_user_send().setVisible(false);
        }

        else if(event.getSource() == view_critic.get_user_lists()){
            view_critic.clear_films();
            //view_critic.show_films(model.print_Comedies(model.get_n_comedies()) + model.print_Actions(model.get_n_actions()) + model.print_AnimatedFilms(model.get_n_animated()));
            //view_critic.show_films(model.print_Voters(model.get_N_average_users(), model.get_N_film_lovers(), model.get_N_film_critics()));
            view_critic.show_films(model.print_Comedies() + model.print_Actions() + model.print_AnimatedFilms());

        }

        else if(event.getSource() == view_critic.get_user_results()){
            view_critic.clear_votes();
            view_critic.show_results(model.print_after_voting_comedies(model.get_n_comedies()) + model.print_after_voting_actions(model.get_n_actions()) + model.print_after_voting_animated(model.get_n_animated()));
            //view_critic.show_results(model.print_Voters(model.get_N_average_users(), model.get_N_film_lovers(), model.get_N_film_critics()));
        }
        else if(event.getSource() == view_admin.get_user_voters()){
            view_admin.clear_users();
            view_admin.show_users(model.print_Voters(model.get_N_average_users(),model.get_N_film_lovers(),model.get_N_film_critics()));
        }
        else if(event.getSource() == view_admin.get_user_winners()){
            view_admin.clear_winners();
            view_admin.show_winners(model.results(model.get_n_comedies(),model.get_n_actions(),model.get_n_animated()));
        }
        else if(event.getSource() == view_admin.get_user_films()){
            view_admin.clear_films();
            view_admin.show_films(model.print_Comedies()+ model.print_Actions()+ model.print_AnimatedFilms());
        }
        else if(event.getSource() == view_admin.get_user_add_film()){
            model.add(view_admin.get_add_film_title(), view_admin.get_add_film_category());
            view_admin.clear_add();
        }
        else if(event.getSource() == view_admin.get_user_add_star()){
            model.add_S(view_admin.get_add_star_title(), view_admin.get_add_star_category());
            view_admin.clear_star();
        }
        else if(event.getSource() == view_admin.get_load()){
            model.loading();
        }
        else if(event.getSource() == view_admin.get_save()){
            model.saving();
        }
        else if(event.getSource() == view_admin.get_graph()){
            view_graphs.show();
        }



        else if(event.getSource() == view_user.get_user_log_out()){
            Stage view_1_stage = (Stage)view_1.getpane().getScene().getWindow();
            view_1_stage.show();
            view_user.get_user_send().setVisible(true);
            view_user.clear();
            view_login_user.clear();
            view_user.close();
        }

        else if(event.getSource() == view_critic.get_user_log_out()){
            Stage view_1_stage = (Stage)view_1.getpane().getScene().getWindow();
            view_1_stage.show();
            view_user.get_user_send().setVisible(true);
            view_critic.clear();
            view_login_user.clear();
            view_critic.close();
        }

        else if(event.getSource() == view_admin.get_user_log_out()){
            Stage view_1_stage = (Stage)view_1.getpane().getScene().getWindow();
            view_1_stage.show();
            //view_user.get_user_send().setVisible(true);
            view_admin.clear();
            view_login_admin.clear();
            view_admin.close();
        }


    }
}
