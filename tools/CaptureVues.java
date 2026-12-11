import Controller.Controller;
import Vues.VueAccueilClient;
import Vues.VueConnexion;
import Vues.VueCreationDeCompte;
import Vues.VuePanierClient;
import Vues.VuePersonnalisationBouquetClient;
import java.awt.Component;
import java.awt.Container;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import model.Panier;

/**
 * Rend les principales fenêtres Swing hors écran et les enregistre en PNG.
 * Rien n'est affiché à l'écran, mais un serveur X reste nécessaire (xvfb-run sinon).
 *
 * Usage, depuis la racine du dépôt :
 *   mvn -q compile
 *   java -cp target/classes tools/CaptureVues.java docs/captures
 */
public class CaptureVues {

    static Component trouver(Component parent, String nom) {
        if (nom.equals(parent.getName())) {
            return parent;
        }
        if (parent instanceof Container c) {
            for (Component enfant : c.getComponents()) {
                Component r = trouver(enfant, nom);
                if (r != null) {
                    return r;
                }
            }
        }
        return null;
    }

    static void choisir(JFrame vue, String nom, int index) {
        ((JComboBox<?>) trouver(vue, nom)).setSelectedIndex(index);
    }

    static void rendre(JFrame f, File sortie) throws Exception {
        f.pack();
        f.validate();
        Component contenu = f.getContentPane();
        BufferedImage img = new BufferedImage(contenu.getWidth(), contenu.getHeight(), BufferedImage.TYPE_INT_RGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        contenu.printAll(g);
        g.dispose();
        ImageIO.write(img, "png", sortie);
        System.out.println(sortie + " " + img.getWidth() + "x" + img.getHeight());
        f.dispose();
    }

    public static void main(String[] args) throws Exception {
        File dossier = new File(args.length > 0 ? args[0] : "docs/captures");
        dossier.mkdirs();
        SwingUtilities.invokeAndWait(() -> {
            try {
                rendre(new VueCreationDeCompte(), new File(dossier, "creation-compte.png"));
                rendre(new VueConnexion(), new File(dossier, "connexion.png"));
                VueAccueilClient accueil = new VueAccueilClient();
                rendre(accueil, new File(dossier, "accueil-client.png"));

                // Bouquet en cours : Tulipe, papier rose, vase jetable
                Panier panier = new Panier();
                Controller controleur = new Controller(panier);
                VuePersonnalisationBouquetClient perso = new VuePersonnalisationBouquetClient(accueil, controleur);
                choisir(perso, "FleursComboBox", 3);
                choisir(perso, "PapierComboBox", 1);
                choisir(perso, "VaseComboBox", 1);
                rendre(perso, new File(dossier, "personnalisation-bouquet.png"));

                // Même bouquet validé, puis panier
                VuePersonnalisationBouquetClient perso2 = new VuePersonnalisationBouquetClient(accueil, controleur);
                choisir(perso2, "FleursComboBox", 3);
                choisir(perso2, "PapierComboBox", 1);
                choisir(perso2, "VaseComboBox", 1);
                ((JButton) trouver(perso2, "ValiderBtn")).doClick();
                VuePanierClient vuePanier = new VuePanierClient(accueil, panier, controleur);
                vuePanier.miseAJour(panier); // comme VueAccueilClient à l'ouverture du panier
                rendre(vuePanier, new File(dossier, "panier.png"));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        System.exit(0);
    }
}
