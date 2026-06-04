public class ClassicalWork extends Work {
    private String voiceRequirements; // naprimer "soprano + tenor"

    public ClassicalWork(String title, String creationDate, String voiceRequirements) {
        super(title, creationDate);
        this.voiceRequirements = voiceRequirements;
    }

    public String getVoiceRequirements() { return voiceRequirements; }
    public void setVoiceRequirements(String s) { this.voiceRequirements = s; }

    @Override
    public String getGenre() { return "classical"; }

    @Override
    public boolean isClassical() { return true; }

    @Override
    public void print() {
        super.print();
        System.out.println("    Voice requirements: " + voiceRequirements);
    }
}