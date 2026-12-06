package jour02.ex10;

public class TestEmploye {

    public static void main(String[] args) {
        Employe emp1 = new Employe("E001", "Modou", "Diop", 30, 'M', "Développeur", 3500.0);
        Employe emp2 = new Employe("E002", "Fallou", "Sarr", 28, 'F', "Designer", 3200.0);
        Employe emp3 = new Employe("E003", "Sidy", "Fall", 35, 'M', "Manager", 4500.0);

        System.out.println(emp1);
        System.out.println(emp2);
        System.out.println(emp3);

        emp1.feterAnniversaire();
        emp2.changerFonction("Lead Designer");

        System.out.println("\nAprès les modifications :");
        System.out.println(emp1);
        System.out.println(emp2);
        System.out.println(emp3);
    }

}
