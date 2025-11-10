public class Profesor extends Osoba{
    private String  kolegij;

    public Profesor(String firstName, String lastName, String sex, int age, String kolegij) {
        super(firstName, lastName, sex, age);
        this.kolegij = kolegij;
    }

    @Override
    public String predstavljanje() {
        return super.predstavljanje() + ", Kolegij: " + kolegij;
    }

    @Override
    public void dohvatiOpisUloge() {
        System.out.printf("Ja sam profesor: %s %s i predajem %s.%n", super.getFirstName(), super.getLastName(), kolegij);
    }
}
