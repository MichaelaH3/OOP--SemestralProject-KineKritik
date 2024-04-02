package CATEGORY;

public class AnimatedFilm extends Film implements Votes{
    public void add_title(String title) {
        super.add_title(title + " (Animated film)");
    }
}
