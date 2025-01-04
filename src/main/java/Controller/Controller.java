
package Controller;

import model.Bouquet;
import model.Panier;
import model.PanierVideException;

public class Controller extends Observable {
    private final Panier m_panier;
    
    public Controller(Panier p){
        m_panier = p;
    }
    public void ajouter(Bouquet b){
        m_panier.ajouterBouquet(b);
        this.notifie(m_panier);
    }
    public void enlever(){
        try{
            m_panier.supprimerBouquet();
            this.notifie(m_panier);
        }catch(PanierVideException e){
            System.out.println(e);
        }
    }
    
}
