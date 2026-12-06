package jour01.ex04;
import java.util.Scanner;

public class TestEquation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Donnez a : ");
        double a = sc.nextDouble();
        while (a == 0) {
            System.out.print("a doit être différent de 0, redonnez a : ");
            a = sc.nextDouble();
        }
        
        System.out.print("Donnez b : ");
        double b = sc.nextDouble();
 
        System.out.print("Donnez c : ");
        double c = sc.nextDouble();
        
        EquationSecondDegre eq = new EquationSecondDegre(a, b, c);
 
        double[] racines=eq.calculerRacines();
        
        if(racines.length==0) {
        	System.out.println("Il n'y a pas de solution reele pour votre equation");
        }
        else if(racines.length==1) {
        	System.out.println("Il existe une solution double "+racines[0]);
        }
        else if(racines.length==2) {
        	System.out.println("Il existe deux solutions x1="+racines[0]+" et x2="+racines[1]);
        }
        sc.close();
    }
}