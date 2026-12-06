package jour03.ex11;

public class ChaineInverse {
    private String chaineValue;

    public String getChaineValue() {
        return chaineValue;
    }

    public void setChaineValue(String chaineValue) {
        this.chaineValue = chaineValue;
    }

    public ChaineInverse(String chaine) {
        this.chaineValue = chaine;
    }

    public String inverseChaine(String s) {
        String resultat = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            resultat += s.charAt(i);
        }
        return resultat;
    }
  
    public static String ChaineInverseStat(String s) {
        String resultat = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            resultat += s.charAt(i);
        }
        return resultat;
    }

    public void imprimeChaine() {
        System.out.println((this.chaineValue));
    }

    public void imprimeChaine(String s) {
        System.out.println(s);
    }
}
