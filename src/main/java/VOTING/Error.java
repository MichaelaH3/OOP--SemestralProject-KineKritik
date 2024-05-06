package VOTING;

import javafx.scene.control.Alert;

public class Error extends Exception{
    private String message;


    public Error(int m){
        if(m==0){
            this.message = "No input";
        }
        else{
            this.message = "Invalid password";
        }
    }

    public void show_Allert(){
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Alert");
        alert.setHeaderText(null);
        alert.setContentText(get_message());
        alert.showAndWait();

    }

    public String get_message(){return message;}

}
