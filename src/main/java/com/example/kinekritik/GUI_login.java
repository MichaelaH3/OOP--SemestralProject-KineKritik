package com.example.kinekritik;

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
 * Trieda GUI_login predstavuje pohľad pre prihlásenie
 */
public class GUI_login {
    /**
     * atribút stagu pre zobrazenie pohľadu
     */
    private Stage stage = new Stage();
    /**
     * atribút panelu
     */
    private BorderPane pane = new BorderPane();
    /**
     * atribút nadpisu
     */
    private Label title = new Label("LOGIN AS:");
    /**
     * atribút tlačidla pre prihlásenie ako admin
     */
    private Button adminButton = new Button("Admin");
    /**
     * atribút tlačidla pre prihlásenie ako užívateľ
     */
    private Button userButton = new Button("User");

    /**
     * Konštruktor triedy GUI_login, inicializuje pohľad pre prihlásenie
     */
    public GUI_login() {
        stage.setTitle("Login");

        pane.setMinSize(300, 200);
        pane.setPadding(new Insets(20));
        pane.setStyle("-fx-background-color:#cdc9c9 ;");

        title.setStyle("-fx-font: normal bold 20px 'Garamond'; -fx-text-fill: #424141; ");
        BorderPane.setAlignment(title, Pos.CENTER);

        adminButton.setStyle("-fx-font: normal bold 20px 'Garamond'; -fx-text-fill: white; -fx-background-color: #424141; -fx-background-radius: 8;");

        userButton.setStyle("-fx-font: normal bold 20px 'Garamond'; -fx-text-fill: white; -fx-background-color: #424141; -fx-background-radius: 8;");

        VBox buttonsBox = new VBox(20);
        buttonsBox.setAlignment(Pos.CENTER);
        buttonsBox.getChildren().addAll(adminButton, userButton);

        pane.setTop(title);
        pane.setCenter(buttonsBox);

        Scene scene = new Scene(pane, 400,300);
        stage.setScene(scene);

    }

    /**
     * metóda pre pridanie poslúchača udalostí tlačidiel
     * @param handler
     */
    public void addButtonListener(EventHandler<ActionEvent> handler){
        adminButton.setOnAction(handler);
        userButton.setOnAction(handler);
    }

    /**
     * metóda (getter) pre získanie referencie na tlačidlo pre prihlásenie ako admin
     * @return referencia na tlačidlo pre prihlásenie ako admin
     */
    public Button get_admin_log_button() {
        return adminButton;
    }

    /**
     * metóda (getter) pre získanie referencie na tlačidlo pre prihlásenie ako užívateľ
     * @return referencia na tlačidlo pre prihlásenie ako užívateľ
     */
    public Button get_user_log_button() {
        return userButton;
    }

    /**
     * metóda pre zobrazenie pohľadu pre prihlásenie
     */
    public void show() {
        stage.show();
    }

    /**
     * metóda pre zatvorenie pohľadu pre prihlásenie
     */
    public void close() {
        stage.close();
    }
}
