package jour03.ex15;

import java.util.Arrays;
import java.util.Scanner;

public class TestextraireChaine {

    public static void main(String[] args) 
    {
        Scanner clavier = new Scanner(System.in);

        System.out.print("saisir la chaîne principale > ");
        String chaine = clavier.nextLine();

        System.out.print("saisir la sous-chaîne à compter > ");
        String sousChaine = clavier.nextLine();

        int nbOccurrences = extraireChaine.extraireSousChaine(chaine, sousChaine);
        System.out.println("nombre d'occurrences de \"" + sousChaine + "\" : " + nbOccurrences);

        System.out.print("saisir une chaîne contenant des chiffres > ");
        String texteAvecChiffres = clavier.nextLine();

        int[] chiffresExtraits = extraireChaine.extraireChiffres(texteAvecChiffres);
        System.out.println("chiffres extraits : " + Arrays.toString(chiffresExtraits));

        clavier.close();
    }

}
