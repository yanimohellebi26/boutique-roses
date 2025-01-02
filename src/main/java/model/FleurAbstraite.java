package model;

public abstract class FleurAbstraite implements Fleur {
    private String nom;
    private String description;
    private double prix;

    public FleurAbstraite(String nom, String description, double prix) {
        this.nom = nom;
        this.description = description;
        this.prix = prix;
    }

    @Override
    public String getNom() {
        return nom;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public double getPrix() {
        return prix;
    }

    @Override
    public double calculerPrixTotal() {
        return prix;
    }

@Override
public String toString() {
    String prixFormate = (prix % 1 == 0) ? String.format("%.0f", prix) : String.format("%.2f", prix);
    return nom + " (" + description + ") - " + prixFormate + " €";
}


}