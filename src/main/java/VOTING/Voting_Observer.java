package VOTING;

import CATEGORY.Film;
import CATEGORY.Votes;

public interface Voting_Observer<T extends Film & Votes> {
    void updateVotes(T movie);
    String displayWinner();
}
