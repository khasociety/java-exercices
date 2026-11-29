package jour01.ex04;

import java.util.Scanner;

public class TestEquation {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            double a = lireDouble(sc, "a");
            double b = lireDouble(sc, "b");
            double c = lireDouble(sc, "c");
            new EquationSecondDegre(a, b, c).resoudre();
        }
    }

    private static double lireDouble(Scanner sc, String nom) {
        while (true) {
            System.out.print("Donner le coefficient " + nom + " : ");
            String ligne = sc.nextLine().trim();
            try {
                return Double.parseDouble(ligne);
            } catch (NumberFormatException e) {
                System.err.println("Ce n'est pas un nombre : \"" + ligne + "\".");
            }
        }
    }
}