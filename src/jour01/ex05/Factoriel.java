package jour01.ex05;

public class Factoriel {

    // Calcule la factorielle d'un entier n
    public static int factoriel(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("La factorielle n'est pas définie pour les entiers négatifs.");
        }
        int resultat = 1;
        for (int i = 2; i <= n; i++) {
            resultat *= i;
        }
        return resultat;
    }
    public static void afficherFactoriel(int n) {
        System.out.println("La factorielle de " + n + " est : " + factoriel(n));
    }
}
