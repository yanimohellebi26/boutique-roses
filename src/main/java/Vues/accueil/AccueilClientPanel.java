package Vues.accueil;

import model.Client;

import javax.swing.*;
import java.awt.*;

public class AccueilClientPanel extends JPanel {
    private JLabel labelNom;
    private JLabel labelPrenom;
    private JLabel labelEmail;
    private JLabel labelAdresse;
    private JLabel labelPreferences;

    public AccueilClientPanel(Client client) {
        setLayout(new GridLayout(5, 2));

        // Initialisation des labels
        labelNom = new JLabel("Nom: " + client.getNom());
        labelPrenom = new JLabel("Prénom: " + client.getPrenom());
        labelEmail = new JLabel("Email: " + client.getEmail());
        labelAdresse = new JLabel("Adresse: " + client.getAdresse());
        labelPreferences = new JLabel("Préférences: " + client.getPreferences());

        // Ajout des labels au panneau
        add(new JLabel("Nom:"));
        add(labelNom);
        add(new JLabel("Prénom:"));
        add(labelPrenom);
        add(new JLabel("Email:"));
        add(labelEmail);
        add(new JLabel("Adresse:"));
        add(labelAdresse);
        add(new JLabel("Préférences:"));
        add(labelPreferences);
    }

    public static void main(String[] args) {
        // Création d'un client pour tester le panneau
        Client client = new Client(1, "Dupont", "Jean", "jean.dupont@example.com", "password123", "123 Rue de la Fleur", "Roses");

        // Création de la fenêtre principale
        JFrame frame = new JFrame("Accueil Client");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);

        // Ajout du panneau d'accueil du client à la fenêtre
        AccueilClientPanel accueilClientPanel = new AccueilClientPanel(client);
        frame.add(accueilClientPanel);

        // Affichage de la fenêtre
        frame.setVisible(true);
    }
}