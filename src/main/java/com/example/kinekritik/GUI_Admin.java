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
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;

/**
 * Trieda GUI_Admin predstavuje pohľad pre Admina
 */
public class GUI_Admin {
    /**
     * atribút stagu pre zobrazenie pohľadu
     */
    private Stage stage = new Stage();
    /**
     * atribút panelu
     */
    private BorderPane pane = new BorderPane();
    /**
     * atribút nadpisu pre výsledok
     */
    private Label results = new Label("RESULTS");
    /**
     * atritút textového poľa pre zobrazenie výsledkov
     */
    private TextArea results_scroll = new TextArea();
    /**
     * atribút tlačidla pre zobrazenie výsledkov
     */
    private Button show_results = new Button("Show results");

    /**
     * atribút nadpisu pre používateľov
     */
    private Label users = new Label("Users");
    /**
     * atritút textového poľa pre zobrazenie používateľov
     */
    private TextArea users_scroll = new TextArea();
    /**
     * atribút tlačidla pre zobrazenie používateľov
     */
    private Button show_users = new Button("Show users");

    /**
     * atribút nadpisu pre pridanie filmu
     */
    private Label add = new Label("Add Film");
    /**
     * atribút nadpisu pre miesto zadania nadpisu filmu na pridanie
     */
    private Label title_add = new Label("Title:");
    /**
     * atribút nadpisu pre miesto zadania kategórie filmu na pridanie
     */
    private Label category_add = new Label("Category:");
    /**
     * atritút textového poľa pre zadanie nadpisu filmu na pidanie
     */
    private TextField TITLE_add = new TextField();
    /**
     * atritút textového poľa pre zadanie kategórie filmu na pidanie
     */
    private TextField CATEGORY_add = new TextField();
    /**
     * atribút tlačidla pre pridanie nového filmu
     */
    private Button add_film = new Button("Add");

    /**
     * atribút nadpisu pre zobrazenie zoznamov filmov
     */
    private Label films = new Label("Lists of films:");
    /**
     * atribút textového poľa pre zobrazenie zoznamov filmov
     */
    private TextArea films_scroll = new TextArea();
    /**
     * atribút tlačidla pre zobrazenie zoznamov filmov
     */
    private Button show_films = new Button("Show");

    /**
     * atribút nadpisu pre pridanie hviezdy filmu
     */
    private Label add_star_to_winner = new Label("Add star to winner");
    /**
     * atribút nadpisu pre miesto zadania nadpisu filmu na pridanie hviezdy
     */
    private Label title_star = new Label("Title:");
    /**
     * atribút nadpisu pre miesto zadania kategórie filmu na pridanie hviezdy
     */
    private Label category_star = new Label("Category:");
    /**
     * atritút textového poľa pre zadanie nadpisu filmu na pidanie hviezdy
     */
    private TextField TITLE_star = new TextField();
    /**
     * atritút textového poľa pre zadanie kategórie filmu na pidanie hviezdy
     */
    private TextField CATEGORY_star = new TextField();
    /**
     * atribút tlačidla pre pridanie hviezdy k filmu
     */
    private Button add_star = new Button("Add star");

    /**
     * atribút tlačidla pre odhlásenie admina
     */
    private Button logout = new Button("Log out");

    /**
     * atribút tlačidla pre načítanie dát, uložených v rámci serializácie
     */
    private Button load = new Button("Load");
    /**
     * atribút tlačidla pre uloženie dát v rámci serializácie
     */
    private Button save = new Button("Save");

    private Button show_graph = new Button("Show graph");






    /**
     * konštruktor triedy GUI_Admin
     */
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


        add_star_to_winner.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: #424141; ");
        title_star.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: #424141; ");
        category_star.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: #424141; ");
        add_star.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: white; -fx-background-color: #424141; -fx-background-radius: 8;");

        load.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: white; -fx-background-color: #424141; -fx-background-radius: 8;");
        save.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: white; -fx-background-color: #424141; -fx-background-radius: 8;");
        logout.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: white; -fx-background-color: #424141; -fx-background-radius: 8;");
        show_graph.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: white; -fx-background-color: #424141; -fx-background-radius: 8;");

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
        right_part.getChildren().addAll(add_star_to_winner,star_box, add_star,new Region(),new Region(), load, save, new Region(), new Region(), show_graph);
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


    /**
     * metóda (getter) pre získanie referencie na tlačidlo pre odhlásenie admina
     * @return tlačidlo pre odhlásenie admina
     */
    public Button get_user_log_out() {
        return logout;
    }

    /**
     * metóda (getter) pre získanie referencie na tlačidlo pre zobrazenie výsledkov
     * @return tlačidlo pre zobrazenie výsledkov
     */
    public Button get_user_winners() {
        return show_results;
    }

    /**
     * metóda (getter) pre získanie referencie na tlačidlo pre zobrazenie používateľov
     * @return tlačidlo pre zobrazenie používateľov
     */
    public Button get_user_voters() {
        return show_users;
    }

    /**
     * metóda (getter) pre získanie referencie na tlačidlo pre zobrazenie zoznamov filmov
     * @return tlačidlo pre zobrazenie zoznamov filmov
     */
    public Button get_user_films() {
        return show_films;
    }

    /**
     * metóda (getter) pre získanie referencie na tlačidlo pre pridanie nového filmu do zoznamu
     * @return tlačidlo pre pridanie nového filmu do zoznamu
     */
    public Button get_user_add_film() {return add_film;}

    /**
     * metóda (getter) pre získanie referencie na tlačidlo pre pridanie hviezdy ku konkrétnemu filmu
     * @return tlačidlo pre pridanie hviezdy ku konkrétnemu filmu
     */
    public Button get_user_add_star() {return add_star;}

    /**
     * metóda (getter) pre získanie referencie na tlačidlo pre načítanie dát v rámci serializácie
     * @return referencia na tlačidlo pre načítanie dát v rámci serializácie
     */
    public Button get_load(){return load;}

    /**
     * metóda (getter) pre získanie referencie na tlačidlo pre uloženie dát v rámci serializácie
     * @return referencia na tlačidlo pre uloženie dát v rámci serializácie
     */
    public Button get_save(){return save;}

    public Button get_graph(){return show_graph;}



    /**
     * metóda (getter) pre získanie názvu filmu na pridanie
     * @return názov filmu
     */
    public String get_add_film_title() {return TITLE_add.getText();}

    /**
     * metóda (getter) pre získanie názvu filmu na pridanie hviezdy
     * @return názov filmu
     */
    public String get_add_star_title() {return TITLE_star.getText();}

    /**
     * metóda (getter) pre získanie katégórie filmu na pridanie
     * @return kategória filmu
     */
    public String get_add_film_category() {return CATEGORY_add.getText();}

    /**
     * metóda (getter) pre získanie kategórie filmu na pridanie hviezdy
     * @return kategória
     */
    public String get_add_star_category() {return CATEGORY_star.getText();}


    /**
     * metóda pre pridanie poslúchača udalostí tlačidiel
     * @param handler
     */
    public void addButtonListener(EventHandler<ActionEvent> handler){
        add_film.setOnAction(handler);
        add_star.setOnAction(handler);
        logout.setOnAction(handler);
        show_users.setOnAction(handler);
        show_results.setOnAction(handler);
        show_films.setOnAction(handler);
        load.setOnAction(handler);
        save.setOnAction(handler);
        show_graph.setOnAction(handler);
    }

    /**
     * metóda pre vyčistenie pohľadu admina
     */
    public void clear() {
        users_scroll.clear();
        results_scroll.clear();
        films_scroll.clear();
        TITLE_add.clear();
        CATEGORY_add.clear();
        TITLE_star.clear();
        CATEGORY_star.clear();
        users_scroll.clear();
        results_scroll.clear();
    }

    /**
     * metóda pre vyčistenie zoznamu používateľov
     */
    public void clear_users(){
        users_scroll.clear();
    }

    /**
     * metóda pre vyčistenie výsledkov
     */
    public void clear_winners(){
        results_scroll.clear();
    }

    /**
     * metóda pre vyčistenie zoznamu filmov
     */
    public void clear_films(){
        films_scroll.clear();
    }

    /**
     * metóda pre vyčistenie textových políčok na pridanie filmu do zoznamu
     */
    public void clear_add(){
        TITLE_add.clear();
        CATEGORY_add.clear();
    }

    /**
     * metóda pre vyčistenie textových políčok na pridanie hviezdy k filmu
     */
    public void clear_star(){
        TITLE_star.clear();
        CATEGORY_star.clear();
    }

    /**
     * metóda pre zobrazenie používateľov
     * @param list - zoznam používateľov
     */
    public void show_users(String list){
        //lists_scroll.clear();
        users_scroll.appendText(list);
    }

    /**
     * metóda pre zobrazenie víťazov
     * @param list - zoznam víťazov
     */
    public void show_winners(String list){
        //lists_scroll.clear();
        results_scroll.appendText(list);
    }

    /**
     * metóda pre zobrazenie zoznamu všetkých filmov
     * @param list - zoznam všetkých filmov
     */
    public void show_films(String list){
        //lists_scroll.clear();
        films_scroll.appendText(list);
    }

    /**
     * metóda pre zobrazenie pohľadu admina
     */
    public void show() {
        stage.show();
    }

    /**
     * metóda pre zatvorenie pohľadu admina
     */
    public void close() {
        stage.close();
    }

}
