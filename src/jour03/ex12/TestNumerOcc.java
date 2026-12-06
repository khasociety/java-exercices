package jour03.ex12;

public class TestNumerOcc {
    public static void main(String[] args) {
        String chaine = "java?";
        char caractere = 'a';

        int nbOcc = NumberOcc.getNbOcc(chaine, caractere);
        System.out.println("Le caractere '" + caractere + "' apparait " + nbOcc
                + " fois dans \"" + chaine + "\".");
        NumberOcc.afficheNbOcc();

        String chaineVoy = "Bonjour, comment ça va ?";
        int nbVoy = NumberOcc.getNbVoy(chaineVoy);
        System.out.println("Le nombre de voyelles dans \"" + chaineVoy + "\" est : " + nbVoy);
        NumberOcc.afficheNbVoy();
    }
}
