package Classes;

import java.util.HashMap;
import java.util.Map;

public class Bouquet {
    // Map pour stocker les fleurs et leurs quantités
    private Map<Produit, Integer> fleurs;
    private String nom; // Nom du bouquet
    private String description; // Description du bouquet

    // Constructeur
    public Bouquet(String nom, String description) {
        this.nom = nom;
        this.description = description;
        this.fleurs = new HashMap<>();
    }

    // Ajouter une fleur au bouquet
    public void ajouterFleur(Produit fleur, int quantite) {
        if (fleur == null || quantite <= 0) {
            throw new IllegalArgumentException("Fleur invalide ou quantité incorrecte.");
        }
        // Si la fleur est déjà dans le bouquet, on met à jour la quantité
        fleurs.put(fleur, fleurs.getOrDefault(fleur, 0) + quantite);
    }

    // Supprimer une fleur du bouquet
    public void supprimerFleur(Produit fleur) {
        if (fleur != null && fleurs.containsKey(fleur)) {
            fleurs.remove(fleur);
        }
    }

    // Obtenir la liste des fleurs dans le bouquet
    public Map<Produit, Integer> getFleurs() {
        return new HashMap<>(fleurs); // Retourne une copie pour protéger les données
    }

    // Calculer le prix total du bouquet
    public double calculerPrixTotal() {
        double total = 0;
        for (Map.Entry<Produit, Integer> entry : fleurs.entrySet()) {
            total += entry.getKey().getPrix() * entry.getValue();
        }
        return total;
    }

    // Obtenir le nom du bouquet
    public String getNom() {
        return nom;
    }

    // Définir le nom du bouquet
    public void setNom(String nom) {
        this.nom = nom;
    }

    // Obtenir la description du bouquet
    public String getDescription() {
        return description;
    }

    // Définir la description du bouquet
    public void setDescription(String description) {
        this.description = description;
    }

    // Affichage du contenu du bouquet
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Bouquet : " + nom + "\n");
        sb.append(description).append("\n");
        sb.append("Contenu du bouquet :\n");
        for (Map.Entry<Produit, Integer> entry : fleurs.entrySet()) {
            sb.append(entry.getKey().getNom())
              .append(" x ")
              .append(entry.getValue())
              .append(" (")
              .append(entry.getKey().getPrix())
              .append(" € chacun)\n");
        }
        sb.append("Prix total : ").append(calculerPrixTotal()).append(" €");
        return sb.toString();
    }
}
