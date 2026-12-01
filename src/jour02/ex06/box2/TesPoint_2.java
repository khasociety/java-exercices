package jour02.ex06.box2;

import jour02.ex06.Point;

public class TesPoint_2 {

    public static void main(String[] args) 
    {
        // Création d'un point avec les coordonnées (2, 3)
        Point p1 = new Point(2, 3);
        p1.affiche();
        // Création d'un point avec les meme coordonnées (2, 3) et une couleur (1)
        Point p2 = new Point(2, 3, (byte) 1);
        p2.affiche();
        // voire si les deux points coincident
        if (p1.coincide(p2)) {
            System.out.println("Les deux points coincident.");
        } else {
            System.out.println("Les deux points ne coincident pas.");
        }

    }

}
