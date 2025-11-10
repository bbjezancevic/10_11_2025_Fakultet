public class Student extends Osoba{
    private int godinaStudija;

    public Student(String firstName, String lastName, String sex, int age, int godinaStudija) {
        super(firstName, lastName, sex, age);
        this.godinaStudija = godinaStudija;
    }

    @Override
    public String predstavljanje() {
        return super.predstavljanje() + ", Godina studija: " + godinaStudija;
    }

    @Override
    public void dohvatiOpisUloge() {
        System.out.printf("Ja sam student: %s %s i %d. sam godina.%n", super.getFirstName(), super.getLastName(), godinaStudija);
    }
}
