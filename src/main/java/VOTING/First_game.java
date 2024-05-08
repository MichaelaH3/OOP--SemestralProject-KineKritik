package VOTING;

import CHARACTERS.*;

/**
 * Rozhranie First_game definuje metódu pre nastavenie počiatočných používateľov v hre
 */
public interface First_game {

    /**
     * metóda nastavuje počiatočných používateľov na náhodnej báze
     * @param average_users - pole používateľov
     * @param n_average_users - počet bežných používateľov
     * @param n_film_lovers - počet filmových nadšencov
     * @param n_film_critics - počet filmových kritikov
     * @param sum - celkový počet používateľov
     */
    void setup(AverageUser[] average_users, int n_average_users, int n_film_lovers, int n_film_critics, int sum);

}
