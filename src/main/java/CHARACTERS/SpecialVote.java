package CHARACTERS;

import CATEGORY.*;

/**
 * Abstraktná trieda SpecialVote definuje špeciálny hlas používaný pri hlasovaní za filmy
 * Obsahuje metódy na špeciálne hlasovanie pre rôzne typy používateľov
 */
public abstract class SpecialVote {

 /**
  * atribút typu špeciálneho hlasu
  */
   protected String type;

 /**
  * metóda na špeciálne hlasovanie pre obyčajného používateľa
  * @param film - film za ktorý sa hlasuje
  * @param average_user - obyčajný používateľ
  */
    public abstract void vote_specially(Film film, AverageUser average_user);

 /**
  * metóda na špeciálne hlasovanie pre filmového nadšenca
  * @param film - film za ktorý sa hlasuje
  * @param film_lover - filmový nadšenec
  */
    public abstract void vote_specially(Film film, FilmLover film_lover);

 /**
  * metóda na špeciálne hlasovanie pre grafického kritika
  * @param film - film za ktorý sa hlasuje
  * @param graphics_critic - grafický kritik
  */
 public abstract void vote_specially(Film film, GraphicsCritic graphics_critic);

 /**
  * metóda na špeciálne hlasovanie pre zvukového kritika
  * @param film - film za ktorý sa hlasuje
  * @param sound_critic - zvukový kritik
  */
    public abstract void vote_specially(Film film, SoundCritic sound_critic);

 /**
  * metóda na špeciálne hlasovanie pre hereckého kritika
  * @param film - film za ktorý sa hlasuje
  * @param acting_critic - herecký kritik
  */
 public abstract void vote_specially(Film film, ActingCritic acting_critic);

 /**
  * metóda (getter) vracia typ špeciálneho hlasu
  * @return typ
  */
    public String get_type(){return type;}

}
