package model;

import dao.UtilisateurDAO;
import services.GestionUtilisateurs;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:sqlite:utilisateurs.db";

        try (Connection connection = DriverManager.getConnection(url)) {
            UtilisateurDAO utilisateurDAO = new UtilisateurDAO(connection);
            GestionUtilisateurs gestionUtilisateurs = new GestionUtilisateurs(utilisateurDAO);

            // Créer la table utilisateurs
            utilisateurDAO.creerTableUtilisateurs();

            // Ajouter un client (inscription)
            Utilisateur client = new Client(1, "Dupont", "Jean", "jean.dupont@example.com", "password123", "123 Rue de la Fleur", "Roses");
            gestionUtilisateurs.ajouterUtilisateur(client);
            System.out.println("Client ajouté avec succès !");

            // Ajouter un fleuriste (inscription)
            Utilisateur fleuriste = new Fleuriste(2, "Martin", "Pierre", "pierre.martin@example.com", "password456", "456 Rue des Fleurs", "La Belle Fleur");
            gestionUtilisateurs.ajouterUtilisateur(fleuriste);
            System.out.println("Fleuriste ajouté avec succès !");

            // Vérifier les informations de connexion (connexion)
            Utilisateur utilisateurConnecte = utilisateurDAO.obtenirUtilisateurParEmailEtMotDePasse("jean.dupont@example.com", "password123");
            if (utilisateurConnecte != null) {
                System.out.println("Connexion réussie : " + utilisateurConnecte);
            } else {
                System.out.println("Email ou mot de passe incorrect");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            System.out.println("Erreur de connexion à la base de données : " + ex.getMessage());
        }
    }
}