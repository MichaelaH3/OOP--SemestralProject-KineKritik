package MVC_set;

import VOTING.KineKritik;
import com.example.kinekritik.*;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.stage.Stage;


public class Controller implements EventHandler<ActionEvent> {
    private KineKritik model;
    private Gui_1 view_1;
    private GUI_login view_login;
    private GUI_login_admin view_login_admin;
    private GUI_login_user view_login_user;
    private GUI_User view_user;
    private GUI_Critic view_critic;

    public Controller(KineKritik model, Gui_1 view_1, GUI_login view_login, GUI_login_admin view_login_admin, GUI_login_user view_login_user, GUI_User view_user,GUI_Critic view_critic){
        this.model = model;
        this.view_1 = view_1;
        this.view_login = view_login;
        this.view_login_admin = view_login_admin;
        this.view_login_user = view_login_user;
        this.view_user = view_user;
        this.view_critic = view_critic;
    }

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
            view_user.show();
            view_login_user.close();
        }
        else if(event.getSource() == view_user.get_user_log_out()){
            Stage view_1_stage = (Stage)view_1.getpane().getScene().getWindow();
            view_1_stage.show();
            view_user.close();
        }
    }
}
