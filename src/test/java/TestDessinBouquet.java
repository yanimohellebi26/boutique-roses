import Controller.Controller;
import Vues.DessinBouquet;
import Vues.VueAccueilClient;
import Vues.VueAvisClient;
import Vues.VueConnexion;
import Vues.VueCreationDeCompte;
import Vues.VuePanierClient;
import Vues.VuePersonnalisationBouquetClient;
import java.awt.Component;
import java.awt.Container;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.Arrays;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import model.Marguerite;
import model.Panier;
import model.Rose;
import model.Tulipe;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/** Le dessin du bouquet, abonné au contrôleur, et l'habillage des fenêtres client. */
public class TestDessinBouquet {

    private Panier panier;
    private Controller controleur;
    private DessinBouquet dessin;

    @BeforeEach
    void preparer() {
        panier = new Panier();
        controleur = new Controller(panier);
        controleur.choisirPapier("Papier kraft");
        controleur.choisirVase("Vase en verre");
        dessin = new DessinBouquet();
        controleur.abonne(dessin);
        dessin.montrer(controleur.getBouquetEnCours());
    }

    private static int[] pixels(Component c) {
        c.setSize(740, 640);
        BufferedImage img = new BufferedImage(740, 640, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = img.createGraphics();
        c.paint(g);
        g.dispose();
        return img.getRGB(0, 0, 740, 640, null, 0, 740);
    }

    @Test
    void ajouterUneFleurModifieLeDessin() {
        int[] avant = pixels(dessin);
        controleur.ajouterFleur(new Rose());
        int[] rose = pixels(dessin);
        assertFalse(Arrays.equals(avant, rose), "La première rose doit apparaître.");
        controleur.ajouterFleur(new Rose());
        assertFalse(Arrays.equals(rose, pixels(dessin)), "La deuxième rose aussi.");
    }

    @Test
    void retirerLaDerniereFleurRendLeDessinPrecedent() {
        controleur.ajouterFleur(new Rose());
        int[] rose = pixels(dessin);
        controleur.ajouterFleur(new Marguerite());
        controleur.retirerDerniereFleur();
        assertArrayEquals(rose, pixels(dessin));
    }

    @Test
    void changerLePapierOuLeVaseModifieLeDessin() {
        controleur.ajouterFleur(new Tulipe());
        int[] kraft = pixels(dessin);
        controleur.choisirPapier("Papier rose");
        int[] papierRose = pixels(dessin);
        assertFalse(Arrays.equals(kraft, papierRose), "Le papier doit changer.");
        controleur.choisirVase("Vase jetable");
        assertFalse(Arrays.equals(papierRose, pixels(dessin)), "Le vase doit changer.");
    }

    @Test
    void unDessinDesabonneNeChangePlus() {
        int[] avant = pixels(dessin);
        controleur.desabonne(dessin);
        controleur.ajouterFleur(new Rose());
        assertArrayEquals(avant, pixels(dessin));
    }

    @Test
    void chaqueEspeceASaForme() {
        VuePersonnalisationBouquetClient vue = new VuePersonnalisationBouquetClient(new VueAccueilClient(), new Controller(new Panier()));
        JComboBox<?> liste = (JComboBox<?>) TestUtils.getChildNamed(vue, "FleursComboBox");
        JButton ajouter = (JButton) TestUtils.getChildNamed(vue, "AjouterFleurBtn");
        JButton retirer = (JButton) TestUtils.getChildNamed(vue, "RetirerFleurBtn");
        Component d = TestUtils.getChildNamed(vue, "DessinBouquet");
        assertEquals(10, liste.getItemCount());
        java.util.Set<Integer> dessins = new java.util.HashSet<>();
        for (int i = 0; i < liste.getItemCount(); i++) {
            liste.setSelectedIndex(i);
            ajouter.doClick();
            dessins.add(Arrays.hashCode(pixels(d)));
            retirer.doClick();
        }
        assertEquals(10, dessins.size(), "Dix espèces, dix dessins différents.");
    }

    @Test
    void validerGardeLePapierEtLeVasePourLeBouquetSuivant() {
        assertFalse(controleur.validerBouquet(), "Un bouquet sans fleur ne va pas au panier.");
        assertEquals(0, panier.getArticles().size());
        controleur.ajouterFleur(new Rose());
        assertTrue(controleur.validerBouquet());
        assertEquals(1, panier.getArticles().size());
        assertTrue(controleur.getBouquetEnCours().estVide());
        assertEquals("Papier kraft", controleur.getBouquetEnCours().getPapier());
        assertEquals("Vase en verre", controleur.getBouquetEnCours().getVase());
    }

    @Test
    void lePanierAfficheDesPrixADeuxDecimales() {
        controleur.ajouterFleur(new model.Gerbera());
        controleur.ajouterFleur(new Tulipe());
        controleur.validerBouquet();
        VuePanierClient vue = new VuePanierClient(new VueAccueilClient(), panier, controleur);
        String texte = ((JTextArea) TestUtils.getChildNamed(vue, "DescPanier")).getText();
        assertTrue(texte.contains("3,80 €"), texte);
        assertEquals(1, ((Container) TestUtils.getChildNamed(vue, "EtalPanier")).getComponentCount());
    }

    @Test
    void aucunTexteTronqueDansLesFenetresClient() {
        VueAccueilClient accueil = new VueAccueilClient();
        controleur.ajouterFleur(new Rose());
        controleur.validerBouquet();
        for (JFrame f : List.of(new VueCreationDeCompte(), new VueConnexion(), accueil, new VueAvisClient(accueil),
                new VuePersonnalisationBouquetClient(accueil, controleur), new VuePanierClient(accueil, panier, controleur))) {
            f.pack();
            f.validate();
            verifierLargeurs(f.getTitle(), f.getContentPane());
        }
    }

    private static void verifierLargeurs(String fenetre, Container parent) {
        for (Component c : parent.getComponents()) {
            String texte = c instanceof JLabel l ? l.getText() : c instanceof JButton b ? b.getText()
                    : c instanceof JCheckBox k ? k.getText() : null;
            if (texte != null && !texte.isBlank()) {
                Component mesure = c instanceof JLabel ? new JLabel(texte) : null;
                if (mesure != null) {
                    mesure.setFont(c.getFont());
                }
                int voulu = mesure != null ? mesure.getPreferredSize().width : c.getFontMetrics(c.getFont()).stringWidth(texte);
                assertTrue(c.getWidth() >= voulu, fenetre + " : « " + texte + " » est tronqué (" + c.getWidth() + " < " + voulu + ")");
            }
            if (c instanceof JComboBox<?>) {
                continue;
            }
            if (c instanceof Container enfant) {
                verifierLargeurs(fenetre, enfant);
            }
        }
    }
}
