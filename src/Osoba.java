public abstract class Osoba {
    private String firstName, lastName, sex;
    private int age;

    public Osoba(String firstName, String lastName, String sex, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.sex = sex;
        this.age = age;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String predstavljanje() {
        return "Ime: " + firstName + ", Prezime: " + lastName + ", Spol: " + sex + ", Dob: " + age;
    }

    public abstract void dohvatiOpisUloge();
}
