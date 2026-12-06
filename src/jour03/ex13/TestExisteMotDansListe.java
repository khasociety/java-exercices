package jour03.ex13;

public class TestExisteMotDansListe {

    public static void main(String[] args) {
        String[] liste = {"Pomme", "Salut", "Basse", "Fatou"};
        String mot1 = "Salut";
        String mot2 = "Morning";

        if (ExisteMotDansListe.existeDans(mot1, liste)) {
            System.out.println("Le mot \"" + mot1 + "\" existe dans la liste.");
        } else {
            System.out.println("Le mot \"" + mot1 + "\" n'existe pas dans la liste.");
        }
        if (ExisteMotDansListe.existeDans(mot2, liste)) {
            System.out.println("Le mot \"" + mot2 + "\" existe dans la liste.");
        } else {
            System.out.println("Le mot \"" + mot2 + "\" n'existe pas dans la liste.");
        }
        
    }

}
