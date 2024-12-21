package Vues.utilisateur;

import model.Client;
import model.Fleuriste;
import model.Utilisateur;

import javax.swing.*;
import java.awt.*;

public class InscriptionPanel extends JPanel {
    private JTextField idField;
    private JTextField nomField;
    private JTextField prenomField;
    private JTextField emailField;
    private JPasswordField motDePasseField;
    private JTextField adresseField;
    private JTextField preferencesField;
    private JTextField boutiqueField;
    private JButton inscrireButton;
    private JComboBox<String> typeUtilisateurComboBox;

    public InscriptionPanel() {
        setLayout(new GridLayout(9, 2));

        // Initialisation des champs de texte
        idField = new JTextField(20);
        nomField = new JTextField(20);
        prenomField = new JTextField(20);
        emailField = new JTextField(20);
        motDePasseField = new JPasswordField(20);
        adresseField = new JTextField(20);
        preferencesField = new JTextField(20);
        boutiqueField = new JTextField(20);
        inscrireButton = new JButton("Inscrire");

        // Initialisation du combo box pour le type d'utilisateur
        typeUtilisateurComboBox = new JComboBox<>(new String[]{"Client", "Fleuriste"});

        // Ajout des composants au panneau
        add(new JLabel("ID:"));
        add(idField);
        add(new JLabel("Nom:"));
        add(nomField);
        add(new JLabel("Prénom:"));
        add(prenomField);
        add(new JLabel("Email:"));
        add(emailField);
        add(new JLabel("Mot de Passe:"));
        add(motDePasseField);
        add(new JLabel("Adresse:"));
        add(adresseField);
        add(new JLabel("Type d'utilisateur:"));
        add(typeUtilisateurComboBox);
        add(new JLabel("Préférences (Client):"));
        add(preferencesField);
        add(new JLabel("Boutique (Fleuriste):"));
        add(boutiqueField);
        add(new JLabel(""));
        add(inscrireButton);

        // Action du bouton
        inscrireButton.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                String nom = nomField.getText();
                String prenom = prenomField.getText();
                String email = emailField.getText();
                String motDePasse = new String(motDePasseField.getPassword());
                String adresse = adresseField.getText();
                String typeUtilisateur = (String) typeUtilisateurComboBox.getSelectedItem();

                Utilisateur utilisateur;
                if ("Client".equals(typeUtilisateur)) {
                    String preferences = preferencesField.getText();
                    utilisateur = new Client(id, nom, prenom, email, motDePasse, adresse, preferences);
                } else {
                    String boutique = boutiqueField.getText();
                    utilisateur = new Fleuriste(id, nom, prenom, email, motDePasse, adresse, boutique);
                }

                // Ajoutez ici le code pour enregistrer l'utilisateur dans votre gestionnaire d'utilisateurs
                JOptionPane.showMessageDialog(this, "Utilisateur inscrit: " + utilisateur);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Erreur de format de nombre: " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Afficher ou masquer les champs en fonction du type d'utilisateur sélectionné
        typeUtilisateurComboBox.addActionListener(e -> {
            String typeUtilisateur = (String) typeUtilisateurComboBox.getSelectedItem();
            if ("Client".equals(typeUtilisateur)) {
                preferencesField.setEnabled(true);
                boutiqueField.setEnabled(false);
            } else {
                preferencesField.setEnabled(false);
                boutiqueField.setEnabled(true);
            }
        });

        // Initialiser l'état des champs
        preferencesField.setEnabled(true);
        boutiqueField.setEnabled(false);
    }

    public static void main(String[] args) {
        // Création de la fenêtre principale
        JFrame frame = new JFrame("Inscription Utilisateur");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);

        // Ajout du panneau d'inscription à la fenêtre
        InscriptionPanel inscriptionPanel = new InscriptionPanel();
        frame.add(inscriptionPanel);

        // Affichage de la fenêtre
        frame.setVisible(true);
    }
}