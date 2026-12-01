package jour02.ex07;
import jour02.ex06.Point;

public class Cercle {
 

    private Point centre;
    private double rayon;

    public Cercle(Point centre, double rayon)
     {
        this.centre = centre;
        this.rayon = rayon;
    }

    public Point getCentre() 
    {
        return centre;
    }

    public double getRayon()
     {
        return rayon;
    }

    public void setCentre(Point centre) 
    {
        this.centre = centre;
    }

    public void setRayon(double rayon) 
    {
        this.rayon = rayon;
    }

    public double surface() 
    {
        return Math.PI * rayon * rayon;
    }

     public void affiche()
     {
        System.out.println("Cercle : centre = (" + centre.getX() + ", " + centre.getY() + "), rayon = " + rayon);
    }
    // Méthode pour afficher la surface du cercle
    public void imprime()
    {
        System.out.println("Surface du cercle : " + surface());
    }
}
