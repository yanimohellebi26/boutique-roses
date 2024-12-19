package Classes;

// Classe abstraite pour représenter un article vendu dans la boutique
public abstract class Article {
    private String nom;
    private String description;
    private double prix;

    // Constructeur
    public Article(String nom, String description, double prix) {
        this.nom = nom;
        this.description = description;
        this.prix = prix;
    }

    // Getters
    public String getNom() {
        return nom;
    }

    public String getDescription() {
        return description;
    }

    public double getPrix() {
        return prix;
    }

    // Setters
    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    // Méthode abstraite pour calculer le prix total d'un article (pour les cas complexes comme un bouquet)
    public abstract double calculerPrixTotal();

    // Représentation textuelle
    @Override
    public String toString() {
        return nom + " (" + description + ") - " + prix + " €";
    }
}
