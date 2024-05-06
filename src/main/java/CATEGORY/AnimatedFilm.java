package CATEGORY;

public class AnimatedFilm extends Film implements Votes{
    public void add_title(String title) {
        super.add_title(title + " (Animated film)");
    }
    public void add_Star(Star star) {
        super.add_Star(star);
    }
    @Override
    public boolean has_Star() {
        return super.has_Star();
    }
}
