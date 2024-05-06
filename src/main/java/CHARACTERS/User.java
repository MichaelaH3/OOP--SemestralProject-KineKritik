package CHARACTERS;

import CATEGORY.Film;

public interface User {
    int get_ID();
    String get_username();
    void set_username(String username);
    String show_special_vote();
    void vote(Film film);
    void vote_with_tickets(Film film);

}
