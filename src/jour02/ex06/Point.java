package jour02.ex06;

public class Point {

    private double x;
    private double y;
    private byte couleur;

    public Point(double x, double y) 
    {
        this.x = x;
        this.y = y;
    }
   public Point(double x, double y, byte couleur) 
    {
       this(x, y);
       this.couleur = couleur;
    }
  public Point() 
    {
        this(0, 0);
    }

    public double getX() 
    {
        return x;
    }

    public double getY() 
    {
        return y;
    }

    public byte getCouleur() 
    {
        return couleur;
    }
    
    public void setX(double x) 
    {
        this.x = x;
    }

    public void setY(double y) 
    {
        this.y = y;
    }

    public void setCouleur(byte couleur) 
    {
        this.couleur = couleur;
    }

    // depace le point de dx et dy
    public void translater(double dx, double dy)
    {
        this.x += dx;
        this.y += dy;
    }
    // affiche les coordonnées du point et la couleur
    public void affiche()
    {
        System.out.println("Point(" + x + ", " + y + ", " + couleur + ")");
    }
    // verifier si deux points coïncident
    public boolean coincide(Point p)
    {
        return this.x == p.x && this.y == p.y;
    }

}
