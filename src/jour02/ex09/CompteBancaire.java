package jour02.ex09;

public class CompteBancaire {

    private String prenom;
    private String nom;
    private String numero;
    private String sexe;
    private double solde;
    private double decouvert;
    
    public String getPrenom() {
    	return this.prenom;
    }
    public String getNom() {
    	return this.nom;
    }
    public String getNumero() {
    	return this.numero;
    }
    public String getSexe() {
    	return this.sexe;
    }
    public double getDecouvert() {
    	return this.decouvert;
    }
    public CompteBancaire(String prenom,String nom,String numero,double solde) {
    	this.prenom=prenom;
    	this.nom=nom;
    	this.numero=numero;
    	this.solde=solde;
    }
    public CompteBancaire(String prenom,String nom,String numero,double solde,double decouvert) {
    	this(prenom,nom,numero,solde);
    	this.decouvert=decouvert;
    }
    public boolean retirer(double montant) {
        if (montant <= 0) {
            return false;
        } else if (montant > this.solde) {
        	return false;
        } else {
            this.solde = this.solde - montant;
            return true;
        }
    }
    public boolean deposer(double montant) {
        if (montant >= 0) {
            solde = solde + montant;
            return true;
        } else {
            return false;
        }
    }
    public void affiche() {
        System.out.println("Titulaire : " + prenom + " " + nom);
        System.out.println("Numero    : " + numero);
        System.out.println("Solde     : " + solde);
    }

}
