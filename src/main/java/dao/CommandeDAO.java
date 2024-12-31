package dao;

import model.Commande;
import model.Panier;

import java.sql.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class CommandeDAO {
    private Connection connection;

    // Constructeur qui initialise la connexion à la base de données
    public CommandeDAO(Connection connection) {
        this.connection = connection;
    }

    // Méthode pour ajouter une commande
    public void ajouterCommande(Commande commande) throws SQLException {
        String query = "INSERT INTO commandes (panier, clientNom, clientAdresse, dateCommande, statut) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            // Convertir le panier en une représentation appropriée pour la base de données
            // Par exemple, vous pouvez stocker les articles du panier sous forme de JSON
            String panierJson = convertirPanierEnJson(commande.getPanier());
            stmt.setString(1, panierJson);
            stmt.setString(2, commande.getClientNom());
            stmt.setString(3, commande.getClientAdresse());
            stmt.setTimestamp(4, new Timestamp(commande.getDateCommande().getTime()));
            stmt.setString(5, commande.getStatut());
            stmt.executeUpdate();
        }
    }

    // Méthode pour obtenir une commande par son ID
    public Commande obtenirCommandeParId(int id) throws SQLException {
        String query = "SELECT * FROM commandes WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Panier panier = convertirJsonEnPanier(rs.getString("panier"));
                    return new Commande(
                        rs.getInt("id"),
                        panier,
                        rs.getString("clientNom"),
                        rs.getString("clientAdresse"),
                        new Date(rs.getTimestamp("dateCommande").getTime()),
                        rs.getString("statut")
                    );
                }
            }
        }
        return null;
    }

    // Méthode pour obtenir toutes les commandes
    public List<Commande> obtenirToutesLesCommandes() throws SQLException {
        List<Commande> commandes = new ArrayList<>();
        String query = "SELECT * FROM commandes";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                Panier panier = convertirJsonEnPanier(rs.getString("panier"));
                Commande commande = new Commande(
                    rs.getInt("id"),
                    panier,
                    rs.getString("clientNom"),
                    rs.getString("clientAdresse"),
                    new Date(rs.getTimestamp("dateCommande").getTime()),
                    rs.getString("statut")
                );
                commandes.add(commande);
            }
        }
        return commandes;
    }

    // Méthode pour mettre à jour une commande
    public void mettreAJourCommande(Commande commande) throws SQLException {
        String query = "UPDATE commandes SET panier = ?, clientNom = ?, clientAdresse = ?, dateCommande = ?, statut = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            String panierJson = convertirPanierEnJson(commande.getPanier());
            stmt.setString(1, panierJson);
            stmt.setString(2, commande.getClientNom());
            stmt.setString(3, commande.getClientAdresse());
            stmt.setTimestamp(4, new Timestamp(commande.getDateCommande().getTime()));
            stmt.setString(5, commande.getStatut());
            stmt.setInt(6, commande.getId());
            stmt.executeUpdate();
        }
    }

    // Méthode pour supprimer une commande
    public void supprimerCommande(int id) throws SQLException {
        String query = "DELETE FROM commandes WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    // Méthode pour convertir un panier en JSON (ou autre format approprié)
    private String convertirPanierEnJson(Panier panier) {
        // Implémentez la conversion du panier en JSON
        // Vous pouvez utiliser une bibliothèque comme Gson ou Jackson
        return ""; // Placeholder
    }

    // Méthode pour convertir un JSON en panier
    private Panier convertirJsonEnPanier(String json) {
        // Implémentez la conversion du JSON en panier
        // Vous pouvez utiliser une bibliothèque comme Gson ou Jackson
        return new Panier(); // Placeholder
    }
}
