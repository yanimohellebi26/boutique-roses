
import Vues.VueAccueilClient;
import org.assertj.swing.edt.GuiActionRunner;
import org.assertj.swing.fixture.FrameFixture;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.swing.*;
import static org.junit.jupiter.api.Assertions.assertNotNull;
public class testVueAccueilClient {
   private FrameFixture frame;

    @BeforeEach
    public void setUp() {
        VueAccueilClient vueAccueilClient = GuiActionRunner.execute(VueAccueilClient::new);
        frame = new FrameFixture(vueAccueilClient);
        frame.show(); 
        frame.show(); 
    }

    @AfterEach
    public void tearDown() {
        frame.cleanUp();
    }
    
    @Test
    public void testInitialisationComposants() {

        assertNotNull(frame.label("LabelPanier"));
        assertNotNull(frame.label("LabelDeconnexion"));
        assertNotNull(frame.label("LabelAvis"));
        assertNotNull(frame.button("PanierBtn"));
        assertNotNull(frame.button("DeconnexionBtn"));
        assertNotNull(frame.button("Personnaliserbtn"));
    }
    
    @Test
    public void testInitImages() {

        JLabel labelPanier = frame.label("LabelPanier").target();
        JLabel labelDeconnexion = frame.label("LabelDeconnexion").target();
        JLabel labelAvis = frame.label("LabelAvis").target();

        assertNotNull(labelPanier.getIcon(), "L'icône du panier doit être initialisée.");
        assertNotNull(labelDeconnexion.getIcon(), "L'icône de déconnexion doit être initialisée.");
        assertNotNull(labelAvis.getIcon(), "L'icône des avis doit être initialisée.");
    }
    
    @Test
    public void testBoutonPanierAction() {

        frame.button("PanierBtn").click();

        assertNotNull(frame.target().isVisible());
    }
   @Test
    public void testBoutonPersonnaliserAction() {
        frame.button("Personnaliserbtn").click();

        assertNotNull(frame.target().isVisible());
    }
    
    
     @Test
    public void testBoutonDeconnexionAction() {
        frame.button("DeconnexionBtn").click();

        assertNotNull(frame.target().isVisible());
    }
    
    @Test
    public void testBoutonAvisAction() {
        frame.button("AvisBtn").click();

        assertNotNull(frame.target().isVisible());
    }

    @Test
    public void testBoutonBouquet1Action() {
        frame.button("BtnBqt1").click();

        assertNotNull(frame.target().isVisible());
    }
    
    @Test
    public void testBoutonBouquet2Action() {
        frame.button("BtnBqt2").click();

        assertNotNull(frame.target().isVisible());
    }

    @Test
    public void testBoutonBouquet3Action() {
        frame.button("BtnBqt3").click();

        assertNotNull(frame.target().isVisible());
    }

}
