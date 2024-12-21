package Vues.produits;

import model.Produit;
import dao.ProduitDAO;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class AjouterProduitPanel extends JPanel {
    private JTextField idField;
    private JTextField nomField;
    private JTextField descriptionField;
    private JTextField prixField;
    private JTextField quantiteField;
    private JTextField categorieField;
    private JButton ajouterButton;
    private ProduitDAO produitDAO;

    public AjouterProduitPanel(ProduitDAO produitDAO) {
        this.produitDAO = produitDAO;
        setLayout(new GridLayout(7, 2));

        // Initialisation des champs de texte
        idField = new JTextField(20);
        nomField = new JTextField(20);
        descriptionField = new JTextField(20);
        prixField = new JTextField(20);
        quantiteField = new JTextField(20);
        categorieField = new JTextField(20);
        ajouterButton = new JButton("Ajouter Produit");

        // Ajout des composants au panneau
        add(new JLabel("ID:"));
        add(idField);
        add(new JLabel("Nom:"));
        add(nomField);
        add(new JLabel("Description:"));
        add(descriptionField);
        add(new JLabel("Prix:"));
        add(prixField);
        add(new JLabel("Quantité:"));
        add(quantiteField);
        add(new JLabel("Catégorie:"));
        add(categorieField);
        add(new JLabel(""));
        add(ajouterButton);

        // Action du bouton
        ajouterButton.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                String nom = nomField.getText();
                String description = descriptionField.getText();
                double prix = Double.parseDouble(prixField.getText());
                int quantite = Integer.parseInt(quantiteField.getText());
                String categorie = categorieField.getText();

                Produit produit = new Produit(id, nom, description, prix, quantite, categorie);
                produitDAO.ajouterProduit(produit);
                JOptionPane.showMessageDialog(this, "Produit ajouté: " + produit);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Erreur de format de nombre: " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Erreur SQL: " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    public static void main(String[] args) {
        // Configuration de la connexion à la base de données
        String url = "jdbc:mysql://localhost:3306/votre_base_de_donnees";
        String user = "votre_utilisateur";
        String password = "votre_mot_de_passe";

        try (Connection connection = DriverManager.getConnection(url, user, password)) {
            ProduitDAO produitDAO = new ProduitDAO(connection);

            // Création de la fenêtre principale
            JFrame frame = new JFrame("Ajouter Produit");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 300);

            // Ajout du panneau d'ajout de produit à la fenêtre
            AjouterProduitPanel ajouterProduitPanel = new AjouterProduitPanel(produitDAO);
            frame.add(ajouterProduitPanel);

            // Affichage de la fenêtre
            frame.setVisible(true);
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erreur de connexion à la base de données: " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
}