package CHARACTERS;

import CATEGORY.*;
import VOTING.KineKritik;

import java.util.Arrays;

/**
 * Trieda Admin predstavuje správcu systému a umožňuje mu vykonávať rôzne úkony
 */
public class Admin {
    /**
     * ID admina
     */
    private int ID = 123456789;

    /**
     * heslo admina
     */
    private String password = "Kinekritik";



    private KineKritik kineKritik;

    /**
     * konštruktor pre vytvorenie objektu Admin
     * @param kineKritik
     */
    public Admin(KineKritik kineKritik) {
        this.kineKritik = kineKritik;
    }

    /**
     * metóda (getter) vráti ID Admina
     * @return ID admina
     */
    public int get_ID(){return ID;}

    /**
     * metóda (getter) vráti heslo Admina
     * @return heslo
     */
    public String get_Password(){return password;}


    /**
     * metóda, ktorá umožňuje adminovi pridať hviezdu zadanému filmu
     * @param star - hviezda na pridanie
     * @param film - film, ktorému sa pridá hviezda
     */
    public void add_Star_To_Film(Star star, Film film) {
        film.add_Star(star);
    }

    /**
     * metóda, ktorá umožňuje Adminovi pridať nový film do zoznamu filmov
     * @param title - nadpis nového filmu
     * @param category - kategória nového filmu
     * @param comedies - zoznam/pole komédií
     * @param actions - zoznam/pole akčných filmov
     * @param animated - zoznam/pole animovaných filmov
     */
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
