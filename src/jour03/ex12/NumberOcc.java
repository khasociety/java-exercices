package jour03.ex12;

public class NumberOcc {
    private static String ChaineOcc;
    private static char Caractere;
    private static int NbOcc;
    private static String ChaineVoy;
    private static int NbVoy;

    public static int getNbOcc(String s, char c) {
        if (s == null) {
            ChaineOcc = null;
            Caractere = c;
            NbOcc = 0;
            return 0;
        }

        int compteur = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == c) {
                compteur++;
            }
        }

        ChaineOcc = s;
        Caractere = c;
        NbOcc = compteur;
        return compteur;
    }

    public static void afficheNbOcc() {
        System.out.println(
            "Caractere : " + Caractere + "\nNombre D'occurrences : " + NbOcc
                + "\nChaine" + ChaineOcc + "\"."
        );
    }


    public static int getNbVoy(String chaine) {
        if (chaine == null) {
            ChaineVoy = null;
            NbVoy = 0;
            return 0;
        }

        int compteur = 0;
        int longueur = chaine.length();
        for (int i = 0; i < longueur; i++) {
            if (estVoyelle(chaine.charAt(i))) {
                compteur++;
            }
        }

        ChaineVoy = chaine;
        NbVoy = compteur;
        return compteur;
    }

    public static void afficheNbVoy() {
        System.out.println(
            "Nombre de voyelles dans \"" + ChaineVoy + "\" : " + NbVoy
        );
    }

    private static boolean estVoyelle(char c) {
        char min = Character.toLowerCase(c);
        return min == 'a' || min == 'e' || min == 'i' || min == 'o' || min == 'u' || min == 'y';
    }
}

