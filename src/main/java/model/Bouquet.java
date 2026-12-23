package model;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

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

    // Enlève la dernière tige posée ; sans effet sur un bouquet vide
    public void supprimerDerniereFleur() {
        if (!fleurs.isEmpty()) {
            fleurs.remove(fleurs.size() - 1);
        }
    }

    public boolean estVide() {
        return fleurs.isEmpty();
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

    // Nombre de tiges par espèce, dans l'ordre où les espèces ont été choisies
    public Map<String, Integer> compterParEspece() {
        Map<String, Integer> tiges = new LinkedHashMap<>();
        for (Fleur fleur : fleurs) {
            tiges.merge(fleur.getNom(), 1, Integer::sum);
        }
        return tiges;
    }

    // Résumé destiné au client : la composition, puis le prix
    public String getResume() {
        return getComposition() + "Prix : " + Prix.format(calculerPrixTotal());
    }

    // Une ligne par espèce, puis le papier et le vase
    public String getComposition() {
        StringBuilder sb = new StringBuilder();
        compterParEspece().forEach((nom, nombre) -> sb.append(nombre).append(" × ").append(nom).append("\n"));
        if (papier != null) {
            sb.append(papier).append("\n");
        }
        if (vase != null) {
            sb.append(vase).append("\n");
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Bouquet :\n");
        for (Fleur fleur : fleurs) {
            sb.append(fleur.toString()).append("\n");
        }
        sb.append("Papier : ").append(this.getPapier()).append("\n");
        sb.append("Vase : ").append(this.getVase()).append("\n");
        sb.append("Prix total : ").append(Prix.format(calculerPrixTotal()));
        return sb.toString();
    }

    @Override
    public String getNom() {
        return "Bouquet";
    }
}
