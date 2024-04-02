package CATEGORY;

public class Action extends Film implements Votes{
    public void add_title(String title) {
        super.add_title(title + " (Action)");
    }
}
