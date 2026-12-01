package jour02.ex07;
import jour02.ex06.Point;

public class TestCercle {
    
    public static void main(String[] args) 
    {
        // Création d'un point pour le centre du cercle
        Point centre = new Point(2, 3);
        
        // Création d'un cercle avec le centre et un rayon de 5
        Cercle cercle = new Cercle(centre, 5);
        
        // Affichage des informations du cercle
        cercle.affiche();
        
        // Affichage de la surface du cercle
        cercle.imprime();
    }
}
