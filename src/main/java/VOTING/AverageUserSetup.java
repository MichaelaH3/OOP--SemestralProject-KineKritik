package VOTING;

import CHARACTERS.*;

import java.util.Random;

/**
 * trieda sa nepoužíva
 */
public class AverageUserSetup implements First_game{
    Random random = new Random();

    public void setup(AverageUser[] average_users, int n_average_users, int n_film_lovers, int n_film_critics, int sum){
        for(int i = 0; i< n_average_users; i++){
            average_users[i] = new AverageUser();
            average_users[i].add_ID(random.nextInt(0,8000));
        }

        for (int i = n_average_users; i<n_average_users+n_film_lovers; i++){
            average_users[i] = new FilmLover();
            average_users[i].add_ID(random.nextInt(8001,10000));
        }

        for (int i = n_average_users + n_film_lovers; i<sum; i++){
            int new_ID = random.nextInt(10001,13000);
            if(new_ID<=11000){
                average_users[i] = new GraphicsCritic();
                average_users[i].add_ID(new_ID);
            }
            else if(new_ID>11000 && new_ID<=12000){
                average_users[i] = new SoundCritic();
                average_users[i].add_ID(new_ID);
            }
            else if(new_ID>12000 && new_ID<=13000){
                average_users[i] = new ActingCritic();
                average_users[i].add_ID(new_ID);
            }
        }

    }
}
