package jour01.ex03;
import java.util.Scanner;

public class TestSerieHarmonique 
{
    static final int ESSAI_MAX = 5;
    public static void main(String[] args) 
    {
        Scanner clavier = new Scanner(System.in);
        int n, nbr_essai=1;

        do
        {
            System.out.println("donner un entier: ");
            n = clavier.nextInt();

           if (SerieHarmonique.checkEntier(n))
           {
                SerieHarmonique.afficherSomme(n);
                break;
           }
           else
           {
                System.out.println("le nombre n'est pas valide! (essai " + nbr_essai + ")");
           }
           nbr_essai++;

        }while(nbr_essai < ESSAI_MAX);
    }
}
