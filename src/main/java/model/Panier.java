package model;

import java.util.ArrayList;
import java.util.List;

public class Panier {
    private ArrayList<Bouquet> bouquets;

    // Constructeur
    public Panier() {
        this.bouquets = new ArrayList<>();
    }

    // Ajouter un article au panier
    public void ajouterBouquet(Bouquet b) {
        if (b == null) {
            throw new IllegalArgumentException("L'article ne peut pas être null.");
        }
        bouquets.add(b);
    }

    // Supprimer un article du panier
    public void supprimerBouquet() throws PanierVideException {
        if(this.bouquets.isEmpty()){
            throw new PanierVideException();
        }
        this.bouquets.remove(this.bouquets.size() - 1);
    }

    // Obtenir la liste des articles
    public List<Bouquet> getArticles() {
        return new ArrayList<>(bouquets);
    }

    // Calculer le prix total du panier
    public double calculerPrixTotal() {
        double total = 0;
        for (Bouquet b : bouquets) {
            total += b.calculerPrixTotal();
        }
        return total;
    }

    // Afficher le contenu du panier
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Contenu du panier :\n");
        for (Bouquet b : bouquets) {
            sb.append(b.toString()).append("\n");
        }
        sb.append("Prix total : ").append(Prix.format(calculerPrixTotal()));
        return sb.toString();
    }

    public String getNom() {
        return "Panier";
    }

    public String getDescription() {
        StringBuilder desc = new StringBuilder();
        int numero = 1;
        for(Bouquet b : bouquets){
            if(numero > 1){
                desc.append("\n\n");
            }
            desc.append("Bouquet ").append(numero++).append("\n").append(b.getResume());
        }
        return desc.toString();
    }

    public double getPrix() {
        return calculerPrixTotal();
    }
}
