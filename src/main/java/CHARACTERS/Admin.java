package CHARACTERS;

import VOTING.KineKritik;



public class Admin {
    private int ID = 123456789;
    private String password = "Kinekritik";


    private KineKritik kineKritik;

    public Admin(KineKritik kineKritik) {
        this.kineKritik = kineKritik;
    }

    public int get_ID(){return ID;}
    public String get_Password(){return password;}

    public void add_new_Film(String title, String category) {
        kineKritik.add_new_Film(title, category);
    }
    public void remove_Film(String title, String category) {
        kineKritik.remove_old_Film(title, category);
    }

}
