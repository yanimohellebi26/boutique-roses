package services;

import model.Produit;
import java.util.ArrayList;
import java.util.List;

public class GestionProduits {
    private List<Produit> produits;

    // Constructeur
    public GestionProduits() {
        this.produits = new ArrayList<>();
    }

    // Ajouter un produit
    public void ajouterProduit(Produit produit) {
        if (produit == null) {
            throw new IllegalArgumentException("Le produit ne peut pas être null.");
        }
        if (rechercherProduitParId(produit.getId()) != null) {
            throw new IllegalArgumentException("Un produit avec cet ID existe déjà.");
        }
        produits.add(produit);
    }

    // Supprimer un produit par ID
    public void supprimerProduit(int id) {
        produits.removeIf(produit -> produit.getId() == id);
    }

    // Mettre à jour un produit
    public void mettreAJourProduit(Produit produit) {
        for (int i = 0; i < produits.size(); i++) {
            if (produits.get(i).getId() == produit.getId()) {
                produits.set(i, produit);
                return;
            }
        }
        throw new IllegalArgumentException("Produit avec ID " + produit.getId() + " non trouvé.");
    }

    // Rechercher un produit par ID
    public Produit rechercherProduitParId(int id) {
        for (Produit produit : produits) {
            if (produit.getId() == id) {
                return produit;
            }
        }
        return null;
    }

    // Rechercher des produits par catégorie
    public List<Produit> rechercherProduitsParCategorie(String categorie) {
        List<Produit> resultats = new ArrayList<>();
        for (Produit produit : produits) {
            if (produit.getCategorie().equalsIgnoreCase(categorie)) {
                resultats.add(produit);
            }
        }
        return resultats;
    }

    // Obtenir la liste de tous les produits
    public List<Produit> getTousLesProduits() {
        return new ArrayList<>(produits);
    }
}