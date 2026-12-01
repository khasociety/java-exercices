package jour02.ex06;

public class TestPoint {

    public static void main(String[] args) 
    {
        Point p1 = new Point(2, 3);
        p1.affiche();
        
        Point p2 = new Point(4, 5, (byte) 1);
        p2.affiche();
        
        p1.translater(1, -1);
        p1.affiche();
        
        p2.setCouleur((byte) 2);
        p2.affiche();
    }
}
