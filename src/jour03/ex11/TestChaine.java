package jour03.ex11;
import java.util.Scanner;
public class TestChaine 
{

	public static void main(String[] args) 
	{
		
		Scanner clavier = new Scanner(System.in);
		
		System.out.print("saisir une chaine > ");
		String chaine = clavier.nextLine();
		
		ChaineInverse x = new ChaineInverse();
		x.inverseChaine(chaine);
		x.imprimeChaine();
		
		ChaineInverseStat.inverseChaine(chaine);
		ChaineInverseStat.imprimeChaine();
		
		clavier.close();
	}
}