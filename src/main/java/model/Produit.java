package model;

public class Produit extends Article {
    private int id;                // Identifiant unique de la fleur
    private int quantite;          // Quantité disponible en stock
    private String categorie;      // Catégorie (ex: "Roses", "Plantes", "Bouquets")

    // Constructeur par défaut
    public Produit() {
        super("", "", 0.0);
    }

    // Constructeur avec paramètres
    public Produit(int id, String nom, String description, double prix, int quantite, String categorie) {
        super(nom, description, prix);
        this.id = id;
        this.quantite = quantite;
        this.categorie = categorie;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public String getCategorie() {
        return categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    // Méthodes supplémentaires
    @Override
    public String toString() {
        return "Produit{" +
                "id=" + id +
                ", nom='" + getNom() + '\'' +
                ", description='" + getDescription() + '\'' +
                ", prix=" + getPrix() +
                ", quantite=" + quantite +
                ", categorie='" + categorie + '\'' +
                '}';
    }

    // Vérifie si le produit est en stock
    public boolean estEnStock() {
        return quantite > 0;
    }

    // Diminue la quantité en stock (par exemple, lors d'une vente)
    public void diminuerStock(int quantiteVendue) {
        if (quantiteVendue > quantite) {
            throw new IllegalArgumentException("Quantité vendue supérieure à la quantité en stock.");
        }
        this.quantite -= quantiteVendue;
    }

    // Implémentation de la méthode abstraite pour calculer le prix total
    @Override
    public double calculerPrixTotal() {
        return getPrix() * quantite;
    }
}
