package model;

import java.util.ArrayList;
import java.util.List;

public class Bouquet implements Fleur {
    private String description;
    private ArrayList<Fleur> fleurs;
    private String papier;
    private String vase;

    public Bouquet() {
        this.description = "";
        this.fleurs = new ArrayList<>();
    }

    public void ajouterFleur(Fleur fleur) {
        if (fleur == null) {
            throw new IllegalArgumentException("Fleur invalide.");
        }
        fleurs.add(fleur);
    }
    
    public ArrayList<Fleur> getFleurs(){
        return this.fleurs;
    }
    public void supprimerFleur(Fleur fleur) {
        fleurs.remove(fleur);
    }


    @Override
    public String getDescription() {
        return description;
    }

  
    @Override
    public double getPrix() {
        return calculerPrixTotal();
    }
    
    public String getPapier(){
        return this.papier;
    }
    
    public String getVase(){
        return this.vase;
    }
    
    public void setPapier(String p){
        this.papier = p;
    }
    
    public void setVase(String v){
        this.vase = v;
    }

    public void setDescription(String desc){
        this.description += desc;
    }
    
    
    public double calculerPrixTotal() {
        double total = 0;
        for (Fleur fleur : fleurs) {
            total += fleur.getPrix();
        }
        return total;
    }

    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Bouquet :\n");
        for (Fleur fleur : fleurs) {
            sb.append(fleur.toString()).append("\n");
        }
        sb.append("Papier :").append(this.getPapier()).append("\n");
        sb.append("Vase :").append(this.getVase()).append("\n");
        sb.append("Prix total : ").append(calculerPrixTotal()).append(" €");
        return sb.toString();
    }

    @Override
    public String getNom() {
        return "Bouquet";
    }
}