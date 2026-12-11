package model;

public class Produit implements Article {
    private int id;                // Identifiant unique de la fleur
    private String nom;
    private String description;
    private double prix;
    private int quantite;          // Quantité disponible en stock
    private String categorie;      // Catégorie (ex: "Roses", "Plantes", "Bouquets")

    // Constructeur par défaut
    public Produit() {
        this(0, "", "", 0.0, 0, "");
    }

    // Constructeur avec paramètres
    public Produit(int id, String nom, String description, double prix, int quantite, String categorie) {
        this.id = id;
        this.nom = nom;
        this.description = description;
        this.prix = prix;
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

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        if (prix < 0) {
            throw new IllegalArgumentException("Le prix ne peut pas être négatif.");
        }
        this.prix = prix;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        if (quantite < 0) {
            throw new IllegalArgumentException("La quantité ne peut pas être négative.");
        }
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
                ", nom='" + nom + '\'' +
                ", description='" + description + '\'' +
                ", prix=" + prix +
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

    // Implémentation de la méthode pour calculer le prix total
    @Override
    public double calculerPrixTotal() {
        return prix * quantite;
    }
}
