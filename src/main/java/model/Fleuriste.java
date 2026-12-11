package model;

// Classe Fleuriste qui hérite de Utilisateur
public class Fleuriste extends Utilisateur {
    private String boutique; // Le nom de la boutique du fleuriste

    // Constructeur par défaut
    public Fleuriste() {
        super();
    }

    // Constructeur avec paramètres
    public Fleuriste(int id, String nom, String prenom, String email, String motDePasse, String adresse, String boutique) {
        super(id, nom, prenom, email, motDePasse, adresse);
        this.boutique = boutique;
    }

    // Getter et Setter pour la boutique
    public String getBoutique() {
        return boutique;
    }

    public void setBoutique(String boutique) {
        if (boutique == null || boutique.isBlank()) {
            throw new IllegalArgumentException("La boutique ne peut pas être nulle ou vide.");
        }
        this.boutique = boutique;
    }

    // Affichage des détails du fleuriste
    @Override
    public String toString() {
        return super.toString() + ", boutique='" + boutique + '\'';
    }
}

