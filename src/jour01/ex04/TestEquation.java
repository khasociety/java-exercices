package jour01.ex04;
import java.util.Scanner;

public class TestEquation {

    public static void main(String[] args) {
       // Damander les coefficients a, b et c à l'utilisateur
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrez le coefficient a : ");
        double a = scanner.nextDouble();
        System.out.print("Entrez le coefficient b : ");
        double b = scanner.nextDouble();
        System.out.print("Entrez le coefficient c : ");
        double c = scanner.nextDouble();

        // Calculer et afficher les solutions de l'équation du second degré
        EquationSecondDegre.calculerEquation(a, b, c);
    }

}
