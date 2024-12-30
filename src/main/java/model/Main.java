package model;

public class Main {
    public static void main(String[] args) {
        Bouquet bouquet = new Bouquet("Bouquet de printemps", "Un bouquet coloré pour célébrer le printemps");
        bouquet.ajouterFleur(new Rose());
        bouquet.ajouterFleur(new Tulipe());
        bouquet.ajouterFleur(new Lys());
        bouquet.ajouterFleur(new Orchidee());
        bouquet.ajouterFleur(new Marguerite());
        bouquet.ajouterFleur(new Pivoine());
        bouquet.ajouterFleur(new Jasmin());
        bouquet.ajouterFleur(new Lavande());
        bouquet.ajouterFleur(new Chrysanthème());
        bouquet.ajouterFleur(new Gerbera());

        Panier panier = new Panier();
        panier.ajouterArticle(bouquet);
        panier.ajouterArticle(new Produit(1, "Engrais", "Engrais pour fleurs", 5.0, 2, "Jardinage"));
        panier.ajouterArticle(new Produit(2, "Vase", "Vase en verre", 10.0, 1, "Décoration"));

        System.out.println(panier);
    }
}