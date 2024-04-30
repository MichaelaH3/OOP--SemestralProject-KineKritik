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

public class GUI_login {
    private Stage stage = new Stage();
    private BorderPane pane = new BorderPane();
    private Label title = new Label("LOGIN AS:");
    private Button adminButton = new Button("Admin");
    private Button userButton = new Button("User");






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

        /*adminButton.setOnAction(e->{

            GUI_login_admin gui_login_admin = new GUI_login_admin();
            gui_login_admin.show();
            this.close();
        });

        userButton.setOnAction(e ->{
            GUI_login_user gui_login_user = new GUI_login_user();
            gui_login_user.show();
            this.close();
        });
*/
        Scene scene = new Scene(pane, 400,300);
        stage.setScene(scene);

    }
    public void addButtonListener(EventHandler<ActionEvent> handler){
        adminButton.setOnAction(handler);
        userButton.setOnAction(handler);
    }

    public Button get_admin_log_button() {
        return adminButton;
    }
    public Button get_user_log_button() {
        return userButton;
    }
    public void show() {
        stage.show();
    }
    public void close() {
        stage.close();
    }
}
