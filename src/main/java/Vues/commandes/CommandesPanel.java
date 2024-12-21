package Vues.commandes;

import model.Commande;
import model.Panier;  
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Arrays;
import java.util.Date;

public class CommandesPanel extends JPanel {
    private JTable table;
    private CommandesTableModel tableModel;

    public CommandesPanel(List<Commande> commandes) {
        setLayout(new BorderLayout());

        // Création du modèle de table
        tableModel = new CommandesTableModel(commandes);

        // Création de la table
        table = new JTable(tableModel);

        // Ajout de la table à un JScrollPane pour permettre le défilement
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        // Création de quelques commandes pour tester le panneau
        List<Commande> commandes = Arrays.asList(
            new Commande(1, new Panier(), "Dupont Jean", "123 Rue de la Fleur", new Date(), "En cours"),
            new Commande(2, new Panier(), "Martin Pierre", "456 Rue des Fleurs", new Date(), "Livrée")
        );

        // Création de la fenêtre principale
        JFrame frame = new JFrame("Liste des Commandes");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);

        // Ajout du panneau des commandes à la fenêtre
        CommandesPanel commandesPanel = new CommandesPanel(commandes);
        frame.add(commandesPanel);

        // Affichage de la fenêtre
        frame.setVisible(true);
    }
}