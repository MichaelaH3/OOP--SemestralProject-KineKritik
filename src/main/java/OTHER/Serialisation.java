package OTHER;

import VOTING.KineKritik;

import java.io.*;

/**
 * Táto trieda slúži na ukladanie a načítavanie inštancií triedy {@link VOTING.KineKritik} pomocou serializácie
 */
public class Serialisation {

    /**
     * metóda pre ukladanie inštancie triedy KineKritik do súboru
     * @param kinekritik - inštancia triedy kinekritik, ktorá má byť uložená
     */
    public void save(KineKritik kinekritik){
        try{
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("serialisation.out"));
            out.writeObject(kinekritik);
            out.close();
        }
        catch(IOException exception){
            exception.printStackTrace();
        }
    }

    /**
     * metóda pre načítanie inštancie triedy KineKritik zo súboru
     * @return inštancia triedy KineKritik načítaná zo súboru
     */
    public KineKritik load(){
        KineKritik file = null;
        try{
            ObjectInputStream input = new ObjectInputStream(new FileInputStream("serialisation.out"));
            file = (KineKritik) input.readObject();
            input.close();
        }
        catch(IOException | ClassNotFoundException exception){
            exception.printStackTrace();
        }
        return file;
    }

}
