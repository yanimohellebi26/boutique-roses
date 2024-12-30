package services;

import dao.UtilisateurDAO;
import model.Utilisateur;
import model.Client;
import model.Fleuriste;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;

public class GestionUtilisateurs {
    private UtilisateurDAO utilisateurDAO;

    // Constructeur
    public GestionUtilisateurs(UtilisateurDAO utilisateurDAO) {
        this.utilisateurDAO = utilisateurDAO;
    }

    // Ajouter un utilisateur
    public void ajouterUtilisateur(Utilisateur utilisateur) throws SQLException {
        utilisateurDAO.ajouterUtilisateur(utilisateur);
    }

    // Supprimer un utilisateur par ID
    public void supprimerUtilisateur(int id) throws SQLException {
        utilisateurDAO.supprimerUtilisateur(id);
    }

    // Mettre à jour un utilisateur
    public void mettreAJourUtilisateur(Utilisateur utilisateur) throws SQLException {
        utilisateurDAO.mettreAJourUtilisateur(utilisateur);
    }

    // Rechercher un utilisateur par ID
    public Utilisateur rechercherUtilisateurParId(int id) throws SQLException {
        return utilisateurDAO.obtenirUtilisateurParId(id);
    }

    // Rechercher des utilisateurs par nom
    public List<Utilisateur> rechercherUtilisateursParNom(String nom) throws SQLException {
        return utilisateurDAO.obtenirUtilisateursParNom(nom);
    }

    // Rechercher des clients par préférence
    public List<Client> rechercherClientsParPreference(String preference) throws SQLException {
        return utilisateurDAO.obtenirClientsParPreference(preference);
    }

    // Rechercher des fleuristes par boutique
    public List<Fleuriste> rechercherFleuristesParBoutique(String boutique) throws SQLException {
        return utilisateurDAO.obtenirFleuristesParBoutique(boutique);
    }

    // Obtenir la liste de tous les utilisateurs
    public List<Utilisateur> getTousLesUtilisateurs() throws SQLException {
        return utilisateurDAO.obtenirTousLesUtilisateurs();
    }
}