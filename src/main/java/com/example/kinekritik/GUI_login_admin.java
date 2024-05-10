package com.example.kinekritik;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


/**
 * Trieda GUI_login_admin predstavuje pohľad pre prihlásenie ako administrátor
 */
public class GUI_login_admin {
    /**
     * atribút stagu pre zobrazenie pohľadu
     */
    private Stage stage = new Stage();

    /**
     * atribút panelu
     */
    private BorderPane pane = new BorderPane();
    /**
     * atribút ID admina
     */
    private Label ID = new Label("ID:");
    /**
     * atribút textového poľa pre ID admina
     */
    TextField id = new TextField();
    /**
     * atribút hesla admina
     */
    private Label PASSWORD = new Label("Password:");
    /**
     * atribút textového poľa pre heslo admina
     */
    PasswordField password = new PasswordField();
    /**
     * atribút tlačidla pre prihlásenie admina
     */
    private Button login = new Button("Log-in");


    /**
     * konštruktor triedy GUI_login_admin, inicializuje pohľad pre prihlásenie administrátora
     */
    public GUI_login_admin() {
        stage.setTitle("Log-in user");

        //BorderPane pane = new BorderPane();
        pane.setMinSize(300, 200);
        pane.setPadding(new Insets(50));
        pane.setStyle("-fx-background-color:#cdc9c9 ;");

        ID.setStyle("-fx-font: normal bold 20px 'Garamond'; -fx-text-fill: #424141; ");

        PASSWORD.setStyle("-fx-font: normal bold 20px 'Garamond'; -fx-text-fill: #424141; ");

        login.setStyle("-fx-font: normal bold 18px 'Garamond'; -fx-text-fill: white; -fx-background-color: #424141; -fx-background-radius: 8;");

        VBox labels = new VBox(10);
        labels.setAlignment(Pos.CENTER_LEFT);
        labels.getChildren().addAll(ID, PASSWORD);

        VBox textfields = new VBox(10);
        textfields.setAlignment(Pos.CENTER_RIGHT);
        textfields.getChildren().addAll(id, password);


        HBox all = new HBox(30);
        all.setAlignment(Pos.TOP_CENTER);
        all.getChildren().addAll(labels, textfields);

        pane.setTop(all);
        pane.setCenter(login);

        Scene scene = new Scene(pane, 400, 300);
        stage.setScene(scene);
    }

    /**
     * metóda (getter) pre získanie referencie na tlačidlo pre prihlásenie admina
     * @return  referencia na tlačidlo pre prihlásenie admina
     */
    public Button get_admin_log_in() {
        return login;
    }

    /**
     * metóda (getter), ktorá vráti ID admina
     * @return ID
     */
    public String getID() {return id.getText();}

    /**
     * metóda (getter) ktorá vráti heslo admina
     * @return heslo
     */
    public String getPASSWORD(){
        return password.getText();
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
     * metóda pre vyčistenie textových polí v pohľade admina
     */
    public void clear(){
        id.clear();
        password.clear();
    }
}
