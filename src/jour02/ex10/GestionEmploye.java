package jour02.ex10;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GestionEmploye {
    private final Map<String,Employe> employesParMatricule = new HashMap<>();

    public boolean ajouterEmploye (Employe employe) {
        if (employe == null) {
            return false;
        }
        String cle = employe.getMatricule().toUpperCase();
        if (employesParMatricule.containsKey(cle)) {
            return false;
        }
        employesParMatricule.put(cle, employe);
        return true;
    }

    public Employe rechercherParMatricule(String matricule) {
        if (!Employe.estTexteValide(matricule)) {
            return null;
        }
        return employesParMatricule.get(matricule.trim().toUpperCase());
    }

    public boolean modifierFonction(String matricule, String nouvelleFonction) {
        Employe emp = rechercherParMatricule(matricule);
        if (emp == null) {
            return false;
        }
        return emp.changerFonction(nouvelleFonction);
    }

    public boolean retirerEmploye(String matricule) {
        if (!Employe.estTexteValide(matricule)) {
            return false;
        }
        return employesParMatricule.remove(matricule.trim().toUpperCase()) != null;
    }

    public int getEffectifTotal() {
        return employesParMatricule.size();
    }

    public List<Employe> listerEmployes() {
        return new ArrayList<>(employesParMatricule.values());
    }
    
}