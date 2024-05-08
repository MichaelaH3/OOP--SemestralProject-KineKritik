package CHARACTERS;

import CATEGORY.Film;

/**
 * Rozhranie User definuje metódy pre používateľov
 */
public interface User {

    /**
     * metóda (getter) vráti ID
     * @return ID
     */
    int get_ID();

    /**
     * metóda (getter) vráti username
     * @return username
     */
    String get_username();

    /**
     * metóda (setter) nastaví username
     * @param username - meno
     */
    void set_username(String username);

    /**
     * zobrazí typ špeciálneho hlasu používateľa
     * @return typ špeciálneho hlasu
     */
    String show_special_vote();

    /**
     * metóda (getter) vráti silu hlasu
     * @return sila hlasu
     */
    int get_strength_of_vote();

    /**
     * metóda (setter) nastaví id
     * @param id -nové id
     */
    public void add_ID(int id);

    /**
     * metóda umožní hlasovanie
     * @param film za ktorý sa hlasuje
     */
    void vote(Film film);

    /**
     * metóda umožní špeciálne hlasovanie s použitím špeciálnych hlasov
     * @param film za ktorý sa hlasuje
     */
    void vote_with_tickets(Film film);

}
