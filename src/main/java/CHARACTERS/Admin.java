package CHARACTERS;

import CATEGORY.*;
import VOTING.KineKritik;

import java.util.Arrays;


public class Admin {
    private int ID = 123456789;
    private String password = "Kinekritik";


    private KineKritik kineKritik;

    public Admin(KineKritik kineKritik) {
        this.kineKritik = kineKritik;
    }

    public int get_ID(){return ID;}
    public String get_Password(){return password;}

    public void add_Star_To_Film(Star star, Film film) {
        film.add_Star(star);
    }

    public void add_new_Film(String title, String category, Comedy[] comedies, Action[] actions, AnimatedFilm[] animated) {
        if (category.equalsIgnoreCase("comedy")) {
            Comedy newComedy = new Comedy();
            newComedy.add_title(title);
            comedies = Arrays.copyOf(comedies, comedies.length + 1);
            comedies[comedies.length - 1] = newComedy;
            kineKritik.setComedies(comedies);
        } else if (category.equalsIgnoreCase("action")) {
            Action newAction = new Action();
            newAction.add_title(title);
            actions = Arrays.copyOf(actions, actions.length + 1);
            actions[actions.length - 1] = newAction;
            kineKritik.setActions(actions);
        } else if (category.equalsIgnoreCase("animated")) {
            AnimatedFilm newAnimatedFilm = new AnimatedFilm();
            newAnimatedFilm.add_title(title);
            animated = Arrays.copyOf(animated, animated.length + 1);
            animated[animated.length - 1] = newAnimatedFilm;
            kineKritik.setAnimatedFilms(animated);
        }
    }



}
