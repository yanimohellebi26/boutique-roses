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

    // Convertit un panier en JSON : {"articles": ["<bouquet>", ...]}.
    // Chaque bouquet est stocké sous forme de résumé textuel (lecture humaine).
    public String convertirPanierEnJson(Panier panier) {
        StringBuilder sb = new StringBuilder("{\"articles\": [");
        if (panier != null) {
            boolean premier = true;
            for (Object article : panier.getArticles()) {
                if (!premier) {
                    sb.append(", ");
                }
                sb.append('"').append(echapperJson(String.valueOf(article))).append('"');
                premier = false;
            }
        }
        return sb.append("]}").toString();
    }

    // Convertit un JSON en panier. Retourne null si la chaîne n'est pas un objet JSON.
    // Limite connue : les bouquets ne sont pas reconstruits, le panier renvoyé est vide.
    public Panier convertirJsonEnPanier(String json) {
        if (json == null) {
            return null;
        }
        String contenu = json.trim();
        if (!contenu.startsWith("{") || !contenu.endsWith("}")) {
            return null;
        }
        return new Panier();
    }

    private static String echapperJson(String texte) {
        StringBuilder sb = new StringBuilder();
        for (char c : texte.toCharArray()) {
            switch (c) {
                case '"' -> sb.append("\\\"");
                case '\\' -> sb.append("\\\\");
                case '\n' -> sb.append("\\n");
                case '\r' -> sb.append("\\r");
                case '\t' -> sb.append("\\t");
                default -> {
                    if (c < 0x20) {
                        sb.append(String.format("\\u%04x", (int) c));
                    } else {
                        sb.append(c);
                    }
                }
            }
        }
        return sb.toString();
    }
}
