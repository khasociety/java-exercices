package jour01.ex04;

   public class EquationSecondDegre {
    private double a;
    private double b;
    private double c;

    public EquationSecondDegre(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }
    public double calculerDiscriminant() {
        return b * b - 4 * a * c;
    }
    public double[] calculerRacines() {
        double delta = calculerDiscriminant();
        if (delta > 0) {
            double x1 = (-b - Math.sqrt(delta)) / (2 * a);
            double x2 = (-b + Math.sqrt(delta)) / (2 * a);
            return new double[]{x1, x2};
        } else if (delta == 0) {
            double x = -b / (2 * a);
            return new double[]{x};
        } else {
        	return new double[]{};
        }
    }
}