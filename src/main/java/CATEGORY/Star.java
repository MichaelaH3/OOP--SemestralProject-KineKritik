package CATEGORY;

import java.io.Serializable;

/**
 * Trieda Star reprezentuje hviezdu, ktorú dokáže admin priradiť filmu
 */
public class Star implements Serializable {
    /**
     * atribút reprezentujúci typ hviezdy
     */
    private String type;

    /**
     * Konštruuje novu hviezdu so zadaným typom
     * @param type - typ hviezdy
     */
    public Star(String type) {
        this.type = type;
    }

    /**
     * metóda (getter) pre typ hviezdy
     * @return type - typ hviezdy
     */
    public String get_type(){return type;}


    /**
     * metóda (setter) nastavuje nový typ hviezdy
     * @param type - typ hviezdy
     */
    public void set_type(String type){
        this.type = type;
    }
}
