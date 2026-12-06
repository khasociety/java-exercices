package jour02.ex09;

public class TestCompteBancaire {

    public static void main(String args[]) {
        CompteBancaire c = new CompteBancaire("Khadim", "", "SN001234", 50000);
        System.out.println("Affichage du compte bancaire :");
        c.affiche();
        c.deposer(20000);
        c.retirer(10000);
        c.retirer(100000); 
        System.out.println("Affichage du compte bancaire après les opérations :");
        c.affiche();
    }

}
