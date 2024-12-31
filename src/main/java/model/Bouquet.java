package model;

import java.util.ArrayList;
import java.util.List;

public class Bouquet implements Article {
    private String nom;
    private String description;
    private List<Fleur> fleurs;

    public Bouquet(String nom, String description) {
        this.nom = nom;
        this.description = description;
        this.fleurs = new ArrayList<>();
    }

    public void ajouterFleur(Fleur fleur) {
        if (fleur == null) {
            throw new IllegalArgumentException("Fleur invalide.");
        }
        fleurs.add(fleur);
    }
    

    public void supprimerFleur(Fleur fleur) {
        fleurs.remove(fleur);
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
        return calculerPrixTotal();
    }

    @Override
    public double calculerPrixTotal() {
        double total = 0;
        for (Fleur fleur : fleurs) {
            total += fleur.calculerPrixTotal();
        }
        return total;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Bouquet : " + nom + "\n");
        sb.append(description).append("\n");
        sb.append("Contenu du bouquet :\n");
        for (Fleur fleur : fleurs) {
            sb.append(fleur.toString()).append("\n");
        }
        sb.append("Prix total : ").append(calculerPrixTotal()).append(" €");
        return sb.toString();
    }
}