package jour03.ex11;

public class ChaineInverse 
{
	private String  resultat = "";
	
	public String inverseChaine(String s)
	{
		for(int i = (s.length()-1); i >= 0; i--)
		{
			this.resultat += s.charAt(i);
		}
		return this.resultat;
	}
	
	public void imprimeChaine()
	{
		System.out.println("avec la methode d'instance > " + resultat);
	}
}