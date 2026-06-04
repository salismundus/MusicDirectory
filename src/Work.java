import java.util.*;

public abstract class Work {
    private String title;
    private String creationDate; // "DD.MM.YYYY"
    private ArrayList<Poet> poets;
    private ArrayList<Composer> composers;

    public Work(String title, String creationDate) {
        this.title = title;
        this.creationDate = creationDate;
        this.poets = new ArrayList<Poet>();
        this.composers = new ArrayList<Composer>();
    }

    public String getTitle() { return title; }
    public String getCreationDate() { return creationDate; }
    public ArrayList<Poet> getPoets() { return poets; }
    public ArrayList<Composer> getComposers() { return composers; }

    public void setTitle(String s) { this.title = s; }
    public void setCreationDate(String s) { this.creationDate = s; }

    public void addPoet(Poet p) { poets.add(p); }
    public void addComposer(Composer c) { composers.add(c); }

    public abstract String getGenre(); // jazz/pop/rock/classical
    public abstract boolean isClassical();

    public void print() {
        String poetsText = "";
        for (int i = 0; i < poets.size(); i++) {
            if (i > 0) poetsText = poetsText + ",";
            poetsText = poetsText + poets.get(i).getLastName();
        }
        String composersText = "";
        for (int i = 0; i < composers.size(); i++) {
            if (i > 0) composersText = composersText + ",";
            composersText = composersText + composers.get(i).getLastName();
        }
        System.out.println(title +
                " | Genre:" + getGenre() +
                " | Created:" + creationDate +
                " | Poets:[" + poetsText + "]" +
                " | Composers:[" + composersText + "]");
    }
}
