package Vues.accueil;

import model.Fleuriste;

import javax.swing.*;
import java.awt.*;

public class AccueilVendeurPanel extends JPanel {
    private JLabel labelNom;
    private JLabel labelPrenom;
    private JLabel labelEmail;
    private JLabel labelAdresse;
    private JLabel labelBoutique;

    public AccueilVendeurPanel(Fleuriste fleuriste) {
        setLayout(new GridLayout(5, 2));

        // Initialisation des labels
        labelNom = new JLabel(fleuriste.getNom());
        labelPrenom = new JLabel(fleuriste.getPrenom());
        labelEmail = new JLabel(fleuriste.getEmail());
        labelAdresse = new JLabel(fleuriste.getAdresse());
        labelBoutique = new JLabel(fleuriste.getBoutique());

        // Ajout des labels au panneau
        add(new JLabel("Nom:"));
        add(labelNom);
        add(new JLabel("Prénom:"));
        add(labelPrenom);
        add(new JLabel("Email:"));
        add(labelEmail);
        add(new JLabel("Adresse:"));
        add(labelAdresse);
        add(new JLabel("Boutique:"));
        add(labelBoutique);
    }

    public static void main(String[] args) {
        // Création d'un fleuriste pour tester le panneau
        Fleuriste fleuriste = new Fleuriste(1, "Martin", "Pierre", "pierre.martin@example.com", "password123", "456 Rue des Fleurs", "La Belle Fleur");

        // Création de la fenêtre principale
        JFrame frame = new JFrame("Accueil Vendeur");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);

        // Ajout du panneau d'accueil du fleuriste à la fenêtre
        AccueilVendeurPanel accueilVendeurPanel = new AccueilVendeurPanel(fleuriste);
        frame.add(accueilVendeurPanel);

        // Affichage de la fenêtre
        frame.setVisible(true);
    }
}