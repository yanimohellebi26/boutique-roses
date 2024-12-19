package Classes;

public class Produit extends Article {
    // Attributs spécifiques à un produit
    private String description;    // Description du produit
    private int quantite;          // Quantité disponible en stock
    private String categorie;      // Catégorie (ex : "Roses", "Plantes", "Bouquets")

   
    // Constructeur avec paramètres
    public Produit(String nom, String description, double prix, int quantite, String categorie) {
        super(nom, description, prix); // Appelle le constructeur de la classe parent
        if (quantite < 0) throw new IllegalArgumentException("La quantité ne peut pas être négative.");

        this.description = description;
        this.quantite = quantite;
        this.categorie = categorie;
    }

    // Getters et Setters
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        if (quantite < 0) throw new IllegalArgumentException("La quantité ne peut pas être négative.");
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
                ", nom='" + getNom() + '\'' +
                ", prix=" + getPrix() +
                ", description='" + description + '\'' +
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
            throw new IllegalArgumentException("Quantité vendue dépasse le stock disponible.");
        }
        this.quantite -= quantiteVendue;
    }

    @Override
    public double calculerPrixTotal() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
