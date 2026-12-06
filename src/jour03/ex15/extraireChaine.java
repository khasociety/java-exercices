package jour03.ex15;


import jour03.ex14.RechercheChaine;

public class extraireChaine {
     
    	public static int extraireSousChaine (String chaine, String sousChaine)
	{
		if (chaine == null || sousChaine == null || sousChaine.isEmpty()) 
		{
            return 0;
        }

        int compteur = 0;
        int tailleSousChaine = sousChaine.length();
		
        for (int index = 0; index <= (chaine.length() - tailleSousChaine); index++) 
        {
            if (chaine.charAt(index) == sousChaine.charAt(0)) 
            {
                String portion = chaine.substring(index, index + tailleSousChaine);
                
                if (RechercheChaine.trouveChaine(portion, sousChaine)) 
                {
                    compteur++;    
                    index += tailleSousChaine - 1;
                }
            }
        }
        
        return compteur;
	}
	
	public static int [] extraireChiffres (String s)
	{
		if (s == null || s.isEmpty()) 
		{
            return new int[0];
        }

        int nbChiffres = 0;
        for (int i = 0; i < s.length(); i++) 
        {
            if (Character.isDigit(s.charAt(i))) 
            {
                nbChiffres++;
            }
        }
        
        int[] chiffres = new int[nbChiffres];
        int j = 0;
        for (int i = 0; i < s.length(); i++) 
        {
            char c = s.charAt(i);
            if (Character.isDigit(c)) 
            {
                chiffres[j] = Character.getNumericValue(c);
                j++;
            }
        }
        
        return chiffres;
	}

}
