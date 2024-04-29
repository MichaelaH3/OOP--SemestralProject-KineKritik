package com.example.kinekritik;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Gui_1 {
    private BorderPane pane = new BorderPane();
    private Label title = new Label("KINEKRITIK");
    private Label about = new Label("Film voting system");
    private Button login = new Button("START");

    //public Gui_1() {}

    public Gui_1() {
        //first_window.setTitle("KineKritik");


        //BorderPane pane = new BorderPane();
        pane.setMinSize(500, 500);
        pane.setPadding(new Insets(80, 20, 20, 20));
        pane.setStyle("-fx-background-color: #cdc9c9;");

        // Welcome label v hornom strede
        /*pane.setTop(title);
        title.setStyle("-fx-font: normal bold 50px 'Garamond'; -fx-text-fill: #424141; ");
        BorderPane.setAlignment(title, Pos.CENTER);*/

        VBox titleBox = new VBox(10); // 10px odstup medzi tlačidlami
        titleBox.setAlignment(Pos.CENTER); // zarovnanie tlačidiel na stred
        titleBox.getChildren().addAll(title, about);
        pane.setTop(titleBox);
        title.setStyle("-fx-font: normal bold 70px 'Garamond'; -fx-text-fill: #424141; ");
        about.setStyle("-fx-font: normal 30px 'Garamond'; -fx-text-fill: #424141; ");


        VBox loginBox = new VBox(10); // 10px odstup medzi tlačidlami
        loginBox.setAlignment(Pos.CENTER); // zarovnanie tlačidiel na stred
        loginBox.getChildren().addAll(login);
        pane.setCenter(loginBox);
        login.setStyle("-fx-font: normal bold 20px 'Garamond'; -fx-text-fill: white; -fx-background-color: #424141; -fx-background-radius: 8;-fx-padding: 7px 17px ");

       /* this.login.setOnAction(e->{
            //vote.create_lists();
            GUI_login gui_login = new GUI_login();
            gui_login.show();
            first_window.close();
        });*/

        /*Scene scene = new Scene(pane, 800, 500);
        first_window.setScene(scene);
        first_window.show();*/
    }

    public BorderPane getpane (){
        return pane;
    }

    public void addButtonListener(EventHandler<ActionEvent> handler){
        login.setOnAction(handler);
    }

    public Button getLoginButton() {
        return login;
    }




    // public static void main(String[] args){launch(args);}
}