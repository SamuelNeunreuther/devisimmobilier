
package devisimmobilier.modele;

import java.util.ArrayList;

public class Immeuble extends Batiment{
    
    private final ArrayList<Niveau> niveauList = new ArrayList<>();
    
    public Immeuble(){
        super();
    }
    
    public Immeuble(String adresse){
        super(adresse);
    }
    
    //Uniquement pour load de la sauvegarde
    public Immeuble(int id){
        super(id);
    }
    
    public void addNiveau(Niveau niveau){
        if(niveau.getImmeuble() != null){
            throw new IllegalStateException("Ce niveau appartient deja a un immeuble...");
        }        
        this.niveauList.add(niveau);
        niveau.setImmeuble(this);
    }
    
    public void removeNiveau(Niveau niveau){
        if(niveau==null){
            throw new IllegalStateException("niveau null : erreur...");
            //pour eviter les erreurs de syntaxe
        }
        
        if(!this.niveauList.contains(niveau)){
            throw new IllegalStateException("Le niveau n'est pas dans cet immeuble...");
        }
        this.niveauList.remove(niveau);
        
        niveau.setImmeuble(null);
    }
    
    public int getEtage(Niveau niveau){
        if(niveau==null){
            throw new IllegalStateException("niveau null : erreur...");
            //pour eviter les erreurs de syntaxe
        }
        int i = this.niveauList.indexOf(niveau);
        
        if (i == -1){
            throw new IllegalStateException("Le niveau n'est pas dans cet immeuble...");
            //indexOf() return -1 si niveau n'est pas dans la liste
        }       
        return i;        
    }
    
    public int getNbNiveau(){
        return this.niveauList.size();
    }

    public ArrayList<Niveau> getNiveauList() {
        return niveauList;
    }
}
