package jour03.ex14;

public class TestRechercheChaine {

    public static void main(String[] args) {
        String chaine = "L'informatique est un domaine fascinant.";
        String chainerecherche1 = "informatique";
        String chainerecherche2 = "au revoir";

        if (RechercheChaine.trouveChaine(chaine, chainerecherche1)) {
            System.out.println(chaine + " contient " + chainerecherche1);
        } else {
            System.out.println(chaine + " ne contient pas " + chainerecherche1);
        }
        if (RechercheChaine.trouveChaine(chaine, chainerecherche2)) {
            System.out.println(chaine + " contient " + chainerecherche2);
        } else {
            System.out.println(chaine + " ne contient pas " + chainerecherche2);
        }

    }

}
