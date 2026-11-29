package jour01.ex04;

public class EquationSecondDegre {

    private final double a, b, c;

    public EquationSecondDegre(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public void resoudre() {
        if (a == 0) {
            resoudrePremierDegre();
            return;
        }
        double delta = b * b - 4 * a * c;

        if (delta < 0) {
            System.out.println("Delta < 0 : pas de solution réelle.");
        } else if (delta == 0) {
            System.out.println("Delta = 0 : racine double x = " + (-b / (2 * a)));
        } else {
            double x1 = (-b - Math.sqrt(delta)) / (2 * a);
            double x2 = (-b + Math.sqrt(delta)) / (2 * a);
            System.out.println("Delta > 0 : x1 = " + x1 + ", x2 = " + x2);
        }
    }

    private void resoudrePremierDegre() {
        if (b != 0) {
            System.out.println("Équation du premier degré : x = " + (-c / b));
        } else if (c != 0) {
            System.out.println("Aucune solution.");
        } else {
            System.out.println("Infinité de solutions.");
        }
    }
}