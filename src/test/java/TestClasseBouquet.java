import model.Bouquet;
import model.Fleur;
import model.Rose;
import model.Tulipe;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BouquetTest {
    private Bouquet bouquet;

    @BeforeEach
    void setUp() {
        bouquet = new Bouquet();
    }

    @Test
    void testAjouterFleur() {
        Fleur mockFleur = mock(Fleur.class);
        bouquet.ajouterFleur(mockFleur);

        assertEquals(1, bouquet.getFleurs().size(), "La taille du bouquet doit être 1 après l'ajout.");
        assertTrue(bouquet.getFleurs().contains(mockFleur), "La fleur ajoutée doit être présente dans le bouquet.");
    }

    @Test
    void testAjouterFleurInvalide() {
        assertThrows(IllegalArgumentException.class, () -> bouquet.ajouterFleur(null), "Ajouter une fleur nulle doit lancer une exception.");
    }

    @Test
    void testSupprimerFleur() {
        Fleur mockFleur = mock(Fleur.class);
        bouquet.ajouterFleur(mockFleur);
        bouquet.supprimerFleur(mockFleur);

        assertEquals(0, bouquet.getFleurs().size(), "La taille du bouquet doit être 0 après la suppression.");
        assertFalse(bouquet.getFleurs().contains(mockFleur), "La fleur supprimée ne doit plus être présente dans le bouquet.");
    }

    @Test
    void testCalculerPrixTotal() {
        Fleur fleur1 = mock(Fleur.class);
        Fleur fleur2 = mock(Fleur.class);

        when(fleur1.getPrix()).thenReturn(10.0);
        when(fleur2.getPrix()).thenReturn(15.0);

        bouquet.ajouterFleur(fleur1);
        bouquet.ajouterFleur(fleur2);

        assertEquals(25.0, bouquet.calculerPrixTotal(), "Le prix total doit être la somme des prix des fleurs.");
    }

    @Test
    void testSetPapier() {
        bouquet.setPapier("Papier rose");

        assertEquals("Papier rose", bouquet.getPapier(), "Le papier doit être correctement défini.");
    }

    @Test
    void testSetVase() {
        bouquet.setVase("Vase en verre");

        assertEquals("Vase en verre", bouquet.getVase(), "Le vase doit être correctement défini.");
    }

    @Test
    void testSetDescription() {
        bouquet.setDescription("Fleurs fraîches");

        assertEquals("Fleurs fraîches", bouquet.getDescription(), "La description doit être correctement définie.");
    }

   @Test
void testToString() {
    Rose rose = new Rose();
    Tulipe tulipe = new Tulipe();
    bouquet.ajouterFleur(rose);
    bouquet.ajouterFleur(tulipe);

    // Définir le papier et le vase
    bouquet.setPapier("Papier kraft");
    bouquet.setVase("Vase en verre");

    // Construction de la chaîne attendue
   String expected = "Bouquet :\n" + rose.toString()+"\n"+tulipe.toString()+"\n"+"Papier :Papier kraft\nVase :Vase en verre\nPrix total : "+bouquet.calculerPrixTotal()+" €";
    String result = bouquet.toString();
    assertEquals(expected.trim(), result.trim(), "La méthode toString doit retourner une chaîne formatée correctement.");
}
}


