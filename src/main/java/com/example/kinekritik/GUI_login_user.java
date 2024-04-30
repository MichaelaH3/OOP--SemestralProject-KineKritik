package com.example.kinekritik;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class GUI_login_user {
    private Stage stage = new Stage();
    private BorderPane pane = new BorderPane();
    private Label id = new Label("ID:");
    private TextField ID = new TextField();
    private Label username = new Label("Username:");
    private TextField USERNAME = new TextField();
    private Button login = new Button("Log-in");




    public GUI_login_user(){
        stage.setTitle("Log-in user");

        //BorderPane pane = new BorderPane();
        pane.setMinSize(300, 200);
        pane.setPadding(new Insets(50));
        pane.setStyle("-fx-background-color:#cdc9c9 ;");

        id.setStyle("-fx-font: normal bold 20px 'Garamond'; -fx-text-fill: #424141; ");

        username.setStyle("-fx-font: normal bold 20px 'Garamond'; -fx-text-fill: #424141; ");


        login.setStyle("-fx-font: normal bold 18px 'Garamond'; -fx-text-fill: white; -fx-background-color: #424141; -fx-background-radius: 8;");


        VBox labels = new VBox(10);
        labels.setAlignment(Pos.CENTER_LEFT);
        labels.getChildren().addAll(id, username);

        VBox textfields = new VBox(10);
        textfields.setAlignment(Pos.CENTER_RIGHT);
        textfields.getChildren().addAll(ID, USERNAME);


        HBox all = new HBox(30);
        all.setAlignment(Pos.TOP_CENTER);
        all.getChildren().addAll(labels, textfields);


        pane.setTop(all);
        pane.setCenter(login);

        /*login.setOnAction(e ->{
            if(Integer.parseInt(ID.getText()) > 10000){
                GUI_Critic gui_critic = new GUI_Critic();
                gui_critic.show();
            }else{
                GUI_User gui_user = new GUI_User();
                gui_user.show();
            }

            this.close();
        });*/

        Scene scene = new Scene(pane, 400,300);
        stage.setScene(scene);
    }

    public Button get_user_log_in() {
        return login;
    }
    public String getID() {return ID.getText();}
    public String getUSERNAME(){
        return USERNAME.getText();
    }
    public void addButtonListener(EventHandler<ActionEvent> handler){
        login.setOnAction(handler);
    }

    public void show() {
        stage.show();
    }

    public void close() {
        stage.close();
    }
    public void clear(){
        ID.clear();
        USERNAME.clear();
    }
}
