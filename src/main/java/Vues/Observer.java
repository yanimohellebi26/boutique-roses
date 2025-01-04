package Vues;

import Model.Panier;

public interface Observer {
    /**
     * Méthode appelée par le contrôleur lorsque le panier a changé
     *
     * @param p le panier mis à jour
     */
    public void miseAJour(Panier p);
}

