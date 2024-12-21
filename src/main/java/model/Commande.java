package model;
import java.util.Date;
public class Commande {
    private int id;
    private Panier panier;
    private String clientNom;
    private String clientAdresse;
    private Date dateCommande;
    private String statut;

    // Constructeur
    public Commande(int id, Panier panier, String clientNom, String clientAdresse, Date dateCommande, String statut) {
        this.id = id;
        this.panier = panier;
        this.clientNom = clientNom;
        this.clientAdresse = clientAdresse;
        this.dateCommande = dateCommande;
        this.statut = statut;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Panier getPanier() {
        return panier;
    }

    public void setPanier(Panier panier) {
        this.panier = panier;
    }

    public String getClientNom() {
        return clientNom;
    }

    public void setClientNom(String clientNom) {
        this.clientNom = clientNom;
    }

    public String getClientAdresse() {
        return clientAdresse;
    }

    public void setClientAdresse(String clientAdresse) {
        this.clientAdresse = clientAdresse;
    }

    public Date getDateCommande() {
        return dateCommande;
    }

    public void setDateCommande(Date dateCommande) {
        this.dateCommande = dateCommande;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    // Calculer le prix total de la commande
    public double calculerPrixTotal() {
        return panier.calculerPrixTotal();
    }

    // Affichage des détails de la commande
    @Override
    public String toString() {
        return "Commande{" +
                "id=" + id +
                ", panier=" + panier +
                ", clientNom='" + clientNom + '\'' +
                ", clientAdresse='" + clientAdresse + '\'' +
                ", dateCommande=" + dateCommande +
                ", statut='" + statut + '\'' +
                ", prixTotal=" + calculerPrixTotal() +
                '}';
    }
}