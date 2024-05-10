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


/**
 * Gui_1 trieda predstavuje úvodný pohľad aplikácie KineKritik
 */
public class Gui_1 {
    /**
     * atribút panelu
     */
    private BorderPane pane = new BorderPane();

    /***
     * atribút nadpisu
     */
    private Label title = new Label("KINEKRITIK");

    /**
     * atribút popisu
     */
    private Label about = new Label("Film voting system");

    /**
     * atribút login tlačidla pre spustenie
     */
    private Button login = new Button("START");


    /**
     * konštruktor triedy Gui_1, inicializuje úvodný pohľad aplikácie
     */
    public Gui_1() {
        pane.setMinSize(500, 500);
        pane.setPadding(new Insets(80, 20, 20, 20));
        pane.setStyle("-fx-background-color: #cdc9c9;");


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

    }

    /**
     * metóda (getter) na vracia hlavný panel pohľadu
     * @return - panel
     */
    public BorderPane getpane (){
        return pane;
    }

    /**
     * metóda pre pridanie poslúchača udalostí tlačidla prihlásenia
     * @param handler
     */
    public void addButtonListener(EventHandler<ActionEvent> handler){
        login.setOnAction(handler);
    }

    /**
     * metóda (getter) vracia referenciu na tlačidlo prihlásenia
     * @return tlačidlo prihlásenia
     */
    public Button getLoginButton() {
        return login;
    }

}