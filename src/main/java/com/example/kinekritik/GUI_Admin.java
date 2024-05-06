package com.example.kinekritik;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;

public class GUI_Admin {
    private Stage stage = new Stage();
    private BorderPane pane = new BorderPane();

    private Label results = new Label("RESULTS");
    private TextArea results_scroll = new TextArea();
    private Button show_results = new Button("Show results");

    private Label users = new Label("Users");
    private TextArea users_scroll = new TextArea();
    private Button show_users = new Button("Show users");

    private Label add = new Label("Add Film");
    private Label title_add = new Label("Title:");
    private Label category_add = new Label("Category:");
    private TextField TITLE_add = new TextField();
    private TextField CATEGORY_add = new TextField();
    private Button add_film = new Button("Add");

    private Label films = new Label("Lists of films:");
    private TextArea films_scroll = new TextArea();
    private Button show_films = new Button("Show");

    /*private Label remove = new Label("Remove Film");
    private Label title_remove = new Label("Title:");
    private Label category_remove = new Label("Category:");
    private TextField TITLE_remove = new TextField();
    private TextField CATEGORY_remove = new TextField();
    private Button remove_film = new Button("Remove");
*/
    private Label add_star_to_winner = new Label("Add star to winner");
    private Label title_star = new Label("Title:");
    private Label category_star = new Label("Category:");
    private TextField TITLE_star = new TextField();
    private TextField CATEGORY_star = new TextField();
    private Button add_star = new Button("Add star");


    private Button logout = new Button("Log out");



    public GUI_Admin(){
        stage.setTitle("Admin panel");

        //BorderPane pane = new BorderPane();
        pane.setMinSize(300, 200);
        pane.setPadding(new Insets(20));
        pane.setStyle("-fx-background-color:#cdc9c9 ;");

        results.setStyle("-fx-font: normal bold 20px 'Garamond'; -fx-text-fill: #424141; ");
        show_results.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: white; -fx-background-color: #424141; -fx-background-radius: 8;");

        users.setStyle("-fx-font: normal bold 20px 'Garamond'; -fx-text-fill: #424141; ");
        show_users.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: white; -fx-background-color: #424141; -fx-background-radius: 8;");

        films.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: #424141; ");
        show_films.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: white; -fx-background-color: #424141; -fx-background-radius: 8;");

        add.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: #424141; ");
        title_add.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: #424141; ");
        category_add.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: #424141; ");
        add_film.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: white; -fx-background-color: #424141; -fx-background-radius: 8;");

        /*remove.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: #424141; ");
        title_remove.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: #424141; ");
        category_remove.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: #424141; ");
        remove_film.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: white; -fx-background-color: #424141; -fx-background-radius: 8;");
*/
        add_star_to_winner.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: #424141; ");
        title_star.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: #424141; ");
        category_star.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: #424141; ");
        add_star.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: white; -fx-background-color: #424141; -fx-background-radius: 8;");

        logout.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: white; -fx-background-color: #424141; -fx-background-radius: 8;");

        users_scroll.setPrefHeight(500);
        users_scroll.setPrefWidth(400);

        results_scroll.setPrefHeight(400);
        results_scroll.setPrefWidth(400);

        films_scroll.setPrefHeight(400);
        films_scroll.setPrefWidth(250);



        VBox add_labelsBox = new VBox(10);
        add_labelsBox.setAlignment(Pos.CENTER_LEFT);
        add_labelsBox.getChildren().addAll(title_add, category_add);

        VBox add_fieldsBox = new VBox(10);
        add_fieldsBox.setAlignment(Pos.CENTER_RIGHT);
        add_fieldsBox.getChildren().addAll(TITLE_add, CATEGORY_add);

        HBox add_box = new HBox(10);
        add_box.setAlignment(Pos.TOP_CENTER);
        add_box.getChildren().addAll(add_labelsBox, add_fieldsBox);
/*
        VBox remove_labelsBox = new VBox(10);
        remove_labelsBox.setAlignment(Pos.CENTER_LEFT);
        remove_labelsBox.getChildren().addAll(title_remove, category_remove);

        VBox remove_fieldsBox = new VBox(10);
        remove_fieldsBox.setAlignment(Pos.CENTER_RIGHT);
        remove_fieldsBox.getChildren().addAll(TITLE_remove, CATEGORY_remove);

        HBox remove_box = new HBox(10);
        remove_box.setAlignment(Pos.TOP_CENTER);
        remove_box.getChildren().addAll(remove_labelsBox, remove_fieldsBox);
*/
        VBox star_labelsBox = new VBox(10);
        star_labelsBox.setAlignment(Pos.CENTER_LEFT);
        star_labelsBox.getChildren().addAll(title_star, category_star);

        VBox star_fieldsBox = new VBox(10);
        star_fieldsBox.setAlignment(Pos.CENTER_RIGHT);
        star_fieldsBox.getChildren().addAll(TITLE_star, CATEGORY_star);

        HBox star_box = new HBox(10);
        star_box.setAlignment(Pos.TOP_CENTER);
        star_box.getChildren().addAll(star_labelsBox, star_fieldsBox);

        VBox middle_part = new VBox(10);
        middle_part.setAlignment(Pos.CENTER);
        middle_part.getChildren().addAll(results, results_scroll, show_results, users,users_scroll, show_users);
        pane.setCenter(middle_part);

        VBox left_part = new VBox(20);
        left_part.setAlignment(Pos.CENTER);
        left_part.getChildren().addAll(add,add_box, add_film, films, films_scroll, show_films);//, remove,remove_box,remove_film);
        pane.setLeft(left_part);

        VBox right_part = new VBox(20);
        right_part.setAlignment(Pos.TOP_CENTER);
        right_part.getChildren().addAll(add_star_to_winner,star_box, add_star);
        pane.setRight(right_part);

        HBox all = new HBox(50);
        all.setAlignment(Pos.CENTER);
        all.getChildren().addAll(left_part, middle_part, right_part);




        pane.setBottom(logout);
        BorderPane.setAlignment(logout, Pos.CENTER_RIGHT);

        pane.setCenter(all);

        Scene scene = new Scene(pane, 850,500);
        stage.setScene(scene);
    }

    /*public void show_winners(String list){
        //lists_scroll.clear();
        results_scroll.appendText(list);
    }

    public void show_voters(String list){
        //lists_scroll.clear();
        users_scroll.appendText(list);
    }*/

    public Button get_user_log_out() {
        return logout;
    }
    public Button get_user_winners() {
        return show_results;
    }
    public Button get_user_voters() {
        return show_users;
    }
    public Button get_user_films() {
        return show_films;
    }
    public Button get_user_add_film() {return add_film;}
    //public Button get_user_remove_film() {return remove_film;}
    public Button get_user_add_star() {return add_star;}




    public String get_add_film_title() {return TITLE_add.getText();}
    //public String get_remove_film_title() {return TITLE_remove.getText();}
    public String get_add_star_title() {return TITLE_star.getText();}
    public String get_add_film_category() {return CATEGORY_add.getText();}
    //public String get_remove_film_category() {return CATEGORY_remove.getText();}
    public String get_add_star_category() {return CATEGORY_star.getText();}




    public void addButtonListener(EventHandler<ActionEvent> handler){
        add_film.setOnAction(handler);
        //remove_film.setOnAction(handler);
        add_star.setOnAction(handler);
        logout.setOnAction(handler);
        show_users.setOnAction(handler);
        show_results.setOnAction(handler);
        show_films.setOnAction(handler);
    }
    public void clear() {
        users_scroll.clear();
        results_scroll.clear();
        films_scroll.clear();
        TITLE_add.clear();
        CATEGORY_add.clear();
       // TITLE_remove.clear();
        //CATEGORY_remove.clear();
        TITLE_star.clear();
        CATEGORY_star.clear();
        users_scroll.clear();
        results_scroll.clear();
    }
    public void clear_users(){
        users_scroll.clear();
    }
    public void clear_winners(){
        results_scroll.clear();
    }
    public void clear_films(){
        films_scroll.clear();
    }
    public void clear_add(){
        TITLE_add.clear();
        CATEGORY_add.clear();
    }
    public void clear_star(){
        TITLE_star.clear();
        CATEGORY_star.clear();
    }
    /*public void clear_remove(){
        TITLE_remove.clear();
        CATEGORY_remove.clear();
    }*/




    public void show_users(String list){
        //lists_scroll.clear();
        users_scroll.appendText(list);
    }

    public void show_winners(String list){
        //lists_scroll.clear();
        results_scroll.appendText(list);
    }
    public void show_films(String list){
        //lists_scroll.clear();
        films_scroll.appendText(list);
    }


    public void show() {
        stage.show();
    }

    public void close() {
        stage.close();
    }

}
