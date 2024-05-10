package com.example.kinekritik;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;

/**
 * Trieda pohľadu pre kritika
 */
public class GUI_Critic {
    /**
     * atribút stagu pre zobrazenie pohľadu
     */
    private Stage stage = new Stage();
    /**
     * atribút panelu
     */
    private BorderPane pane = new BorderPane();
    /**
     * atribút hlavného nadpisu pohľadu
     */
    private Label main_title = new Label("VOTE");
    /**
     * atribút nadpisu pre kategóriu filmu
     */
    private Label category = new Label("Category ");
    /**
     * atribút nadpisu pre hlasovanie
     */
    private Label Vote = new Label("Vote ");
    /**
     * atribút nadpisu pre hodnotenie
     */
    private Label Rate = new Label("Rate ");
    /**
     * atribút nadpisu pre hlasovanie v kategórii Action
     */
    private Label Action = new Label("Action: ");
    /**
     * atritút textového poľa pre hlas za film v kategórii Action
     */
    private TextField ACTION = new TextField();
    /**
     * atritút textového poľa pre hodnotenie za film v kategórii Action
     */
    private TextField RATEACTION = new TextField();
    /**
     * atribút nadpisu pre hlasovanie v kategórii Comedy
     */
    private Label Comedy = new Label("Comedy: ");
    /**
     * atritút textového poľa pre hlas za film v kategórii Comedy
     */
    private TextField COMEDY = new TextField();
    /**
     * atritút textového poľa pre hodnotenie za film v kategórii Comedy
     */
    private TextField RATECOMEDY = new TextField();
    /**
     * atribút nadpisu pre hlasovanie v kategórii Animated
     */
    private Label Animated = new Label("Animated Film: ");
    /**
     * atritút textového poľa pre hlas za film v kategórii Animated
     */
    private TextField ANIMATED = new TextField();
    /**
     * atritút textového poľa pre hodnotenie za film v kategórii Animated
     */
    private TextField RATEANIMATED = new TextField();
    /**
     * atribút nadpisu pre zobrazenie zoznamu filmov
     */
    private Label List = new Label("List of films in all categories");
    /**
     * atribút nadpisu pre zobrazenie priebežných výsledkov
     */
    private Label results = new Label("Results by now");
    /**
     * atribút tlačidla pre zobrazenie priebežných výsledkov
     */
    private Button show_results = new Button("Show");
    /**
     * atribút tlačidla pre zobrazenie zoznamov filmov
     */
    private Button show_lists = new Button("Show");
    /**
     * atribút tlačidla pre odoslanie hlasu
     */
    private Button send_vote = new Button("Send");
    /**
     * atribút tlačidla pre odhlásenie kritika
     */
    private Button Logout = new Button("Log out");
    /**
     * atribút textového poľa pre zobrazenie zoznamov
     */
    private TextArea lists_scroll = new TextArea();
    /**
     * atribút textového poľa pre zobrazenie priebežných výsledkov
     */
    private TextArea results_scroll = new TextArea();

    /**
     * konštruktor triedy GUI_Critic, inicializuje pohľad pre kritika na hlasovanie, zobrazenie zoznamov a výsledkov hlasovania
     */
    public GUI_Critic(){
        stage.setTitle("Vote");

       // BorderPane pane = new BorderPane();
        pane.setMinSize(300, 200);
        pane.setPadding(new Insets(20));
        pane.setStyle("-fx-background-color:#cdc9c9 ;");

        main_title.setStyle("-fx-font: normal bold 50px 'Garamond'; -fx-text-fill: #424141; ");
        BorderPane.setAlignment(main_title, Pos.TOP_CENTER);

        TextFlow vote_title = new TextFlow();
        vote_title.setStyle("-fx-font: normal bold 17px 'Garamond'; -fx-text-fill: #424141; ");
        String votetitle = "Write the number of Film you liked the most";
        Text vote_txt = new Text(votetitle);
        vote_title.getChildren().add(vote_txt);

        category.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: #424141; ");

        Vote.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: #424141; ");

        Rate.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: #424141; ");


        Action.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: #424141; ");

        ACTION.setMaxWidth(60);
        RATEACTION.setMaxWidth(60);


        Comedy.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: #424141; ");

        COMEDY.setMaxWidth(60);
        RATECOMEDY.setMaxWidth(60);



        Animated.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: #424141; ");

        ANIMATED.setMaxWidth(60);
        RATEANIMATED.setMaxWidth(60);



        List.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: #424141; ");

        results.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: #424141; ");

        send_vote.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: white; -fx-background-color: #424141; -fx-background-radius: 8;");

        Logout.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: white; -fx-background-color: #424141; -fx-background-radius: 8;");

        show_results.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: white; -fx-background-color: #424141; -fx-background-radius: 8;");
        show_lists.setStyle("-fx-font: normal bold 15px 'Garamond'; -fx-text-fill: white; -fx-background-color: #424141; -fx-background-radius: 8;");

        //private ScrollPane result_scroll = new ScrollPane();
        lists_scroll.setPrefHeight(500);
        lists_scroll.setPrefWidth(200);


        //private ScrollPane result_scroll = new ScrollPane();
        results_scroll.setPrefHeight(500);
        results_scroll.setPrefWidth(200);



        VBox voting_labelsBox = new VBox(17);
        voting_labelsBox.setAlignment(Pos.CENTER_LEFT);
        voting_labelsBox.getChildren().addAll(category, Comedy, Action, Animated);

        VBox voting_fieldsBox = new VBox(10);
        voting_fieldsBox.setAlignment(Pos.CENTER_RIGHT);
        voting_fieldsBox.getChildren().addAll(Vote, COMEDY, ACTION, ANIMATED);

        VBox voting_fieldsBox2 = new VBox(10);
        voting_fieldsBox2.setAlignment(Pos.CENTER_RIGHT);
        voting_fieldsBox2.getChildren().addAll(Rate, RATECOMEDY, RATEACTION, RATEANIMATED);

        HBox voting = new HBox(10);
        voting.setAlignment(Pos.TOP_CENTER);
        voting.getChildren().addAll(voting_labelsBox, voting_fieldsBox, voting_fieldsBox2);

        VBox middle_part = new VBox(20);
        middle_part.setAlignment(Pos.CENTER);
        middle_part.getChildren().addAll(vote_title, voting, send_vote);
        pane.setCenter(middle_part);

        VBox left_part = new VBox(20);
        left_part.setAlignment(Pos.CENTER);
        left_part.getChildren().addAll(List,lists_scroll, show_lists);
        pane.setLeft(left_part);

        VBox right_part = new VBox(20);
        right_part.setAlignment(Pos.CENTER);
        right_part.getChildren().addAll(results,results_scroll,show_results);
        pane.setRight(right_part);

        HBox all = new HBox(20);
        all.setAlignment(Pos.CENTER);
        all.getChildren().addAll(left_part, middle_part, right_part);

        pane.setBottom(Logout);
        BorderPane.setAlignment(Logout, Pos.CENTER);


        pane.setCenter(all);
        pane.setTop(main_title);

        Scene scene = new Scene(pane, 800,500);
        stage.setScene(scene);
    }

    /**
     * metóda pre pridanie poslúchača udalostí tlačidiel
     * @param handler
     */
    public void addButtonListener(EventHandler<ActionEvent> handler){
        send_vote.setOnAction(handler);
        Logout.setOnAction(handler);
        show_lists.setOnAction(handler);
        show_results.setOnAction(handler);
    }

    /**
     * metóda (getter) pre získanie čísla komédie za, ktorú sa hlasuje
     * @return číslo komédie
     */
    public String get_comedy_vote() {return COMEDY.getText();}

    /**
     * metóda (getter) pre získanie čísla akčného filmu za, ktorý sa hlasuje
     * @return číslo akčného filmu
     */
    public String get_action_vote() {return ACTION.getText();}

    /**
     * metóda (getter) pre získanie čísla animovaného filmu za, ktorý sa hlasuje
     * @return číslo animovaného filmu
     */
    public String get_animated_vote() {return ANIMATED.getText();}

    /**
     * metóda (getter) pre získanie hodnotenia danej komédie
     * @return hodnotenie komédie
     */
    public String get_comedy_rate() {return RATECOMEDY.getText();}

    /**
     * metóda (getter) pre získanie hodnotenia daného akčného filmu
     * @return hodnotenie akčného filmu
     */
    public String get_action_rate() {return RATEACTION.getText();}

    /**
     * metóda (getter) pre získanie hodnotenia daného animovaného filmu
     * @return hodnotenie animovaného filmu
     */
    public String get_animated_rate() {return RATEANIMATED.getText();}

    /**
     * metóda pre zobrazenie zoznamu filmov
     * @param list - zoznam filmov
     */
    public void show_films(String list){
        //lists_scroll.clear();
        lists_scroll.appendText(list);
    }

    /**
     * metóda pre zobrazenie priebežných výsledkov
     * @param list - výsledky
     */
    public void show_results(String list){
        //lists_scroll.clear();
        results_scroll.appendText(list);
    }

    /**
     * metóda (getter) pre získanie referencie na tlačidlo pre odhlásenie
     * @return tlačidlo pre odhlásenie
     */
    public Button get_user_log_out() {
        return Logout;
    }

    /**
     * metóda (getter) pre získanie referencie na tlačidlo pre zobrazenie filmov
     * @return tlačidlo pre zobrazenie filmov
     */
    public Button get_user_lists() {
        return show_lists;
    }

    /**
     * metóda (getter) pre získanie referencie na tlačidlo pre zobrazenie priebežných výsledkov
     * @return tlačidlo pre zobrazenie priebežných výsledkov
     */
    public Button get_user_results() {
        return show_results;
    }

    /**
     * metóda (getter) pre získanie referencie na tlačidlo pre odoslanie hlasu
     * @return tlačidlo pre odoslanie hlasu
     */
    public Button get_user_send() {
        return send_vote;
    }

    /**
     * metóda pre vyčistenie pohľadu kritika
     */
    public void clear() {
        lists_scroll.clear();
        results_scroll.clear();
        COMEDY.clear();
        ACTION.clear();
        ANIMATED.clear();
        RATECOMEDY.clear();
        RATEACTION.clear();
        RATEANIMATED.clear();
    }

    /**
     * metóda pre vyčistenie zoznamu filmov
     */
    public void clear_films(){
        lists_scroll.clear();
    }

    /**
     * metóda pre vyčistenie priebežných výsledkov
     */
    public void clear_votes(){
        results_scroll.clear();
    }

    /**
     * metóda pre zobrazenie pohľadu kritika
     */
    public void show() {
        stage.show();
    }

    /**
     * metóda pre zatvorenie pohľadu kritika
     */
    public void close() {
        stage.close();
    }

}
