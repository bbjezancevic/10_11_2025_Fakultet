import java.util.Scanner;

public class Fakultet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Koliko studenata zelite unijeti?");
        int studenata = Integer.parseInt(sc.nextLine());
        System.out.println("Koliko profesora zelite unijeti?");
        int profesora = Integer.parseInt(sc.nextLine());
        Student[] studenti = new Student[studenata];
        Profesor[] profesori = new Profesor[profesora];

        for (int i = 0; i < studenata; i++) {
            System.out.printf("Unesite podatke %d. studenta: %n", i + 1);
            System.out.println("Ime: ");
            String ime = sc.nextLine();
            System.out.println("Prezime: ");
            String prezime = sc.nextLine();
            System.out.println("Spol: ");
            String spol = sc.nextLine();
            System.out.println("Dob: ");
            int dob = Integer.parseInt(sc.nextLine());
            System.out.println("Godina studija: ");
            int godina = Integer.parseInt(sc.nextLine());

            studenti[i] = new Student(ime, prezime, spol, dob, godina);
        }

        for (int i = 0; i < profesora; i++) {
            System.out.printf("Unesite podatke %d. profesora: %n", i + 1);
            System.out.println("Ime: ");
            String ime = sc.nextLine();
            System.out.println("Prezime: ");
            String prezime = sc.nextLine();
            System.out.println("Spol: ");
            String spol = sc.nextLine();
            System.out.println("Dob: ");
            int dob = Integer.parseInt(sc.nextLine());
            System.out.println("Kolegij koji predaje: ");
            String kolegij = sc.nextLine();

            profesori[i] = new Profesor(ime, prezime, spol, dob, kolegij);
        }

        for (Profesor profesor : profesori) {
            System.out.println(profesor.predstavljanje());
            profesor.dohvatiOpisUloge();
        }

        for (Student student : studenti) {
            System.out.println(student.predstavljanje());
            student.dohvatiOpisUloge();
        }

//        Student pero = new Student("Petar", "Peric", "musko", 22, 4);
//        Student ana = new Student("Ana", "Anic", "zensko", 20, 2);
//        Profesor ante = new Profesor("Ante", "Antic", "musko", 42, "Matematika");
//        Profesor sanja = new Profesor("Sanja", "Sanjic", "zensko", 36, "Hrvatski jezik");
//
//        System.out.println(pero.predstavljanje());
//        System.out.println(ana.predstavljanje());
//        System.out.println(ante.predstavljanje());
//        System.out.println(sanja.predstavljanje());
//        pero.dohvatiOpisUloge();
//        ana.dohvatiOpisUloge();
//        ante.dohvatiOpisUloge();
//        sanja.dohvatiOpisUloge();
    }
}
