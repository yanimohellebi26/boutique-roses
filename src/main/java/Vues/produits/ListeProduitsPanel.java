package Vues.produits;

import model.Produit;
import dao.ProduitDAO;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;

public class ListeProduitsPanel extends JPanel {
    private JTable table;
    private ProduitsTableModel tableModel;

    public ListeProduitsPanel(ProduitDAO produitDAO) {
        setLayout(new BorderLayout());

        // Récupération de la liste des produits depuis la base de données
        List<Produit> produits = null;
        try {
            produits = produitDAO.obtenirTousLesProduits();
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erreur de récupération des produits: " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }

        // Création du modèle de table
        tableModel = new ProduitsTableModel(produits);

        // Création de la table
        table = new JTable(tableModel);

        // Ajout de la table à un JScrollPane pour permettre le défilement
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        // Configuration de la connexion à la base de données
        String url = "jdbc:mysql://localhost:3306/votre_base_de_donnees";
        String user = "votre_utilisateur";
        String password = "votre_mot_de_passe";

        try (Connection connection = DriverManager.getConnection(url, user, password)) {
            ProduitDAO produitDAO = new ProduitDAO(connection);

            // Création de la fenêtre principale
            JFrame frame = new JFrame("Liste des Produits");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 600);

            // Ajout du panneau de liste des produits à la fenêtre
            ListeProduitsPanel listeProduitsPanel = new ListeProduitsPanel(produitDAO);
            frame.add(listeProduitsPanel);

            // Affichage de la fenêtre
            frame.setVisible(true);
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erreur de connexion à la base de données: " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
}

class ProduitsTableModel extends AbstractTableModel {
    private final List<Produit> produits;
    private final String[] columnNames = {"ID", "Nom", "Description", "Prix", "Quantité", "Catégorie"};

    public ProduitsTableModel(List<Produit> produits) {
        this.produits = produits;
    }

    @Override
    public int getRowCount() {
        return produits != null ? produits.size() : 0;
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Produit produit = produits.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return produit.getId();
            case 1:
                return produit.getNom();
            case 2:
                return produit.getDescription();
            case 3:
                return produit.getPrix();
            case 4:
                return produit.getQuantite();
            case 5:
                return produit.getCategorie();
            default:
                return null;
        }
    }
}