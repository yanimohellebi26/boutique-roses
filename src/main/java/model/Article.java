package model;

// Interface pour représenter un article vendu dans la boutique
public interface Article {
    String getNom();
    String getDescription();
    double getPrix();
    double calculerPrixTotal();
}
