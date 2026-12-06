package jour02.ex10;

public class Employe {

    private final String matricule;
    private String nom;
    private String prenom;
    private int age;
    private final char sexe; // 'M' ou 'F'
    private String fonction;
    private double salaire;

    public Employe(String matricule, String nom, String prenom, int age, char sexe, String fonction, double salaire) {
        this.matricule = estTexteValide(matricule) ? matricule.trim().toUpperCase() : "INCONNU";
        this.nom = estTexteValide(nom) ? nom.trim() : "Inconnu";
        this.prenom = estTexteValide(prenom) ? prenom.trim() : "Inconnu";
        this.age = estAgeValide(age) ? age : 18;
        this.sexe = estSexeValide(sexe) ? Character.toUpperCase(sexe) : 'M';
        this.salaire = estSalaireValide(salaire) ? salaire : 0.0;
        this.fonction = estTexteValide(fonction) ? fonction.trim() : "Non définie";
    }

    public String getMatricule() {
        return matricule;
    }

    public String getNom() {
        return nom;
    } 

    public String getPrenom() {
        return prenom;
    }

    public int getAge() {
        return age;
    }

    public char getSexe() {
        return sexe;
    }

    public String getFonction() {
        return fonction;
    }

    public double getSalaire() {
        return salaire;
    }

    public boolean changerFonction(String nouvelleFonction) {
        if (!estTexteValide(nouvelleFonction)) {
            return false;
        }
        this.fonction = nouvelleFonction.trim();
        return true;
    }

    public void feterAnniversaire() {
        this.age++;
    }

    public static boolean estTexteValide(String texte) {
        return texte != null && !texte.trim().isEmpty();
    }

    public static boolean estAgeValide(int age) {
        return age >= 18 && age <= 75;
    }

    public static boolean estSexeValide(char sexe) {
        char s = Character.toUpperCase(sexe);
        return s == 'M' || s == 'F';
    }

    public static boolean estSalaireValide(double salaire) {
        return salaire >= 0;
    }
    
    @Override
    public String toString() {
        return "Employé [matricule=" + matricule + ", nom=" + nom + ", prénom=" + prenom + ", âge=" + age + ", sexe=" + sexe + ", fonction=" + fonction + ", salaire=" + salaire + "]";
    }
}
