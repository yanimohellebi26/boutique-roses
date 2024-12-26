package model;

import Vues.VueAccueilClient;
import Vues.VueAvisClient;
import Vues.VueConnexion;
import Vues.VueCreationDeCompte;
import Vues.VueDetailsBouquet;
import Vues.VueDetailsBoutiqueFleuriste;
import Vues.VuePanierClient;
import Vues.VuePersonnalisationBouquetClient;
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
       
       VueDetailsBoutiqueFleuriste Vue1 = new VueDetailsBoutiqueFleuriste();
       Vue1.setVisible(true);
       
       VueAccueilClient vue2 = new VueAccueilClient();
       vue2.setVisible(true);
       
       VueAvisClient vue3 = new VueAvisClient();
       vue3.setVisible(true);
       
       VueConnexion vue4 = new VueConnexion();
       vue4.setVisible(true);
       
       VueCreationDeCompte vue5 = new VueCreationDeCompte();
       vue5.setVisible(true);
       
       VueDetailsBouquet vue6 = new VueDetailsBouquet();
       vue6.setVisible(true);
       
       VuePanierClient vue7 = new VuePanierClient();
       vue7.setVisible(true);
       
       VuePersonnalisationBouquetClient vue8 = new VuePersonnalisationBouquetClient();
       vue8.setVisible(true);
       
       
    }
}
