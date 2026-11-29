package jour01.ex03;

public class SerieHarmonique {

    private static final int MIN = 1;
    private static final int MAX = 100;

    /** Calcule 1 + 1/2 + ... + 1/n. */
    public static double sommeSerieHarmonique(int n) {
        double somme = 0.0;
        for (int i = 1; i <= n; i++) {
            somme += 1.0 / i;
        }
        return somme;
    }

    public static void afficherSomme(int n) {
        System.out.println("La somme de la série harmonique pour n = " + n
                + " est : " + sommeSerieHarmonique(n));
    }

    /** Vrai si n est compris entre 1 et 100. */
    public static boolean checkEntier(int n) {
        return n >= MIN && n <= MAX;
    }
}