package jour01.ex03;

import java.util.Scanner;

public class TestSerieHarmonique {
    private static final int ESSAIS_MAX = 5;

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = demanderN(sc);
            if (n == -1) {
                System.err.println("Trop d'essais. Fin du programme.");
                System.exit(0);
            }
            SerieHarmonique.afficherSomme(n);
        }
    }

    private static int demanderN(Scanner sc) {
        for (int essai = 1; essai <= ESSAIS_MAX; essai++) {
            System.out.print("Donner un entier n (1 <= n <= 100) : ");
            String ligne = sc.nextLine().trim();
            try {
                int n = Integer.parseInt(ligne);
                if (SerieHarmonique.checkEntier(n)) {
                    return n;
                }
                System.err.println("L'entier doit être compris entre 1 et 100"
                        + " (essais restants : " + (ESSAIS_MAX - essai) + ").");
            } catch (NumberFormatException e) {
                System.err.println("Ce n'est pas un entier : \"" + ligne
                        + "\" (essais restants : " + (ESSAIS_MAX - essai) + ").");
            }
        }
        return -1;
    }
}