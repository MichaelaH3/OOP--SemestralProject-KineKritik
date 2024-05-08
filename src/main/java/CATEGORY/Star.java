package CATEGORY;
/**
 * Trieda Star reprezentuje hviezdu, ktorú dokáže admin priradiť filmu
 */
public class Star {
    private String type;   // reprezentuje typ hviezdy

    /**
     * Konštruuje novu hviezdu so zadaným typom
     * @param type - typ hviezdy
     */
    public Star(String type) {
        this.type = type;
    }

    /**
     * getter pre typ hviezdy
     * @return type - typ hviezdy
     */
    public String get_type(){return type;}


    /**
     * nastavuje nový typ hviezdy
     * @param type
     */
    public void set_type(String type){
        this.type = type;
    }
}
