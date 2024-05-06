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

public class GUI_login_admin {
    private Stage stage = new Stage();
    private BorderPane pane = new BorderPane();

    private Label ID = new Label("ID:");
    TextField id = new TextField();

    private Label PASSWORD = new Label("Password:");
    PasswordField password = new PasswordField();

    private Button login = new Button("Log-in");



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
    public Button get_admin_log_in() {
        return login;
    }
    public String getID() {return id.getText();}
    public String getPASSWORD(){
        return password.getText();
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
        id.clear();
        password.clear();
    }
}
