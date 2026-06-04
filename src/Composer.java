public class Composer extends Person {

    public Composer(String lastName, String firstName, String birthDate, String gender) {
        super(lastName, firstName, birthDate, gender);
    }

    @Override
    public String getKind() { return "composer"; }
}
