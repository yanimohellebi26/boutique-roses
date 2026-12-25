package dao;

import model.Client;
import model.Fleuriste;
import model.Utilisateur;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UtilisateurDAO {
    private Connection connection;

    // Constructeur qui initialise la connexion à la base de données
    public UtilisateurDAO(Connection connection) {
        this.connection = connection;
    }

    // Méthode pour créer la table utilisateurs
    public void creerTableUtilisateurs() throws SQLException {
        String query = "CREATE TABLE IF NOT EXISTS utilisateurs (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nom TEXT NOT NULL," +
                "prenom TEXT NOT NULL," +
                "email TEXT NOT NULL UNIQUE," +
                "motDePasse TEXT NOT NULL," +
                "adresse TEXT NOT NULL," +
                "type TEXT NOT NULL," +
                "preferences TEXT," +
                "boutique TEXT)";
        try (Statement stmt = connection.createStatement()) {
            stmt.execute(query);
        }
    }

    // Méthode pour ajouter un utilisateur
    public void ajouterUtilisateur(Utilisateur utilisateur) throws SQLException {
        String query = "INSERT INTO utilisateurs (nom, prenom, email, motDePasse, adresse, type, preferences, boutique) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, utilisateur.getNom());
            stmt.setString(2, utilisateur.getPrenom());
            stmt.setString(3, utilisateur.getEmail());
            stmt.setString(4, utilisateur.getMotDePasse());
            stmt.setString(5, utilisateur.getAdresse());
            if (utilisateur instanceof Client) {
                stmt.setString(6, "Client");
                stmt.setString(7, ((Client) utilisateur).getPreferences());
                stmt.setNull(8, Types.VARCHAR);
            } else if (utilisateur instanceof Fleuriste) {
                stmt.setString(6, "Fleuriste");
                stmt.setNull(7, Types.VARCHAR);
                stmt.setString(8, ((Fleuriste) utilisateur).getBoutique());
            }
            stmt.executeUpdate();
        }
    }

    // L'e-mail est la seule colonne UNIQUE de la table : SQLite nomme la contrainte dans son message
    public static boolean estEmailDejaPris(SQLException ex) {
        String message = ex.getMessage();
        return message != null && message.contains("UNIQUE constraint failed: utilisateurs.email");
    }

    // Méthode pour obtenir un utilisateur par email et mot de passe
    public Utilisateur obtenirUtilisateurParEmailEtMotDePasse(String email, String motDePasse) throws SQLException {
        String query = "SELECT * FROM utilisateurs WHERE email = ? AND motDePasse = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, email);
            stmt.setString(2, motDePasse);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String type = rs.getString("type");
                    if ("Client".equals(type)) {
                        return new Client(
                            rs.getInt("id"),
                            rs.getString("nom"),
                            rs.getString("prenom"),
                            rs.getString("email"),
                            rs.getString("motDePasse"),
                            rs.getString("adresse"),
                            rs.getString("preferences")
                        );
                    } else if ("Fleuriste".equals(type)) {
                        return new Fleuriste(
                            rs.getInt("id"),
                            rs.getString("nom"),
                            rs.getString("prenom"),
                            rs.getString("email"),
                            rs.getString("motDePasse"),
                            rs.getString("adresse"),
                            rs.getString("boutique")
                        );
                    }
                }
            }
        }
        return null;
    }

    // Méthode pour obtenir tous les utilisateurs
    public List<Utilisateur> obtenirTousLesUtilisateurs() throws SQLException {
        List<Utilisateur> utilisateurs = new ArrayList<>();
        String query = "SELECT * FROM utilisateurs";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                String type = rs.getString("type");
                if ("Client".equals(type)) {
                    utilisateurs.add(new Client(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("email"),
                        rs.getString("motDePasse"),
                        rs.getString("adresse"),
                        rs.getString("preferences")
                    ));
                } else if ("Fleuriste".equals(type)) {
                    utilisateurs.add(new Fleuriste(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("email"),
                        rs.getString("motDePasse"),
                        rs.getString("adresse"),
                        rs.getString("boutique")
                    ));
                }
            }
        }
        return utilisateurs;
    }

    // Méthode pour mettre à jour un utilisateur
    public void mettreAJourUtilisateur(Utilisateur utilisateur) throws SQLException {
        String query = "UPDATE utilisateurs SET nom = ?, prenom = ?, email = ?, motDePasse = ?, adresse = ?, preferences = ?, boutique = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, utilisateur.getNom());
            stmt.setString(2, utilisateur.getPrenom());
            stmt.setString(3, utilisateur.getEmail());
            stmt.setString(4, utilisateur.getMotDePasse());
            stmt.setString(5, utilisateur.getAdresse());
            if (utilisateur instanceof Client) {
                stmt.setString(6, ((Client) utilisateur).getPreferences());
                stmt.setNull(7, Types.VARCHAR);
            } else if (utilisateur instanceof Fleuriste) {
                stmt.setNull(6, Types.VARCHAR);
                stmt.setString(7, ((Fleuriste) utilisateur).getBoutique());
            }
            stmt.setInt(8, utilisateur.getId());
            stmt.executeUpdate();
        }
    }

    // Méthode pour supprimer un utilisateur
    public void supprimerUtilisateur(int id) throws SQLException {
        String query = "DELETE FROM utilisateurs WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

// Méthode pour obtenir un utilisateur par ID
public Utilisateur obtenirUtilisateurParId(int id) throws SQLException {
    String query = "SELECT * FROM utilisateurs WHERE id = ?";
    try (PreparedStatement stmt = connection.prepareStatement(query)) {
        stmt.setInt(1, id);
        try (ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                String type = rs.getString("type");
                if ("Client".equals(type)) {
                    return new Client(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("email"),
                        rs.getString("motDePasse"),
                        rs.getString("adresse"),
                        rs.getString("preferences")
                    );
                } else if ("Fleuriste".equals(type)) {
                    return new Fleuriste(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("email"),
                        rs.getString("motDePasse"),
                        rs.getString("adresse"),
                        rs.getString("boutique")
                    );
                }
            }
        }
    }
    return null;
}

// Méthode pour obtenir des utilisateurs par nom
public List<Utilisateur> obtenirUtilisateursParNom(String nom) throws SQLException {
    List<Utilisateur> utilisateurs = new ArrayList<>();
    String query = "SELECT * FROM utilisateurs WHERE nom = ?";
    try (PreparedStatement stmt = connection.prepareStatement(query)) {
        stmt.setString(1, nom);
        try (ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                String type = rs.getString("type");
                if ("Client".equals(type)) {
                    utilisateurs.add(new Client(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("email"),
                        rs.getString("motDePasse"),
                        rs.getString("adresse"),
                        rs.getString("preferences")
                    ));
                } else if ("Fleuriste".equals(type)) {
                    utilisateurs.add(new Fleuriste(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("email"),
                        rs.getString("motDePasse"),
                        rs.getString("adresse"),
                        rs.getString("boutique")
                    ));
                }
            }
        }
    }
    return utilisateurs;
}


// Méthode pour obtenir des clients par préférence
public List<Client> obtenirClientsParPreference(String preference) throws SQLException {
    List<Client> clients = new ArrayList<>();
    String query = "SELECT * FROM utilisateurs WHERE type = 'Client' AND preferences = ?";
    try (PreparedStatement stmt = connection.prepareStatement(query)) {
        stmt.setString(1, preference);
        try (ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                clients.add(new Client(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("email"),
                    rs.getString("motDePasse"),
                    rs.getString("adresse"),
                    rs.getString("preferences")
                ));
            }
        }
    }
    return clients;
}

// Méthode pour obtenir des fleuristes par boutique
public List<Fleuriste> obtenirFleuristesParBoutique(String boutique) throws SQLException {
    List<Fleuriste> fleuristes = new ArrayList<>();
    String query = "SELECT * FROM utilisateurs WHERE type = 'Fleuriste' AND boutique = ?";
    try (PreparedStatement stmt = connection.prepareStatement(query)) {
        stmt.setString(1, boutique);
        try (ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                fleuristes.add(new Fleuriste(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("email"),
                    rs.getString("motDePasse"),
                    rs.getString("adresse"),
                    rs.getString("boutique")
                ));
            }
        }
    }
    return fleuristes;
}
}