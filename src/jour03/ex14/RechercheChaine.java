package jour03.ex14;

public class RechercheChaine {
  
    public static boolean trouveChaine(String chaine, String chainerecherche)
    {
        if (chaine == null || chainerecherche == null) {
            return false;
        }
        return chaine.contains(chainerecherche);
    }
}
