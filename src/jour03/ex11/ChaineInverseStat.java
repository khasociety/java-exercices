package jour03.ex11;

public class ChaineInverseStat 
{	
	public static String resultat = "";
	
	public static String inverseChaine(String chaine)
	{	
		for(int i = (chaine.length()-1); i >= 0; i--)
		{
			resultat += chaine.charAt(i);
		}
		return resultat;
	}
	
	public static void imprimeChaine()
	{
		System.out.println("avec la methode static > " + resultat);
	}
}