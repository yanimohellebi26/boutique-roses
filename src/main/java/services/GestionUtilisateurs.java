package services;

import model.Utilisateur;
import model.Client;
import model.Fleuriste;

import java.util.ArrayList;
import java.util.List;

public class GestionUtilisateurs {
    private List<Utilisateur> utilisateurs;

    // Constructeur
    public GestionUtilisateurs() {
        this.utilisateurs = new ArrayList<>();
    }

    // Ajouter un utilisateur
    public void ajouterUtilisateur(Utilisateur utilisateur) {
        if (utilisateur == null) {
            throw new IllegalArgumentException("L'utilisateur ne peut pas être null.");
        }
        utilisateurs.add(utilisateur);
    }

    // Supprimer un utilisateur par ID
    public void supprimerUtilisateur(int id) {
        utilisateurs.removeIf(utilisateur -> utilisateur.getId() == id);
    }

    // Mettre à jour un utilisateur
    public void mettreAJourUtilisateur(Utilisateur utilisateur) {
        for (int i = 0; i < utilisateurs.size(); i++) {
            if (utilisateurs.get(i).getId() == utilisateur.getId()) {
                utilisateurs.set(i, utilisateur);
                return;
            }
        }
        throw new IllegalArgumentException("Utilisateur avec ID " + utilisateur.getId() + " non trouvé.");
    }

    // Rechercher un utilisateur par ID
    public Utilisateur rechercherUtilisateurParId(int id) {
        for (Utilisateur utilisateur : utilisateurs) {
            if (utilisateur.getId() == id) {
                return utilisateur;
            }
        }
        return null;
    }

    // Rechercher des utilisateurs par nom
    public List<Utilisateur> rechercherUtilisateursParNom(String nom) {
        List<Utilisateur> resultats = new ArrayList<>();
        for (Utilisateur utilisateur : utilisateurs) {
            if (utilisateur.getNom().equalsIgnoreCase(nom)) {
                resultats.add(utilisateur);
            }
        }
        return resultats;
    }

    // Rechercher des clients par préférence
    public List<Client> rechercherClientsParPreference(String preference) {
        List<Client> resultats = new ArrayList<>();
        for (Utilisateur utilisateur : utilisateurs) {
            if (utilisateur instanceof Client) {
                Client client = (Client) utilisateur;
                if (client.getPreferences().equalsIgnoreCase(preference)) {
                    resultats.add(client);
                }
            }
        }
        return resultats;
    }

    // Rechercher des fleuristes par boutique
    public List<Fleuriste> rechercherFleuristesParBoutique(String boutique) {
        List<Fleuriste> resultats = new ArrayList<>();
        for (Utilisateur utilisateur : utilisateurs) {
            if (utilisateur instanceof Fleuriste) {
                Fleuriste fleuriste = (Fleuriste) utilisateur;
                if (fleuriste.getBoutique().equalsIgnoreCase(boutique)) {
                    resultats.add(fleuriste);
                }
            }
        }
        return resultats;
    }

    // Obtenir la liste de tous les utilisateurs
    public List<Utilisateur> getTousLesUtilisateurs() {
        return new ArrayList<>(utilisateurs);
    }
}