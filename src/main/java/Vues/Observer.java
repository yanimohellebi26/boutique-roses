package Vues;

import model.Bouquet;
import model.Panier;

public interface Observer {
    
    public void miseAJour(Panier p);

    // Le bouquet en cours de composition a changé (fleur, papier ou vase).
    // Sans effet par défaut : seules les vues qui le montrent la redéfinissent.
    default void bouquetModifie(Bouquet b) {
    }
}

