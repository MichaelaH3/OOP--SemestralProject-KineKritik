package com.example.kinekritik;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;

public class GUI_User {
    private Stage stage = new Stage();
    private BorderPane pane = new BorderPane();
    private Label main_title = new Label("VOTE");
    private TextFlow vote_title = new TextFlow();
    private Label Action = new Label("Action: ");
    private TextField ACTION = new TextField();
    private Label Comedy = new Label("Comedy: ");
    private TextField COMEDY = new TextField();
    private Label Animated = new Label("Animated Film: ");
    private Label List = new Label("List of films in all categories");
    private TextField ANIMATED = new TextField();
    private Label results = new Label("Results by now");
    private Button send_vote = new Button("Send vote");
    private Button logout = new Button("Log out");


    public GUI_User(){
        stage.setTitle("Vote");

        //BorderPane pane = new BorderPane();
        pane.setMinSize(300, 200);
        pane.setPadding(new Insets(20));
        pane.setStyle("-fx-background-color:#cdc9c9 ;");

        main_title.setStyle("-fx-font: normal bold 50px 'Garamond'; -fx-text-fill: #424141; ");
        BorderPane.setAlignment(main_title, Pos.TOP_CENTER);

        vote_title.setStyle("-fx-font: normal bold 17px 'Garamond'; -fx-text-fill: #424141; ");
        String votetitle = "Write the number of Film you liked the most";
        Text vote_txt = new Text(votetitle);
        vote_title.getChildren().add(vote_txt);


        Action.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: #424141; ");

        Comedy.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: #424141; ");

        Animated.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: #424141; ");

        List.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: #424141; ");

        results.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: #424141; ");

        send_vote.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: white; -fx-background-color: #424141; -fx-background-radius: 8;");

        logout.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: white; -fx-background-color: #424141; -fx-background-radius: 8;");

        ScrollPane lists_scroll = new ScrollPane();
        //private ScrollPane result_scroll = new ScrollPane();
        lists_scroll.setPrefHeight(500);
        lists_scroll.setPrefWidth(200);


        ScrollPane results_scroll = new ScrollPane();
        //private ScrollPane result_scroll = new ScrollPane();
        results_scroll.setPrefHeight(500);
        results_scroll.setPrefWidth(200);



        VBox voting_labelsBox = new VBox(10);
        voting_labelsBox.setAlignment(Pos.CENTER_LEFT);
        voting_labelsBox.getChildren().addAll(Animated, Comedy, Action);

        VBox voting_fieldsBox = new VBox(10);
        voting_fieldsBox.setAlignment(Pos.CENTER_RIGHT);
        voting_fieldsBox.getChildren().addAll(ANIMATED, COMEDY, ACTION);

        HBox voting = new HBox(10);
        voting.setAlignment(Pos.TOP_CENTER);
        voting.getChildren().addAll(voting_labelsBox, voting_fieldsBox);

        VBox middle_part = new VBox(20);
        middle_part.setAlignment(Pos.CENTER);
        middle_part.getChildren().addAll(vote_title, voting, send_vote);
        pane.setCenter(middle_part);

        VBox left_part = new VBox(20);
        left_part.setAlignment(Pos.CENTER);
        left_part.getChildren().addAll(List,lists_scroll);
        pane.setLeft(left_part);

        VBox right_part = new VBox(20);
        right_part.setAlignment(Pos.CENTER);
        right_part.getChildren().addAll(results,results_scroll);
        pane.setRight(right_part);

        HBox all = new HBox(20);
        //all.setAlignment(Pos.CENTER);
        all.getChildren().addAll(left_part, middle_part, right_part);


        pane.setBottom(logout);
        BorderPane.setAlignment(logout, Pos.CENTER);

        pane.setCenter(all);
        pane.setTop(main_title);

        Scene scene = new Scene(pane, 800,500);
        stage.setScene(scene);
    }

    public Button get_user_log_out() {
        return logout;
    }

    public void addButtonListener(EventHandler<ActionEvent> handler){
        send_vote.setOnAction(handler);
        logout.setOnAction(handler);
    }

    public void show() {
        stage.show();
    }

    public void close() {
        stage.close();
    }
}
