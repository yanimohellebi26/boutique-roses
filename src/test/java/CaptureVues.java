import Controller.Controller;
import Vues.VueAccueilClient;
import Vues.VueAvisClient;
import Vues.VueConnexion;
import Vues.VueCreationDeCompte;
import Vues.VuePanierClient;
import Vues.VuePersonnalisationBouquetClient;
import java.awt.Component;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.SwingUtilities;
import javax.swing.plaf.basic.ComboPopup;
import model.Panier;

/**
 * Rend les fenêtres client hors écran et les enregistre en PNG, à l'échelle 2.
 * Rien n'est affiché à l'écran, mais un serveur X reste nécessaire (xvfb-run sinon).
 *
 * Usage, depuis la racine du dépôt :
 *   mvn -q test-compile exec:java -Dexec.mainClass=CaptureVues -Dexec.classpathScope=test -Dexec.args=docs/captures
 */
public class CaptureVues {

    // Rang des espèces dans la liste
    static final int ROSE = 0, TULIPE = 1, PIVOINE = 2, GERBERA = 3, MARGUERITE = 4,
            CHRYSANTHEME = 5, LYS = 6, ORCHIDEE = 7, JASMIN = 8, LAVANDE = 9;

    static void choisir(JFrame vue, String nom, int index) {
        ((JComboBox<?>) TestUtils.getChildNamed(vue, nom)).setSelectedIndex(index);
    }

    static void cliquer(JFrame vue, String nom) {
        ((JButton) TestUtils.getChildNamed(vue, nom)).doClick();
    }

    static void composer(JFrame vue, int papier, int vase, int... fleurs) {
        choisir(vue, "PapierComboBox", papier);
        choisir(vue, "VaseComboBox", vase);
        for (int f : fleurs) {
            choisir(vue, "FleursComboBox", f);
            cliquer(vue, "AjouterFleurBtn");
        }
    }

    static void rendre(JFrame f, File sortie) throws Exception {
        f.pack();
        f.validate();
        Component contenu = f.getContentPane();
        BufferedImage img = new BufferedImage(contenu.getWidth() * 2, contenu.getHeight() * 2, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = img.createGraphics();
        g.scale(2, 2);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        contenu.printAll(g);
        g.dispose();
        ImageIO.write(img, "png", sortie);
        System.out.println(sortie + " " + img.getWidth() + "x" + img.getHeight());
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
                rendre(new VueAvisClient(accueil), new File(dossier, "avis.png"));

                Panier panier = new Panier();
                Controller controleur = new Controller(panier);
                VuePersonnalisationBouquetClient perso = new VuePersonnalisationBouquetClient(accueil, controleur);
                composer(perso, 0, 0, PIVOINE, ROSE, LYS, LAVANDE, ROSE, MARGUERITE, PIVOINE, TULIPE, MARGUERITE);
                rendre(perso, new File(dossier, "personnalisation-bouquet.png"));

                // Trois bouquets au panier
                cliquer(perso, "ValiderBtn");
                composer(perso, 1, 1, TULIPE, GERBERA, JASMIN, TULIPE, CHRYSANTHEME);
                cliquer(perso, "ValiderBtn");
                composer(perso, 2, 0, ORCHIDEE, LAVANDE, ORCHIDEE);
                cliquer(perso, "ValiderBtn");
                rendre(new VuePanierClient(accueil, panier, controleur), new File(dossier, "panier.png"));

                // États limites, pour la relecture : gardés hors du dépôt
                if (args.length > 1) {
                    File limites = new File(args[1]);
                    limites.mkdirs();
                    rendre(perso, new File(limites, "bouquet-vide.png"));
                    composer(perso, 1, 1, LAVANDE);
                    rendre(perso, new File(limites, "une-tige.png"));
                    composer(perso, 2, 1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 0, 0, 5, 5, 5, 5);
                    rendre(perso, new File(limites, "bouquet-plein.png"));
                    JComboBox<?> liste = (JComboBox<?>) TestUtils.getChildNamed(perso, "FleursComboBox");
                    JList<?> choix = ((ComboPopup) liste.getUI().getAccessibleChild(liste, 0)).getList();
                    choix.setSize(330, choix.getPreferredSize().height);
                    choix.setSelectedIndex(CHRYSANTHEME);
                    BufferedImage img = new BufferedImage(660, choix.getHeight() * 2, BufferedImage.TYPE_INT_RGB);
                    Graphics2D g = img.createGraphics();
                    g.scale(2, 2);
                    choix.paint(g);
                    g.dispose();
                    ImageIO.write(img, "png", new File(limites, "liste-fleurs.png"));
                    Panier rien = new Panier();
                    rendre(new VuePanierClient(accueil, rien, new Controller(rien)), new File(limites, "panier-vide.png"));
                    VueCreationDeCompte compte = new VueCreationDeCompte();
                    compte.getRootPane().getDefaultButton().doClick();
                    rendre(compte, new File(limites, "compte-erreurs.png"));
                }
            } catch (Exception e) {
                // Sans arrêt explicite, le fil graphique garderait la JVM ouverte
                e.printStackTrace();
                System.exit(1);
            }
        });
        System.exit(0);
    }
}
