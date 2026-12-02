package jour02.ex08.service;

import java.util.ArrayList;
import java.util.List;
import jour02.ex08.model.Produit;


public class GestionStock {
    
    private final List<Produit> produits = new ArrayList<>();

    public void ajouterProduit(Produit produit) {
        if (trouverParId(produit.getId()) != null) {
            throw new IllegalArgumentException("Un produit avec l'ID '" + produit.getId() + "' existe déjà.");
        }
        produits.add(produit);
    }

    public Produit trouverParId(String id) {
        String cible = id.trim();
        for (Produit p : produits) {
            if (p.getId().equalsIgnoreCase(cible)) {
                return p;
            }
        }
        return null;
    }

    public List<Produit> rechercherParNom(String motCle) {
        String filtre = motCle.trim().toLowerCase();
        List<Produit> resultats = new ArrayList<>();

        for (Produit p : produits) {
            String nom = p.getNom().toLowerCase();
            String categorie = p.getCategorie().toLowerCase();
            if (nom.contains(filtre) || categorie.contains(filtre)) {
                resultats.add(p);
            }
        }
        return resultats;
    }

    public void entreeStock(String id, int quantite) {
        Produit p = trouverParId(id);
        if (p == null) {
            throw new IllegalArgumentException("Produit introuvable : " + id);
        }
        p.ajouterStock(quantite);
    }

    public void sortieStock(String id, int quantite) {
        Produit p = trouverParId(id);
        if (p == null) {
            throw new IllegalArgumentException("Produit introuvable : " + id);
        }
        p.retirerStock(quantite);
    }

    public boolean supprimerProduit(String id) {
        String cible = id.trim();
        for (int i = 0; i < produits.size(); i++) {
            if (produits.get(i).getId().equalsIgnoreCase(cible)) {
                produits.remove(i);
                return true;
            }
        }
        return false;
    }

    public List<Produit> listerTous() {
        return new ArrayList<>(produits);
    }

    public List<Produit> listerAlertes() {
        List<Produit> alertes = new ArrayList<>();
        for (Produit p : produits) {
            if (p.estEnAlerte()) {
                alertes.add(p);
            }
        }
        return alertes;
    }

    public double calculerValeurTotale() {
        double total = 0.0;
        for (Produit p : produits) {
            total += p.getValeurStock();
        }
        return total;
    }
}