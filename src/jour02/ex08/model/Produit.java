package jour02.ex08.model;

public class Produit {
    private final String id;
    private String nom;
    private String categorie;
    private double prixUnitaire;
    private int quantite;
    private int seuilAlerte;

    public Produit(String id, String nom, String categorie, double prixUnitaire, int quantite, int seuilAlerte)
     {
        if (prixUnitaire < 0 || quantite < 0 || seuilAlerte < 0) {
            throw new IllegalArgumentException("Les valeurs numériques ne peuvent pas être négatives.");
        }
        this.id = id.trim();
        this.nom = nom.trim();
        this.categorie = categorie.trim();
        this.prixUnitaire = prixUnitaire;
        this.quantite = quantite;
        this.seuilAlerte = seuilAlerte;
    }

    public String getId() { return id;}

    public String getNom() {return nom;}

    public String getCategorie() {return categorie; }

    public double getPrixUnitaire() { return prixUnitaire; }

    public int getQuantite() {return quantite;}

    public int getSeuilAlerte() { return seuilAlerte;}

    public void setPrixUnitaire(double prixUnitaire) {
        if (prixUnitaire < 0) {
            throw new IllegalArgumentException("Le prix unitaire doit être positif ou nul.");
        }
        this.prixUnitaire = prixUnitaire;
    }

    public void setSeuilAlerte(int seuilAlerte) {
        if (seuilAlerte < 0) {
            throw new IllegalArgumentException("Le seuil d'alerte doit être positif ou nul.");
        }
        this.seuilAlerte = seuilAlerte;
    }

    public void ajouterStock(int qte) {
        if (qte <= 0) {
            throw new IllegalArgumentException("La quantité à ajouter doit être supérieure à 0.");
        }
        this.quantite += qte;
    }

    public void retirerStock(int qte) {
        if (qte <= 0) {
            throw new IllegalArgumentException("La quantité à retirer doit être supérieure à 0.");
        }
        if (qte > this.quantite) {
            throw new IllegalStateException("Stock insuffisant (" + this.quantite + " disponible).");
        }
        this.quantite -= qte;
    }

    public boolean estEnAlerte() {
        return this.quantite <= this.seuilAlerte;
    }

    public double getValeurStock() {
        return this.prixUnitaire * this.quantite;
    }
    
    public String toString() {
        String statut = estEnAlerte() ? "ALERTE" : "OK";
        return String.format(
            "%-10s | %-22s | %-15s | %10.2f | %6d | %6d | %-6s",
            id, nom, categorie, prixUnitaire, quantite, seuilAlerte, statut
        );
    }
}