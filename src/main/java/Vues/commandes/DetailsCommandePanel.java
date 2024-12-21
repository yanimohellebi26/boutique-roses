package Vues.commandes;

import model.Commande;
import model.Article;
import model.Produit;
import model.Panier;

import javax.swing.*;
import java.awt.*;
import java.util.Date;

public class DetailsCommandePanel extends JPanel {
    private JLabel labelId;
    private JLabel labelClientNom;
    private JLabel labelClientAdresse;
    private JLabel labelDateCommande;
    private JLabel labelStatut;
    private JLabel labelPrixTotal;
    private JTextArea textAreaArticles;

    public DetailsCommandePanel(Commande commande) {
        setLayout(new BorderLayout());

        // Initialisation des labels
        labelId = new JLabel("ID: " + commande.getId());
        labelClientNom = new JLabel("Client: " + commande.getClientNom());
        labelClientAdresse = new JLabel("Adresse: " + commande.getClientAdresse());
        labelDateCommande = new JLabel("Date: " + commande.getDateCommande());
        labelStatut = new JLabel("Statut: " + commande.getStatut());
        labelPrixTotal = new JLabel("Prix Total: " + commande.calculerPrixTotal() + " €");

        // Initialisation de la zone de texte pour les articles
        textAreaArticles = new JTextArea(10, 30);
        textAreaArticles.setEditable(false);
        for (Article article : commande.getPanier().getArticles()) {
            textAreaArticles.append(article.toString() + "\n");
        }

        // Ajout des composants au panneau
        JPanel panelDetails = new JPanel(new GridLayout(6, 1));
        panelDetails.add(labelId);
        panelDetails.add(labelClientNom);
        panelDetails.add(labelClientAdresse);
        panelDetails.add(labelDateCommande);
        panelDetails.add(labelStatut);
        panelDetails.add(labelPrixTotal);

        add(panelDetails, BorderLayout.NORTH);
        add(new JScrollPane(textAreaArticles), BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        // Création d'une commande pour tester le panneau
        Panier panier = new Panier();
        panier.ajouterArticle(new Produit(1, "Rose", "Belle rose rouge", 2.5, 10, "Roses"));
        panier.ajouterArticle(new Produit(2, "Tulipe", "Tulipe jaune éclatante", 1.5, 15, "Tulipes"));
        Commande commande = new Commande(1, panier, "Dupont Jean", "123 Rue de la Fleur", new Date(), "En cours");

        // Création de la fenêtre principale
        JFrame frame = new JFrame("Détails de la Commande");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        // Ajout du panneau des détails de la commande à la fenêtre
        DetailsCommandePanel detailsCommandePanel = new DetailsCommandePanel(commande);
        frame.add(detailsCommandePanel);

        // Affichage de la fenêtre
        frame.setVisible(true);
    }
}