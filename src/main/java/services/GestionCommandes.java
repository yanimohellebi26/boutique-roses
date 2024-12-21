package services;

import model.Commande;
import java.util.ArrayList;
import java.util.List;

public class GestionCommandes {
    private List<Commande> commandes;

    // Constructeur
    public GestionCommandes() {
        this.commandes = new ArrayList<>();
    }

    // Ajouter une commande
    public void ajouterCommande(Commande commande) {
        if (commande == null) {
            throw new IllegalArgumentException("La commande ne peut pas être null.");
        }
        commandes.add(commande);
    }

    // Supprimer une commande par ID
    public void supprimerCommande(int id) {
        commandes.removeIf(commande -> commande.getId() == id);
    }

    // Mettre à jour une commande
    public void mettreAJourCommande(Commande commande) {
        for (int i = 0; i < commandes.size(); i++) {
            if (commandes.get(i).getId() == commande.getId()) {
                commandes.set(i, commande);
                return;
            }
        }
        throw new IllegalArgumentException("Commande avec ID " + commande.getId() + " non trouvée.");
    }

    // Obtenir une commande par ID
    public Commande obtenirCommandeParId(int id) {
        for (Commande commande : commandes) {
            if (commande.getId() == id) {
                return commande;
            }
        }
        return null;
    }

    // Obtenir toutes les commandes
    public List<Commande> obtenirToutesLesCommandes() {
        return new ArrayList<>(commandes);
    }

    // Afficher toutes les commandes
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Liste des commandes :\n");
        for (Commande commande : commandes) {
            sb.append(commande.toString()).append("\n");
        }
        return sb.toString();
    }
}