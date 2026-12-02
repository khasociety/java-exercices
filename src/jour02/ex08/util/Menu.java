package jour02.ex08.util;
import jour02.ex08.model.Produit;
import jour02.ex08.service.GestionStock;
import java.util.List;


public class Menu{
    private final GestionStock gestion;
    private final Lecteur lecteur;

    public Menu(GestionStock gestion, Lecteur lecteur) {
        this.gestion = gestion;
        this.lecteur = lecteur;
    }

    public void demarrer() {
        boolean actif = true;
        while (actif) {
            afficherOptions();
            int choix = lecteur.lireEntier("Votre choix : ");
            actif = traiterChoix(choix);
            System.out.println();
        }
        lecteur.fermer();
    }

    private void afficherOptions() {
        System.out.println("=== GESTION DE STOCKS ===");
        System.out.println("1. Ajouter un produit");
        System.out.println("2. Lister tous les produits");
        System.out.println("3. Enregistrer une entree de stock");
        System.out.println("4. Enregistrer une sortie de stock");
        System.out.println("5. Rechercher un produit (nom / categorie)");
        System.out.println("6. Voir les alertes de stock bas");
        System.out.println("7. Valeur totale du stock");
        System.out.println("8. Supprimer un produit");
        System.out.println("0. Quitter");
    }

    private boolean traiterChoix(int choix) {
        try {
            switch (choix) {
                case 1 -> ajouterProduit();
                case 2 -> afficherListe(gestion.listerTous(), "INVENTAIRE COMPLET");
                case 3 -> enregistrerMouvement(true);
                case 4 -> enregistrerMouvement(false);
                case 5 -> rechercherProduit();
                case 6 -> afficherListe(gestion.listerAlertes(), "PRODUITS SOUS SEUIL D'ALERTE");
                case 7 -> System.out.printf("Valeur totale du stock : %.2f%n", gestion.calculerValeurTotale());
                case 8 -> supprimerProduit();
                case 0 -> {
                    System.out.println("Fermeture de l'application.");
                    return false;
                }
                default -> System.out.println("Choix invalide.");
            }
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        return true;
    }

    private void ajouterProduit() {
        String id = lecteur.lireIdUnique("ID produit : ", gestion);
        String nom = lecteur.lireTexte("Nom : ");
        String categorie = lecteur.lireTexte("Categorie : ");
        double prix = lecteur.lireDouble("Prix unitaire : ");
        int qte = lecteur.lireEntier("Quantite initiale : ");
        int seuil = lecteur.lireEntier("Seuil d'alerte : ");

        gestion.ajouterProduit(new Produit(id, nom, categorie, prix, qte, seuil));
        System.out.println("Produit ajoute avec succes.");
    }

    private void enregistrerMouvement(boolean estEntree) {
        String id = lecteur.lireTexte("ID produit : ");
        int qte = lecteur.lireEntier(estEntree ? "Quantite a ajouter : " : "Quantite a retirer : ");

        if (estEntree) {
            gestion.entreeStock(id, qte);
            System.out.println("Entree enregistree.");
        } else {
            gestion.sortieStock(id, qte);
            System.out.println("Sortie enregistree.");
        }
    }

    private void rechercherProduit() {
        String motCle = lecteur.lireTexte("Mot-cle (nom ou categorie) : ");
        afficherListe(gestion.rechercherParNom(motCle), "RESULTATS DE RECHERCHE");
    }

    private void supprimerProduit() {
        String id = lecteur.lireTexte("ID du produit a supprimer : ");
        if (gestion.supprimerProduit(id)) {
            System.out.println("Produit supprime.");
        } else {
            System.out.println("Aucun produit trouve avec cet ID.");
        }
    }

    private void afficherListe(List<Produit> liste, String titre) {
        System.out.println("--- " + titre + " ---");
        if (liste.isEmpty()) {
            System.out.println("Aucun element a afficher.");
            return;
        }
        System.out.printf(
            "%-10s | %-22s | %-15s | %10s | %6s | %6s | %-6s%n",
            "ID", "NOM", "CATEGORIE", "PRIX UNIT.", "QTE", "SEUIL", "ETAT"
        );
        System.out.println("-".repeat(87));
        for (Produit p : liste) {
            System.out.println(p);
        }
    }
}