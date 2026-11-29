package jour01.ex04;

public class EquationSecondDegre {

    public static void calculerEquation(double a, double b, double c) {
        if (a == 0) {
            System.out.println("Ce n'est pas une équation du second degré.");
            return;
        }

        double delta = b * b - 4 * a * c;

        if (delta < 0) {
            System.out.println("L'équation n'a pas de solution réelle.");
        } else if (delta == 0) {
            double x = -b / (2 * a);
            System.out.println("L'équation a une solution double : x = " + x);
        } else {
            double x1 = (-b - Math.sqrt(delta)) / (2 * a);
            double x2 = (-b + Math.sqrt(delta)) / (2 * a);
            System.out.println("L'équation a deux solutions réelles : x1 = " + x1 + ", x2 = " + x2);
        }
    }
}
