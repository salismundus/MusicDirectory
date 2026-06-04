public class PopularWork extends Work {
    private String genre; // jazz / pop / rock

    public PopularWork(String title, String creationDate, String genre) {
        super(title, creationDate);
        this.genre = genre;
    }

    public void setGenre(String genre) { this.genre = genre; }

    @Override
    public String getGenre() { return genre; }

    @Override
    public boolean isClassical() { return false; }
}
