package MVC_set;

import VOTING.KineKritik;
import VOTING.SpecialVoteSetup;
import com.example.kinekritik.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Trieda reprezentuje hlavnú triedu aplikácie, ktorá používa model-view-controller (MVC) architektúru
 */
public class MVC extends Application {

    /**
     * metóda, ktorá spúšťa aplikáciu
     * @param args
     */
    public static void main(String[] args){launch(args);}

    /**
     * metóda pre inicializáciu a spustenie grafického rozhrania aplikácie
     * zabezpečuje inicializáciu modelu controllera, všetkých okien a pripojenie udalostí k tlačidlám
     * @param main_Stage - hlavné okno aplikácie
     */
    public void start(Stage main_Stage){
        KineKritik model = new KineKritik();
        model.set_n_films(5,5,5);
        model.set_n_users(10,10,10);
        model.create_lists();
        model.create_users(model.get_N_average_users(), model.get_N_film_lovers(), model.get_N_film_critics(), new SpecialVoteSetup());
        model.first_random_voting(10,10,10);


        Gui_1 view_1 = new Gui_1();
        GUI_login view_login = new GUI_login();
        GUI_login_admin view_login_admin = new GUI_login_admin();
        GUI_login_user view_login_user = new GUI_login_user();
        GUI_User view_user = new GUI_User();
        GUI_Critic view_critic = new GUI_Critic();
        GUI_Admin view_admin = new GUI_Admin();
        GUI_graphs view_graphs = new GUI_graphs();
        Controller controller = new Controller(model, view_1, view_login, view_login_admin, view_login_user, view_user,view_critic,view_admin, view_graphs);

        main_Stage.setTitle("KineKritik");
        main_Stage.setScene(new Scene(view_1.getpane(),800,500));
        main_Stage.show();
        view_1.addButtonListener(controller);
        view_login.addButtonListener(controller);
        view_login_admin.addButtonListener(controller);
        view_login_user.addButtonListener(controller);
        view_user.addButtonListener(controller);
        view_critic.addButtonListener(controller);
        view_admin.addButtonListener(controller);

    }

}
