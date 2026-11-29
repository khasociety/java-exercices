package jour01.ex03;

public class SerieHarmonique {
    public static int sommeSerieHarmonique(int n){
        int somme = 0;
        for (int i = 1; i <= n; i++) {
            somme += 1.0 / i;
        }
        return somme;
    }
    
    // Affiche la somme de la série harmonique pour un entier n donné
    public static void afficherSomme(int n){
        double somme = 0.0;
        for (int i = 1; i <= n; i++) {
            somme += 1.0 / i;
        }
        System.out.println("La somme de la série harmonique pour n = " + n + " est : " + somme);
    }   

    // Vérifie si l'entier n est valide compris entre 1 et 100
    public static boolean checkEntier(int n){
        return n >= 1 && n <= 100;  
    }

}
