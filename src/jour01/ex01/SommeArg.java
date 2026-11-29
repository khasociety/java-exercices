package jour01.ex01;

public class SommeArg {

    public static void main(String[] args) {
        //Vérifier si des arguments ont été passés

        if (args.length < 2) {
            System.out.println("Deux arguments sont nécessaires.");
            return;
        }
        // convertir les deux arguments en entiers et calculer la somme
        int somme = 0;
        try {
            somme = Integer.parseInt(args[0]) + Integer.parseInt(args[1]);
        } catch (NumberFormatException e) {
            System.out.println("Arguments non valides.");
            return;
        }
        System.out.println("La somme des arguments est : " + somme);
    }

}
