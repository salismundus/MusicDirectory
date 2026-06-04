public class Singer extends Person {
    private String voice; // bass/bariton/tenor (M) ili soprano/kontralto (F)

    public Singer(String lastName, String firstName, String birthDate, String gender, String voice) {
        super(lastName, firstName, birthDate, gender);
        this.voice = voice;
    }

    public String getVoice() { return voice; }
    public void setVoice(String voice) { this.voice = voice; }

    @Override
    public String getKind() { return "singer"; }

    @Override
    public void print() {
        System.out.println(getLastName() + " " + getFirstName() +
                " | Born:" + getBirthDate() +
                " | Gender:" + getGender() +
                " | Voice:" + voice);
    }
}
