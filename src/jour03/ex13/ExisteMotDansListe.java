package jour03.ex13;

public class ExisteMotDansListe {

    public static boolean existeDans(String mot, String[] liste) {
        if (mot == null || liste == null) {
            return false;
        }
        for (String element : liste) {
            if (mot.equals(element)) {
                return true;
            }
        }
        return false;
    }

}
