package jour02.ex08;
import jour02.ex08.model.Produit;
import jour02.ex08.service.GestionStock;
import jour02.ex08.util.Lecteur;
import jour02.ex08.util.Menu;
public class Main {
    public static void main(String[] args) {
        GestionStock gestion = new GestionStock();
        gestion.ajouterProduit(new Produit("PRD-01", "Clavier mecanique", "Peripheriques", 25000.0, 12, 5));
        gestion.ajouterProduit(new Produit("PRD-02", "Ecran 24 pouces", "Moniteurs", 95000.0, 3, 4));
        gestion.ajouterProduit(new Produit("PRD-03", "Cable HDMI 2m", "Accessoires", 3500.0, 25, 10));

        Lecteur lecteur = new Lecteur();
        Menu menu = new Menu(gestion, lecteur);
        menu.demarrer();
    }
}