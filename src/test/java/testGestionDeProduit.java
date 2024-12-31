import java.util.List;
import model.Produit;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import services.GestionCommandes;
import services.GestionProduits;

public class testGestionDeProduit {
  @Test
public void testConstructeur() {
    GestionProduits gestionProduits = new GestionProduits();
    assertTrue(gestionProduits.getTousLesProduits().isEmpty(), "La liste des produits doit être initialisée vide.");
}

@Test
public void testAjouterProduit() {
    GestionProduits gestionProduits = new GestionProduits();
    Produit mockProduit = mock(Produit.class);

    gestionProduits.ajouterProduit(mockProduit);

    assertEquals(1, gestionProduits.getTousLesProduits().size(), "La liste des produits doit contenir un produit après ajout.");
    assertTrue(gestionProduits.getTousLesProduits().contains(mockProduit), "Le produit ajouté doit être présent dans la liste.");
}
@Test
public void testAjouterProduitNull() {
    GestionProduits gestionProduits = new GestionProduits();

    Exception exception = assertThrows(IllegalArgumentException.class, () -> {
        gestionProduits.ajouterProduit(null);
    });
    assertEquals("Le produit ne peut pas être null.", exception.getMessage());
}

@Test
public void testSupprimerProduit() {
    GestionProduits gestionProduits = new GestionProduits();
    Produit mockProduit = mock(Produit.class);
    when(mockProduit.getId()).thenReturn(1);

    gestionProduits.ajouterProduit(mockProduit);
    gestionProduits.supprimerProduit(1);

    assertTrue(gestionProduits.getTousLesProduits().isEmpty(), "La liste des produits doit être vide après suppression.");
}

@Test
public void testSupprimerProduitNonExistant() {
    GestionProduits gestionProduits = new GestionProduits();
    Produit mockProduit = mock(Produit.class);
    when(mockProduit.getId()).thenReturn(1);

    gestionProduits.ajouterProduit(mockProduit);
    gestionProduits.supprimerProduit(2); // ID inexistant

    assertEquals(1, gestionProduits.getTousLesProduits().size(), "La suppression d'un ID inexistant ne doit pas affecter la liste.");
}
@Test
public void testMettreAJourProduit() {
    GestionProduits gestionProduits = new GestionProduits();
    Produit ancienProduit = mock(Produit.class);
    Produit nouveauProduit = mock(Produit.class);
    when(ancienProduit.getId()).thenReturn(1);
    when(nouveauProduit.getId()).thenReturn(1);

    gestionProduits.ajouterProduit(ancienProduit);
    gestionProduits.mettreAJourProduit(nouveauProduit);

    assertEquals(nouveauProduit, gestionProduits.rechercherProduitParId(1), "Le produit doit être mis à jour.");
}

@Test
public void testMettreAJourProduitNonExistant() {
    GestionProduits gestionProduits = new GestionProduits();
    Produit produit = mock(Produit.class);
    when(produit.getId()).thenReturn(1);

    Exception exception = assertThrows(IllegalArgumentException.class, () -> {
        gestionProduits.mettreAJourProduit(produit);
    });
    assertEquals("Produit avec ID 1 non trouvé.", exception.getMessage());
}

@Test
public void testRechercherProduitParId() {
    GestionProduits gestionProduits = new GestionProduits();
    Produit mockProduit = mock(Produit.class);
    when(mockProduit.getId()).thenReturn(1);

    gestionProduits.ajouterProduit(mockProduit);
    Produit result = gestionProduits.rechercherProduitParId(1);

    assertEquals(mockProduit, result, "Le produit avec l'ID 1 doit être retourné.");
}

@Test
public void testRechercherProduitNonExistant() {
    GestionProduits gestionProduits = new GestionProduits();
    Produit result = gestionProduits.rechercherProduitParId(1);

    assertNull(result, "La recherche d'un produit avec un ID inexistant doit retourner null.");
}

@Test
public void testRechercherProduitsParCategorie() {
    GestionProduits gestionProduits = new GestionProduits();
    Produit produit1 = mock(Produit.class);
    Produit produit2 = mock(Produit.class);
    when(produit1.getCategorie()).thenReturn("Fleurs");
    when(produit2.getCategorie()).thenReturn("Bouquets");

    gestionProduits.ajouterProduit(produit1);
    gestionProduits.ajouterProduit(produit2);

    List<Produit> result = gestionProduits.rechercherProduitsParCategorie("Fleurs");

    assertEquals(1, result.size(), "Il doit y avoir un seul produit dans la catégorie 'Fleurs'.");
    assertTrue(result.contains(produit1), "Le produit de la catégorie 'Fleurs' doit être inclus dans les résultats.");
}
@Test
public void testGetTousLesProduits() {
    GestionProduits gestionProduits = new GestionProduits();
    Produit produit1 = mock(Produit.class);
    Produit produit2 = mock(Produit.class);

    gestionProduits.ajouterProduit(produit1);
    gestionProduits.ajouterProduit(produit2);

    List<Produit> result = gestionProduits.getTousLesProduits();

    assertEquals(2, result.size(), "La liste des produits doit contenir tous les produits ajoutés.");
    assertTrue(result.contains(produit1), "Le premier produit doit être présent.");
    assertTrue(result.contains(produit2), "Le second produit doit être présent.");
}

}
