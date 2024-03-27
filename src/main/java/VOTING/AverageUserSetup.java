package VOTING;

import CHARACTERS.*;

import java.util.Random;

public class AverageUserSetup implements First_game{
    Random random = new Random();

    public void setup(AverageUser[] average_users, int n_average_users, int n_film_lovers, int sum){
        for(int i = 0; i< n_average_users; i++){
            average_users[i] = new AverageUser();
            average_users[i].add_ID(random.nextInt(0,8000));
        }

        for (int i = n_average_users; i<sum; i++){
            average_users[i] = new FilmLover();
            average_users[i].add_ID(random.nextInt(8001,10000));
        }
    }
}
