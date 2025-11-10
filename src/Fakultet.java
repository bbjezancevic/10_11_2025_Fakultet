public class Fakultet {
    public static void main(String[] args) {
        Student pero = new Student("Petar", "Peric", "musko", 22, 4);
        Student ana = new Student("Ana", "Anic", "zensko", 20, 2);
        Profesor ante = new Profesor("Ante", "Antic", "musko", 42, "Matematika");
        Profesor sanja = new Profesor("Sanja", "Sanjic", "zensko", 36, "Hrvatski jezik");

        System.out.println(pero.predstavljanje());
        System.out.println(ana.predstavljanje());
        System.out.println(ante.predstavljanje());
        System.out.println(sanja.predstavljanje());
        pero.dohvatiOpisUloge();
        ana.dohvatiOpisUloge();
        ante.dohvatiOpisUloge();
        sanja.dohvatiOpisUloge();
    }
}
