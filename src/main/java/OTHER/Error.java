package OTHER;

import javafx.scene.control.Alert;

/**
 * Trieda Error predstavuje vlastnú výnimku, ktorá sa používa na spracovanie chybových stavov v aplikácii
 */
public class Error extends Exception{

    /**
     * atribút chybovej správy
     */
    private String message;

    /**
     * konštruktor triedy Error vytvára novú chybu s príslušnou správou na základe zadaného kódu
     * @param m - kód chyby (0 pre "No input", inak "Invalid password")
     */
    public Error(int m){
        if(m==0){
            this.message = "No input";
        }
        else{
            this.message = "Invalid password\nPassword = Kinekritik";
        }
    }

    /**
     * zobrazí upozornenie o chybe obsahujúce príslušnú správu
     */
    public void show_Allert(){
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Alert");
        alert.setHeaderText(null);
        alert.setContentText(get_message());
        alert.showAndWait();

    }

    /**
     * metóda (getter) vráti správu o chybe
     * @return správa o chybe
     */
    public String get_message(){return message;}

}
