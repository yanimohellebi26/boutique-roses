package dao;

import model.Produit;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProduitDAO {
    private Connection connection;

    // Constructeur qui initialise la connexion à la base de données
    public ProduitDAO(Connection connection) {
        this.connection = connection;
    }

    // Méthode pour ajouter un produit
    public void ajouterProduit(Produit produit) throws SQLException {
        String query = "INSERT INTO produits (nom, description, prix, quantite, categorie) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, produit.getNom());
            stmt.setString(2, produit.getDescription());
            stmt.setDouble(3, produit.getPrix());
            stmt.setInt(4, produit.getQuantite());
            stmt.setString(5, produit.getCategorie());
            stmt.executeUpdate();
        }
    }

    // Méthode pour obtenir un produit par son ID
    public Produit obtenirProduitParId(int id) throws SQLException {
        String query = "SELECT * FROM produits WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Produit(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("description"),
                        rs.getDouble("prix"),
                        rs.getInt("quantite"),
                        rs.getString("categorie")
                    );
                }
            }
        }
        return null;
    }

    // Méthode pour obtenir tous les produits
    public List<Produit> obtenirTousLesProduits() throws SQLException {
        List<Produit> produits = new ArrayList<>();
        String query = "SELECT * FROM produits";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                Produit produit = new Produit(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("description"),
                    rs.getDouble("prix"),
                    rs.getInt("quantite"),
                    rs.getString("categorie")
                );
                produits.add(produit);
            }
        }
        return produits;
    }

    // Méthode pour mettre à jour un produit
    public void mettreAJourProduit(Produit produit) throws SQLException {
        String query = "UPDATE produits SET nom = ?, description = ?, prix = ?, quantite = ?, categorie = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, produit.getNom());
            stmt.setString(2, produit.getDescription());
            stmt.setDouble(3, produit.getPrix());
            stmt.setInt(4, produit.getQuantite());
            stmt.setString(5, produit.getCategorie());
            stmt.setInt(6, produit.getId());
            stmt.executeUpdate();
        }
    }

    // Méthode pour supprimer un produit
    public void supprimerProduit(int id) throws SQLException {
        String query = "DELETE FROM produits WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}