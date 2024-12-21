package Vues.utilisateur;

import dao.UtilisateurDAO;
import model.Utilisateur;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnexionPanel extends JPanel {
    private JTextField emailField;
    private JPasswordField motDePasseField;
    private JButton connexionButton;
    private UtilisateurDAO utilisateurDAO;

    public ConnexionPanel(UtilisateurDAO utilisateurDAO) {
        this.utilisateurDAO = utilisateurDAO;
        setLayout(new GridLayout(3, 2));

        // Initialisation des champs de texte
        emailField = new JTextField(20);
        motDePasseField = new JPasswordField(20);
        connexionButton = new JButton("Connexion");

        // Ajout des composants au panneau
        add(new JLabel("Email:"));
        add(emailField);
        add(new JLabel("Mot de Passe:"));
        add(motDePasseField);
        add(new JLabel(""));
        add(connexionButton);

        // Action du bouton
        connexionButton.addActionListener(e -> {
            String email = emailField.getText();
            String motDePasse = new String(motDePasseField.getPassword());

            try {
                Utilisateur utilisateur = utilisateurDAO.obtenirUtilisateurParEmailEtMotDePasse(email, motDePasse);
                if (utilisateur != null) {
                    JOptionPane.showMessageDialog(this, "Connexion réussie: " + utilisateur);
                } else {
                    JOptionPane.showMessageDialog(this, "Email ou mot de passe incorrect", "Erreur", JOptionPane.ERROR_MESSAGE);
                }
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
            UtilisateurDAO utilisateurDAO = new UtilisateurDAO(connection);

            // Création de la fenêtre principale
            JFrame frame = new JFrame("Connexion Utilisateur");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 200);

            // Ajout du panneau de connexion à la fenêtre
            ConnexionPanel connexionPanel = new ConnexionPanel(utilisateurDAO);
            frame.add(connexionPanel);

            // Affichage de la fenêtre
            frame.setVisible(true);
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erreur de connexion à la base de données: " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
}