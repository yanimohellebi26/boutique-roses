package model;

import java.util.ArrayList;
import java.util.List;

public class Panier implements Article {
    private List<Article> articles;

    // Constructeur
    public Panier() {
        this.articles = new ArrayList<>();
    }

    // Ajouter un article au panier
    public void ajouterArticle(Article article) {
        if (article == null) {
            throw new IllegalArgumentException("L'article ne peut pas être null.");
        }
        articles.add(article);
    }

    // Supprimer un article du panier
    public void supprimerArticle(Article article) {
        articles.remove(article);
    }

    // Obtenir la liste des articles
    public List<Article> getArticles() {
        return new ArrayList<>(articles);
    }

    // Calculer le prix total du panier
    @Override
    public double calculerPrixTotal() {
        double total = 0;
        for (Article article : articles) {
            total += article.calculerPrixTotal();
        }
        return total;
    }

    // Afficher le contenu du panier
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Contenu du panier :\n");
        for (Article article : articles) {
            sb.append(article.toString()).append("\n");
        }
        sb.append("Prix total : ").append(calculerPrixTotal()).append(" €");
        return sb.toString();
    }

    @Override
    public String getNom() {
        return "Panier";
    }

    @Override
    public String getDescription() {
        return "Panier contenant des articles divers";
    }

    @Override
    public double getPrix() {
        return calculerPrixTotal();
    }
}
