package jour03.ex11;

public class TestChaine {

    public static void main(String[] args) {
        ChaineInverse chaine = new ChaineInverse("Bonjour");
        chaine.imprimeChaine();
        chaine.imprimeChaine(chaine.inverseChaine(chaine.getChaineValue()));
       // Utilisation de la méthode statique
      chaine.imprimeChaine(ChaineInverse.ChaineInverseStat("Khadim"));
    }
}

