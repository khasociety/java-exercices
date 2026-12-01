package jour01.ex05;
import java.util.Scanner;
public class TestFactoriel {

    public static void main(String[] args) {

        // Damander à l'utilisateur de saisir un entier n 
        // l'entier doit être compris entre 0 et 20
        Scanner sc = new Scanner(System.in);
        int n = demanderEntier(sc);
        // Calculer la factorielle de n et l'afficher
        Factoriel.afficherFactoriel(n);
    }
    public static int demanderEntier(Scanner sc) {
        int n = -1;
        while (n < 0 || n > 20) {
            System.out.print("Donner un entier n (0 <= n <= 20) : ");
            String ligne = sc.nextLine().trim();
            try {
                n = Integer.parseInt(ligne);
                if (n < 0 || n > 20) {
                    System.err.println("L'entier doit être compris entre 0 et 20.");
                }
            } catch (NumberFormatException e) {
                System.err.println("Ce n'est pas un entier : \"" + ligne + "\".");
            }
        }
        return n;
    }
}
