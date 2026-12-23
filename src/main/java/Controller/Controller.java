
package Controller;

import model.Bouquet;
import model.Fleur;
import model.Panier;
import model.PanierVideException;

public class Controller extends Observable {
    private final Panier m_panier;
    private Bouquet m_bouquet = new Bouquet(); // bouquet en cours de composition
    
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

    public Bouquet getBouquetEnCours(){
        return m_bouquet;
    }

    public void ajouterFleur(Fleur f){
        m_bouquet.ajouterFleur(f);
        this.notifieBouquet(m_bouquet);
    }

    public void retirerDerniereFleur(){
        m_bouquet.supprimerDerniereFleur();
        this.notifieBouquet(m_bouquet);
    }

    public void choisirPapier(String papier){
        m_bouquet.setPapier(papier);
        this.notifieBouquet(m_bouquet);
    }

    public void choisirVase(String vase){
        m_bouquet.setVase(vase);
        this.notifieBouquet(m_bouquet);
    }

    /*
    Met le bouquet en cours au panier et en commence un autre, avec le même papier et le même vase
    @return false si le bouquet n'a aucune fleur : rien n'est ajouté
    */
    public boolean validerBouquet(){
        if(m_bouquet.estVide()){
            return false;
        }
        Bouquet fini = m_bouquet;
        m_bouquet = new Bouquet();
        m_bouquet.setPapier(fini.getPapier());
        m_bouquet.setVase(fini.getVase());
        this.notifieBouquet(m_bouquet);
        this.ajouter(fini);
        return true;
    }
    
}
