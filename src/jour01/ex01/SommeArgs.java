package jour01.ex01;

public class SommeArgs {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.err.println("Usage : java SommeArgs <entier1> <entier2>");
            System.exit(1);
        }
        try {
            int a = Integer.parseInt(args[0]);
            int b = Integer.parseInt(args[1]);
            System.out.println("La somme est : " + (a + b));
        } catch (NumberFormatException e) {
            System.err.println("Argument invalide : " + e.getMessage());
            System.exit(1);
        }
    }
}