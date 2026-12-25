import Vues.VueAccueilClient;
import Vues.VueCreationDeCompte;
import Vues.VueDetailsBoutiqueFleuriste;
import dao.UtilisateurDAO;
import java.awt.Window;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.List;
import java.util.stream.Stream;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import model.Client;
import model.Utilisateur;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** L'écran d'inscription sur une vraie base SQLite, créée dans un dossier temporaire. */
public class TestCreationDeCompte {

    private static final String EMAIL = "camille@example.com";

    @TempDir
    Path dossier;
    private String url;

    @BeforeEach
    void preparer() {
        url = "jdbc:sqlite:" + dossier.resolve("comptes.db");
    }

    @AfterEach
    void fermerLesFenetres() throws Exception {
        SwingUtilities.invokeAndWait(() -> Stream.of(Window.getWindows()).forEach(Window::dispose));
    }

    private VueCreationDeCompte inscrire(String base, String role, String email) throws Exception {
        VueCreationDeCompte[] vue = new VueCreationDeCompte[1];
        SwingUtilities.invokeAndWait(() -> {
            VueCreationDeCompte v = new VueCreationDeCompte(base);
            vue[0] = v;
            v.setVisible(true);
            ((JCheckBox) TestUtils.getChildNamed(v, role)).setSelected(true);
            saisir(v, "PrenomTextField", "Camille");
            saisir(v, "NomTextField", "Durand");
            saisir(v, "EmailTextField", email);
            saisir(v, "MDPField", "essai-123");
            saisir(v, "NumRueField", "12");
            saisir(v, "RueField", "rue des Lilas");
            saisir(v, "CPField", "69001");
            ((JButton) TestUtils.getChildNamed(v, "CreerCompteBtn")).doClick();
        });
        return vue[0];
    }

    private static void saisir(VueCreationDeCompte vue, String champ, String texte) {
        ((JTextField) TestUtils.getChildNamed(vue, champ)).setText(texte);
    }

    private static String message(VueCreationDeCompte vue) {
        return ((JTextArea) TestUtils.getChildNamed(vue, "MessageLabel")).getText();
    }

    private static boolean ouverte(Class<? extends Window> type) {
        return Stream.of(Window.getWindows()).anyMatch(f -> type.isInstance(f) && f.isVisible());
    }

    private List<Utilisateur> comptes() throws Exception {
        try (Connection connexion = DriverManager.getConnection(url)) {
            return new UtilisateurDAO(connexion).obtenirTousLesUtilisateurs();
        }
    }

    private void creerCompteExistant() throws Exception {
        try (Connection connexion = DriverManager.getConnection(url)) {
            UtilisateurDAO dao = new UtilisateurDAO(connexion);
            dao.creerTableUtilisateurs();
            dao.ajouterUtilisateur(new Client(1, "Martin", "Alex", EMAIL, "autre-456", "3 rue Haute 69005", "Roses"));
        }
    }

    private static void resteSurInscription(VueCreationDeCompte vue) {
        assertTrue(vue.isVisible(), "L'écran d'inscription doit rester ouvert.");
        assertFalse(ouverte(VueAccueilClient.class), "L'accueil client ne doit pas s'ouvrir.");
        assertFalse(ouverte(VueDetailsBoutiqueFleuriste.class), "L'écran fleuriste ne doit pas s'ouvrir.");
        assertEquals("Durand", ((JTextField) TestUtils.getChildNamed(vue, "NomTextField")).getText(),
                "La saisie doit être conservée.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"ClientCheckBox", "FleuristeCheckBox"})
    void emailDejaPrisGardeLEcranEtLeDit(String role) throws Exception {
        creerCompteExistant();
        VueCreationDeCompte vue = inscrire(url, role, EMAIL);
        resteSurInscription(vue);
        assertTrue(message(vue).contains("existe déjà"), "Message affiché : " + message(vue));
        assertEquals(1, comptes().size());
        assertEquals("Martin", comptes().get(0).getNom());
    }

    @ParameterizedTest
    @ValueSource(strings = {"ClientCheckBox", "FleuristeCheckBox"})
    void baseInaccessibleGardeLEcranEtLeDit(String role) throws Exception {
        // Un dossier n'est pas une base : SQLite ne peut pas l'ouvrir
        VueCreationDeCompte vue = inscrire("jdbc:sqlite:" + dossier, role, EMAIL);
        resteSurInscription(vue);
        assertTrue(message(vue).contains("inaccessible"), "Message affiché : " + message(vue));
    }

    @Test
    void clientInscritArriveALAccueil() throws Exception {
        VueCreationDeCompte vue = inscrire(url, "ClientCheckBox", EMAIL);
        assertFalse(vue.isVisible());
        assertTrue(ouverte(VueAccueilClient.class));
        assertEquals(List.of(EMAIL), comptes().stream().map(Utilisateur::getEmail).toList());
    }

    @Test
    void fleuristeInscritArriveASaBoutique() throws Exception {
        VueCreationDeCompte vue = inscrire(url, "FleuristeCheckBox", EMAIL);
        assertFalse(vue.isVisible());
        assertTrue(ouverte(VueDetailsBoutiqueFleuriste.class));
        assertEquals(List.of(EMAIL), comptes().stream().map(Utilisateur::getEmail).toList());
    }
}
