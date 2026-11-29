package jour01.ex02;

public class DessineTriangle {

    // Dessine un triangle dirigé vers le bas (m lignes, de m étoiles à 1). 
    public void dessineTriangleBas(int m) {
        verifierTaille(m);
        for (int i = m; i >= 1; i--) {
            dessineLigne(i);
        }
    }

    //  Dessine un triangle dirigé vers le haut (n lignes, de 1 étoile à n) 
    public void dessineTriangleHaut(int n) {
        verifierTaille(n);
        for (int i = 1; i <= n; i++) {
            dessineLigne(i);
        }
    }

    // Affiche une ligne de nbEtoiles étoiles séparées par un espace. 
    private void dessineLigne(int nbEtoiles) {
        for (int j = 1; j <= nbEtoiles; j++) {
            System.out.print("* ");
        }
        System.out.println();
    }

    private void verifierTaille(int taille) {
        if (taille < 3 || taille > 10) {
            throw new IllegalArgumentException("La taille doit être comprise entre 3 et 10 : " + taille);
        }
    }
}