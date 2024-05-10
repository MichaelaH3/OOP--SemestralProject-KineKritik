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

/**
 * Trieda GUI_login_user predstavuje pohľad pre prihlásenie ako používateľ
 */
public class GUI_login_user {
    /**
     * atribút stagu pre zobrazenie pohľadu
     */
    private Stage stage = new Stage();
    /**
     * atribút panelu
     */
    private BorderPane pane = new BorderPane();
    /**
     * atritút ID používateľa
     */
    private Label id = new Label("ID:");
    /**
     * atritút textového poľa pre ID používateľa
     */
    private TextField ID = new TextField();
    /**
     * atribút užívateľského mena používateľa
     */
    private Label username = new Label("Username:");
    /**
     * atritút textového poľa pre užívateľské meno používateľa
     */
    private TextField USERNAME = new TextField();
    /**
     * atribút tlačidla pre prihlásenie používateľa
     */
    private Button login = new Button("Log-in");

    /**
     * Konštruktor triedy GUI_login_user, inicializuje pohľad pre prihlásenie používateľa
     */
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


        Scene scene = new Scene(pane, 400,300);
        stage.setScene(scene);
    }

    /**
     * metóda (getter) pre získanie referencie na tlačidlo pre prihlásenie používateľa
     * @return referencia na tlačidlo pre prihlásenie používateľa
     */
    public Button get_user_log_in() {
        return login;
    }

    /**
     * metóda (getter), ktorá vráti ID používateľa
     * @return ID
     */
    public String getID() {return ID.getText();}

    /**
     * metóda (getter), ktorá vráti používateľské meno používateľa
     * @return používateľské meno
     */
    public String getUSERNAME(){
        return USERNAME.getText();
    }

    /**
     * metóda pre pridanie poslúchača udalostí tlačidiel
     * @param handler
     */
    public void addButtonListener(EventHandler<ActionEvent> handler){
        login.setOnAction(handler);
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

    /**
     * metóda pre vyčistenie textových polí v pohľade používateľa
     */
    public void clear(){
        ID.clear();
        USERNAME.clear();
    }
}
