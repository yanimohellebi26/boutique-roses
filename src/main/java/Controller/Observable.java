/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Vues.Observer;
import java.util.ArrayList;
import model.Panier;


// À completer une fois on a commencer les vues
public abstract class Observable {
    
    // la liste des observateurs
    private ArrayList<Observer> m_observers;
    
    // Constructeur
    public Observable(){
        m_observers = new ArrayList<>();
    }
    
    
    /*
    Ajouter un observateur à la liste
    @param o l'observateur à ajouter
    */
    public void abonne(Observer o){
        m_observers.add(o);
    }
    
    /*
    Notifie les observateurs que le panier a changé
    @param p le panier qui vient d'ê
    */
    protected final void notifie(Panier p){
        for(Observer o : m_observers){
            o.miseAJour(p);
        }
    }
    
    
}
