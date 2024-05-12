package CHARACTERS;

import CATEGORY.Film;

/**
 * Trieda BronzeSpecialVote je odvodená od triedy špeciálny hlas SpecialVote a umožňuje používateľom hlasovať za filmy s rôznymi hodnoteniami
 */
public class BronzeSpecialVote extends SpecialVote{

    /**
     * atribút typu špeciálneho hlasu
     */
    protected String type = "BRONZE VOTE";

    /**
     * špeciálny hlas BronzeVote použitý pri hlasovaní za film pre priemerného používateľa
     * inkrementuje počet hlasov filmu o silu hlasu priemerného používateľa
     * @param film - film za ktorý sa hlasuje
     * @param average_user - obyčajný používateľ
     */
    public void vote_specially(Film film, AverageUser average_user){
        film.increment_votes(average_user.get_strength_of_vote());
    }

    /**
     * špeciálny hlas BronzeVote použitý pri hlasovaní za film pre filmového nadšenca
     * inkrementuje počet hlasov filmu o silu hlasu filmového nadšenca
     * @param film - film za ktorý sa hlasuje
     * @param film_lover - filmový nadšenec
     */
    public void vote_specially(Film film, FilmLover film_lover){
        film.increment_votes(film_lover.get_strength_of_vote());
    }

    /**
     * špeciálny hlas BronzeVote použitý pri hlasovaní za film pre kritika grafiky
     * inkrementuje počet hlasov filmu o silu hlasu kritika grafiky
     * @param film - film za ktorý sa hlasuje
     * @param graphics_critic - grafický kritik
     */
    public void vote_specially(Film film, GraphicsCritic graphics_critic){
        film.increment_votes(graphics_critic.get_strength_of_vote());
    }

    /**
     * špeciálny hlas BronzeVote použitý pri hlasovaní za film pre kritika zvuku
     * inkrementuje počet hlasov filmu o silu hlasu kritika zvuku
     * @param film - film za ktorý sa hlasuje
     * @param sound_critic - zvukový kritik
     */
    public void vote_specially(Film film, SoundCritic sound_critic){
        film.increment_votes(sound_critic.get_strength_of_vote());
    }

    /**
     * špeciálny hlas BronzeVote použitý pri hlasovaní za film pre kritika hereckého výkonu
     * inkrementuje počet hlasov filmu o silu hlasu kritika hereckého výkonu
     * @param film - film za ktorý sa hlasuje
     * @param acting_critic - herecký kritik
     */
    public void vote_specially(Film film, ActingCritic acting_critic){
        film.increment_votes(acting_critic.get_strength_of_vote());
    }

    /**
     * metóda (getter) vráti typ špeciálneho hlasu
     * @return typ
     */
    public String get_type(){return type;}
}
