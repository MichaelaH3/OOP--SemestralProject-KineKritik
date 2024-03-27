package com.example.kinekritik;

import VOTING.*;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;


public class Graphics extends Application {
    /*@Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }*/


   // private Button create_users = new Button("Create");
    //private Button create_film_lovers = new Button("Create");
    private Button VoteForComedy = new Button("VoteForComedy");
    private Button StartVoting = new Button("StartVoting");

    private Button VoteForAction = new Button("VoteForAction");

    private Button VoteForAnimatedFilm = new Button("VoteForAnimatedFilm");

    private Button Result = new Button("Results");
    private Button ShowUsers = new Button("Show Users");




    private Label average_users_label = new Label("AverageUsers");
    private TextField average_users = new TextField();
    private Label film_lover_label = new Label("Film lovers");
    private TextField film_lovers = new TextField();


    private TextArea output = new TextArea();
    private TextArea resultOutput = new TextArea();
    private ScrollPane scroll = new ScrollPane();
    //private ScrollPane result_scroll = new ScrollPane();

    private Scene votingScene;
    private Scene resultScene;

    public void start(Stage mainWindow) {
        mainWindow.setTitle("KineKritik");

        //VBox vbox = new VBox();
        FlowPane pane = new FlowPane();
        /*vbox.getChildren().addAll(pane, output, resultOutput);
        VBox.setVgrow(output, Priority.ALWAYS);
        VBox.setVgrow(resultOutput, Priority.ALWAYS);
        */

        scroll.setContent(pane);


        KineKritik vote = new KineKritik();





        pane.getChildren().add(average_users_label);
        pane.getChildren().add(average_users);

        pane.getChildren().add(film_lover_label);
        pane.getChildren().add(film_lovers);

        //pane.getChildren().add(create_users);

        pane.getChildren().add(StartVoting);
        pane.getChildren().add(ShowUsers);


        pane.getChildren().add(Result);

        pane.getChildren().add(output);

        pane.getChildren().add(VoteForComedy);
        pane.getChildren().add(VoteForAction);
        pane.getChildren().add(VoteForAnimatedFilm);
        pane.getChildren().add(resultOutput);


        mainWindow.setScene(new Scene(scroll, 500, 500));
        mainWindow.show();

        VoteForComedy.setVisible(false);
        VoteForAction.setVisible(false);
        VoteForAnimatedFilm.setVisible(false);
        ShowUsers.setVisible(false);
        Result.setVisible(false);


        StartVoting.setOnAction(e -> {
                    output.clear();
                    vote.create_lists();
                    vote.create_users(Integer.parseInt(average_users.getText()), Integer.parseInt(film_lovers.getText()), new AverageUserSetup());
                    output.appendText("_______Choose the category to vote in________ \n\n");


                    VoteForComedy.setVisible(true);
                    VoteForAction.setVisible(true);
                    VoteForAnimatedFilm.setVisible(true);
                    ShowUsers.setVisible(true);
                    Result.setVisible(true);
                    
                    output.appendText("\n________LIST OF COMEDIES________ \n");
                    output.appendText(vote.print_Comedies());
                    output.appendText("\n________LIST OF ACTIONS________ \n");
                    output.appendText(vote.print_Actions());
                    output.appendText("\n________LIST OF ANIMATED FILMS________ \n");
                    output.appendText(vote.print_AnimatedFilms());
                }
        );

        ShowUsers.setOnAction(e -> {

                    output.clear();
                    output.appendText("_______List of Voters:________ \n\n");
                    output.appendText(vote.print_Voters(Integer.parseInt(average_users.getText()),Integer.parseInt(film_lovers.getText())));
                }
        );



        VoteForComedy.setOnAction(e -> {

                   resultOutput.appendText("___________________________After voting in category: Comedy_____________________________\n");

                   resultOutput.appendText(vote.vypisujem_hlas_comedies(Integer.parseInt(average_users.getText()),Integer.parseInt(film_lovers.getText())));

        }
        );

        VoteForAction.setOnAction(e -> {

                    resultOutput.appendText("______________________________After voting in category: Action__________________________\n");

                    resultOutput.appendText(vote.vypisujem_hlas_actions(Integer.parseInt(average_users.getText()),Integer.parseInt(film_lovers.getText())));

                }
        );

        VoteForAnimatedFilm.setOnAction(e -> {

                    resultOutput.appendText("___________________________After voting in category: Animated_____________________________\n");

                    resultOutput.appendText(vote.vypisujem_hlas_animated(Integer.parseInt(average_users.getText()),Integer.parseInt(film_lovers.getText())));

                }
        );

        Result.setOnAction(e -> {
                output.clear();
                output.appendText("____________________Results___________________\n\n");
                output.appendText(vote.vysledky());
                }
        );

        /*create_users.setOnAction(e -> {
                    vote.create_users(Integer.parseInt(average_users.getText()), Integer.parseInt(film_lovers.getText()), new AverageUserSetup());
                    output.appendText("Voting\n");
                    output.appendText(vote.vypisujem_hlas(Integer.parseInt(average_users.getText()),Integer.parseInt(film_lovers.getText())));
                    output.appendText("_________________________________________________________\n");
                }
        );*/

/*
        show_comedies.setOnAction(e -> {
            // Získání instance třídy Comedy
            Comedy comedyCategory = new Comedy();

            // Získání seznamu komedií
            List<Film> comedyMovies = comedyCategory.getMovies();

            // Vytvoření textového řetězce pro výstup
            StringBuilder outputText = new StringBuilder("Seznam komedií:\n");
            for (Film movie : comedyMovies) {
                outputText.append(movie.getTitle()).append("\n"); // Přidání názvu každé komedie do výstupu
            }

            // Vypsání výstupu do textové oblasti nebo jiného vhodného prvku
            output.setText(outputText.toString());
        });
        */
/*
// Procházení seznamu filmů komedie a hledání vybraného filmu
        for (Film movie : comedyMovies) {
            if (movie.getTitle().equals(selectedTitle)) {
                // Zvýšení počtu hlasů pro vybraný film
                movie.incrementVotes(); // Nebo můžete použít metodu pro nastavení počtu hlasů
                break; // Když najdete film, nemusíte dále procházet seznam
            }
        }*/


        /*public static void main(String[] args) {
            launch();
        }*/
    }

}