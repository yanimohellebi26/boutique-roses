package model;

import java.util.Date;

public class EBoutiqueDeFleurs {

    public static void main(String[] args) {
        // Création d'un utilisateur
        Utilisateur utilisateur = new Utilisateur(1, "Dupont", "Jean", "jean.dupont@example.com", "password123", "123 Rue de la Fleur");

        // Création d'un panier
        Panier panier = new Panier();
        
        // Création de quelques produits (fleurs)
        Produit rose = new Produit(1, "Rose", "Belle rose rouge", 2.5, 100, "Roses");
        Produit tulipe = new Produit(2, "Tulipe", "Tulipe jaune éclatante", 1.5, 200, "Tulipes");
        
        // Ajout des produits au panier
        panier.ajouterArticle(rose); // 10 roses
        panier.ajouterArticle(tulipe); // 15 tulipes
        
        // Création d'une commande
        Commande commande = new Commande(1, panier, utilisateur.getNom(), utilisateur.getAdresse(), new Date(), "En cours");

        // Affichage des détails de la commande
        System.out.println(commande);

        // Création d'un bouquet
        Bouquet bouquet = new Bouquet("Bouquet de printemps", "Un bouquet coloré pour célébrer le printemps");
        bouquet.ajouterFleur(rose, 5); // 5 roses
        bouquet.ajouterFleur(tulipe, 10); // 10 tulipes

        // Affichage des détails du bouquet
        System.out.println(bouquet);
    }
}
