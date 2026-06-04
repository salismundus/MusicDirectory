public class Poet extends Person {

    public Poet(String lastName, String firstName, String birthDate, String gender) {
        super(lastName, firstName, birthDate, gender);
    }

    @Override
    public String getKind() { return "poet"; }
}
