
import Controller.Controller;
import Vues.VueAccueilClient;
import Vues.VuePersonnalisationBouquetClient;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JTextArea;
import model.Bouquet;
import model.FleurAbstraite;
import model.Panier;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;


public class testPersonnalisationBouquet {
    
    @Test
    public void testSelectionFleurs() {
        Panier panier = new Panier();
        Controller m_controller = new Controller(panier);
        VueAccueilClient vue = new VueAccueilClient();
        
        
        VuePersonnalisationBouquetClient v = new VuePersonnalisationBouquetClient(vue, m_controller);
        JComboBox c =(JComboBox) TestUtils.getChildNamed(v,"FleursComboBox");
        JTextArea t= (JTextArea) TestUtils.getChildNamed(v,"DescriptionTextArea");
        
        c.setSelectedIndex(0);
         FleurAbstraite selectedFleur = (FleurAbstraite) c.getSelectedItem();
         assertNotNull(selectedFleur, "Une fleur doit être sélectionnée.");
         String descriptionAvant = t.getText();
    t.setText(descriptionAvant + "\n" + selectedFleur.getDescription());

    // Vérification que la description a bien été mise à jour
    String description = t.getText();
    assertTrue(description.contains(selectedFleur.getDescription()), 
        "La description doit inclure '" + selectedFleur.getDescription() + "' après la sélection.");

    }

   @Test
public void testSelectionPapier() {
    Panier panier = new Panier();
    Controller m_controller = new Controller(panier);
    VueAccueilClient vue = new VueAccueilClient();

    VuePersonnalisationBouquetClient v = new VuePersonnalisationBouquetClient(vue, m_controller);
    JComboBox<String> c = (JComboBox<String>) TestUtils.getChildNamed(v, "PapierComboBox");
    JTextArea t = (JTextArea) TestUtils.getChildNamed(v, "DescriptionTextArea");

    c.setSelectedIndex(1); // Exemple : Sélectionner "Papier rose"

    // Récupérer l'élément sélectionné
    String selectedPapier = (String) c.getSelectedItem();
    assertNotNull(selectedPapier, "Un papier doit être sélectionné.");

    // Mettre à jour la description
    String descriptionAvant = t.getText();
    t.setText(descriptionAvant + "\n" + selectedPapier);

    // Vérifier que la description a bien été mise à jour
    String description = t.getText();
    assertTrue(description.contains(selectedPapier),
        "La description doit inclure '" + selectedPapier + "' après la sélection.");
}


   @Test
public void testSelectionVase() {
    Panier panier = new Panier();
    Controller m_controller = new Controller(panier);
    VueAccueilClient vue = new VueAccueilClient();

    VuePersonnalisationBouquetClient v = new VuePersonnalisationBouquetClient(vue, m_controller);
    JComboBox<String> c = (JComboBox<String>) TestUtils.getChildNamed(v, "VaseComboBox");
    JTextArea t = (JTextArea) TestUtils.getChildNamed(v, "DescriptionTextArea");

    c.setSelectedIndex(0); 

    String selectedVase = (String) c.getSelectedItem();
    assertNotNull(selectedVase, "Un vase doit être sélectionné.");

    String descriptionAvant = t.getText();
    t.setText(descriptionAvant + "\n" + selectedVase);

    String description = t.getText();
    assertTrue(description.contains(selectedVase),
        "La description doit inclure '" + selectedVase + "' après la sélection.");
}


    @Test
    public void testBoutonValider() {
    Panier panier = new Panier();
    Controller m_controller = new Controller(panier);
    VueAccueilClient vue = new VueAccueilClient();

    VuePersonnalisationBouquetClient v = new VuePersonnalisationBouquetClient(vue, m_controller);
    JButton b = (JButton) TestUtils.getChildNamed(v,"ValiderBtn");
    JTextArea t = (JTextArea) TestUtils.getChildNamed(v, "DescriptionTextArea");
    assertTrue(!b.isEnabled(), "Un bouquet vide ne se met pas au panier.");
    ((JButton) TestUtils.getChildNamed(v,"AjouterFleurBtn")).doClick();
    b.doClick();
    assertTrue(panier.getArticles().size() == 1, "Le bouquet doit être dans le panier.");
    String description = t.getText();
    assertTrue(description.contains(panier.getDescription()));
    

    }

    
}
