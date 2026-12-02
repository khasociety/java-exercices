package jour02.ex08.util;
import java.util.Scanner;
import jour02.ex08.service.GestionStock;

public class Lecteur{
    private final Scanner scanner;

    public Lecteur() {
        this.scanner = new Scanner(System.in);
    }

    public String lireTexte(String invite) {
        // chaine non vide
        while (true) {
            System.out.print(invite);
            String ligne = scanner.nextLine().trim();
            if (!ligne.isEmpty()) {
                return ligne;
            }
            System.out.println("Veuillez saisir une valeur non vide.");
        }
    }
       

    public int lireEntier(String invite) {
        while (true) {
            String ligne = lireTexte(invite);
            try {
                return Integer.parseInt(ligne);
            } catch (NumberFormatException e) {
                System.out.println("Veuillez saisir un nombre entier valide.");
            }
        }
    }

    public double lireDouble(String invite) {
        while (true) {
            String ligne = lireTexte(invite).replace(',', '.');
            try {
                return Double.parseDouble(ligne);
            } catch (NumberFormatException e) {
                System.out.println("Veuillez saisir un montant numerique valide.");
            }
        }
    }
    // Lire id valide (non vide) et unique
    public String lireId(String invite) {
        while (true) {
            String id = lireTexte(invite);
            if (!id.isEmpty()) {
                return id;
            }
            System.out.println("L'ID ne peut pas être vide.");
        }
    }
    // Verifier si l'ID est unique
    public String lireIdUnique(String invite, GestionStock gestion) {
        while (true) {
            String id = lireId(invite);
            if (gestion.trouverParId(id) == null) {
                return id;
            }
            System.out.println("Un produit avec cet ID existe déjà. Veuillez saisir un ID unique.");
        }
    }
    public void fermer() {
        scanner.close();
    }
}