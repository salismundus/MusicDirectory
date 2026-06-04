public abstract class Person {
    private String lastName;
    private String firstName;
    private String birthDate;  // "DD.MM.YYYY"
    private String gender;     // "M" / "F"

    public Person(String lastName, String firstName, String birthDate, String gender) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.birthDate = birthDate;
        this.gender = gender;
    }

    public String getLastName() { return lastName; }
    public String getFirstName() { return firstName; }
    public String getBirthDate() { return birthDate; }
    public String getGender() { return gender; }

    public void setLastName(String s) { this.lastName = s; }
    public void setFirstName(String s) { this.firstName = s; }
    public void setBirthDate(String s) { this.birthDate = s; }
    public void setGender(String s) { this.gender = s; }

    public abstract String getKind(); // singer / poet / composer

    public void print() {
        System.out.println(lastName + " " + firstName +
                " | Born:" + birthDate +
                " | Gender:" + gender +
                " | Kind:" + getKind());
    }
}
