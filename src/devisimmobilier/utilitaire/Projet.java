
package devisimmobilier.utilitaire;

import devisimmobilier.modele.Immeuble;
import devisimmobilier.modele.Maison;
import java.util.ArrayList;

public class Projet {
    
    private final ArrayList<Maison> maisonList;
    private final ArrayList<Immeuble> immeubleList;

    public Projet() {
        maisonList = new ArrayList<>();
        immeubleList = new ArrayList<>();
    }
    
    public void addMaison(Maison maison){
        maisonList.add(maison);
    }
    
    public void addImmeuble(Immeuble immeuble){
        immeubleList.add(immeuble);
    }
    
    public ArrayList<Maison> getMaisonList() {
        return maisonList;
    }

    public ArrayList<Immeuble> getImmeubleList() {
        return immeubleList;
    }
    
}
