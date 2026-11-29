package jour01.ex02;

import java.util.Scanner;

public class TestTriangle {

    private static final int MIN = 3;
    private static final int MAX = 10;
    private static final int ESSAIS_MAX = 3;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int taille = demanderTaille(sc);
        if (taille == -1) {
            System.err.println("Trop d'essais. Fin du programme.");
            System.exit(0);
        }
        System.out.println("Vous avez choisi de dessiner un triangle dont le côté mesure "
                + taille + " lignes");

        System.out.print("Donner le choix de l'orientation (0 = bas, 1 = haut) : ");
        String choix = sc.nextLine().trim();

        DessineTriangle triangle = new DessineTriangle();
        if (choix.equals("1")) {
            System.out.println("Le programme dessine un triangle orienté vers le haut :");
            triangle.dessineTriangleHaut(taille);
        } else if (choix.equals("0")) {
            System.out.println("Le programme dessine un triangle orienté vers le bas :");
            triangle.dessineTriangleBas(taille);
        } else {
            System.err.println("Orientation invalide : tapez 0 ou 1.");
            System.exit(1);
        }
        System.out.println("Merci d'avoir dessiné ce triangle.");
    }

    /**
     * Demande la taille avec 3 essais maximum.
     * @return la taille valide, ou -1 si les 3 essais sont épuisés
     */
    private static int demanderTaille(Scanner sc) {
        for (int essai = 1; essai <= ESSAIS_MAX; essai++) {
            System.out.print("Donner la taille du triangle : ");
            String ligne = sc.nextLine().trim();
            try {
                int taille = Integer.parseInt(ligne);
                if (taille >= MIN && taille <= MAX) {
                    return taille;
                }
                System.err.println("La taille doit être comprise entre " + MIN + " et " + MAX
                        + " (essais restants : " + (ESSAIS_MAX - essai) + ").");
            } catch (NumberFormatException e) {
                System.err.println("Ce n'est pas un entier : \"" + ligne
                        + "\" (essais restants : " + (ESSAIS_MAX - essai) + ").");
            }
        }
        return -1;
    }
}