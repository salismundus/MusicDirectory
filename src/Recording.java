import java.util.*;

public class Recording {
    private Work work;
    private ArrayList<Singer> performers;
    private String performanceDate; // "DD.MM.YYYY"

    public Recording(Work work, String performanceDate) {
        this.work = work;
        this.performers = new ArrayList<Singer>();
        this.performanceDate = performanceDate;
    }

    public Work getWork() { return work; }
    public ArrayList<Singer> getPerformers() { return performers; }
    public String getPerformanceDate() { return performanceDate; }

    public void setPerformanceDate(String s) { this.performanceDate = s; }
    public void addPerformer(Singer s) { performers.add(s); }

    public void print() {
        String singersText = "";
        for (int i = 0; i < performers.size(); i++) {
            if (i > 0) singersText = singersText + ",";
            singersText = singersText + performers.get(i).getLastName();
        }
        System.out.println("Recording: " + work.getTitle() +
                " | Genre:" + work.getGenre() +
                " | Performers:[" + singersText + "]" +
                " | Date:" + performanceDate);
    }
}
