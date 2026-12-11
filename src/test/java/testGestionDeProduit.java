import java.util.List;
import model.Produit;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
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
public void testMettreAJourProduit_Succes() {
    // Création de l'instance de GestionProduits
    GestionProduits gestionProduits = new GestionProduits();

    // Création des produits mockés
    Produit ancienProduit = mock(Produit.class);
    Produit nouveauProduit = mock(Produit.class);

    // Configuration des ID des produits
    when(ancienProduit.getId()).thenReturn(1);
    when(nouveauProduit.getId()).thenReturn(1);

    // Ajout de l'ancien produit à la liste
    gestionProduits.ajouterProduit(ancienProduit);

    // Mise à jour du produit
    gestionProduits.mettreAJourProduit(nouveauProduit);

    // Vérification
    Produit result = gestionProduits.rechercherProduitParId(1);
    assertEquals(nouveauProduit, result, "Le produit doit être mis à jour avec les nouvelles informations.");
}

@Test
public void testMettreAJourProduit_NonExistant() {
    // Création de l'instance de GestionProduits
    GestionProduits gestionProduits = new GestionProduits();

    // Création d'un produit mocké
    Produit produit = mock(Produit.class);

    // Configuration de l'ID du produit
    when(produit.getId()).thenReturn(999);

    // Tentative de mise à jour d'un produit inexistant
    Exception exception = assertThrows(IllegalArgumentException.class, () -> {
        gestionProduits.mettreAJourProduit(produit);
    });

    // Vérification de l'exception
    assertEquals("Produit avec ID 999 non trouvé.", exception.getMessage(), "Un message d'erreur approprié doit être renvoyé.");
}


@Test
public void testRechercherProduitsParCategorie_Succes() {
    // Création de l'instance de GestionProduits
    GestionProduits gestionProduits = new GestionProduits();

    // Création des produits mockés
    Produit produit1 = mock(Produit.class);
    Produit produit2 = mock(Produit.class);
    Produit produit3 = mock(Produit.class);

    // Configuration des catégories des produits
    when(produit1.getId()).thenReturn(1);
    when(produit2.getId()).thenReturn(2);
    when(produit3.getId()).thenReturn(3);
    when(produit1.getCategorie()).thenReturn("Fleurs");
    when(produit2.getCategorie()).thenReturn("Bouquets");
    when(produit3.getCategorie()).thenReturn("Fleurs");

    // Ajout des produits à la liste
    gestionProduits.ajouterProduit(produit1);
    gestionProduits.ajouterProduit(produit2);
    gestionProduits.ajouterProduit(produit3);

    // Recherche de produits dans la catégorie "Fleurs"
    List<Produit> result = gestionProduits.rechercherProduitsParCategorie("Fleurs");

    // Vérifications
    assertEquals(2, result.size(), "Il doit y avoir 2 produits dans la catégorie 'Fleurs'.");
    assertTrue(result.contains(produit1), "Le produit 1 doit être inclus dans les résultats.");
    assertTrue(result.contains(produit3), "Le produit 3 doit être inclus dans les résultats.");
}

@Test
public void testRechercherProduitsParCategorie_Vide() {
    // Création de l'instance de GestionProduits
    GestionProduits gestionProduits = new GestionProduits();

    // Création des produits mockés
    Produit produit1 = mock(Produit.class);
    Produit produit2 = mock(Produit.class);

    // Configuration des catégories des produits
    when(produit1.getId()).thenReturn(1);
    when(produit2.getId()).thenReturn(2);
    when(produit1.getCategorie()).thenReturn("Bouquets");
    when(produit2.getCategorie()).thenReturn("Plantes");

    // Ajout des produits à la liste
    gestionProduits.ajouterProduit(produit1);
    gestionProduits.ajouterProduit(produit2);

    // Recherche de produits dans une catégorie inexistante
    List<Produit> result = gestionProduits.rechercherProduitsParCategorie("Fleurs");

    // Vérifications
    assertTrue(result.isEmpty(), "La liste des résultats doit être vide pour une catégorie inexistante.");
}

@Test
public void testRechercherProduitsParCategorie_Null() {
    // Création de l'instance de GestionProduits
    GestionProduits gestionProduits = new GestionProduits();

    // Création des produits mockés
    Produit produit1 = mock(Produit.class);
    Produit produit2 = mock(Produit.class);

    // Configuration des catégories des produits
    when(produit1.getId()).thenReturn(1);
    when(produit2.getId()).thenReturn(2);
    when(produit1.getCategorie()).thenReturn("Bouquets");
    when(produit2.getCategorie()).thenReturn("Fleurs");

    // Ajout des produits à la liste
    gestionProduits.ajouterProduit(produit1);
    gestionProduits.ajouterProduit(produit2);

    // Recherche de produits avec une catégorie null
    List<Produit> result = gestionProduits.rechercherProduitsParCategorie(null);

    // Vérifications
    assertTrue(result.isEmpty(), "La liste des résultats doit être vide pour une catégorie null.");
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
    when(produit1.getId()).thenReturn(1);
    when(produit2.getId()).thenReturn(2);
    when(produit1.getCategorie()).thenReturn("Fleurs");
    when(produit2.getCategorie()).thenReturn("Bouquets");

    gestionProduits.ajouterProduit(produit1);
    gestionProduits.ajouterProduit(produit2);

    List<Produit> result = gestionProduits.rechercherProduitsParCategorie("Fleurs");

    assertEquals(1, result.size(), "Il doit y avoir un seul produit dans la catégorie 'Fleurs'.");
    assertTrue(result.contains(produit1), "Le produit de la catégorie 'Fleurs' doit être inclus dans les résultats.");
}


@Test
public void testRechercherProduitParId_Succes() {
    // Création de l'instance de GestionProduits
    GestionProduits gestionProduits = new GestionProduits();

    // Création d'un produit mocké
    Produit produit = mock(Produit.class);

    // Configuration de l'ID du produit
    when(produit.getId()).thenReturn(1);

    // Ajout du produit à la liste
    gestionProduits.ajouterProduit(produit);

    // Recherche du produit par ID
    Produit result = gestionProduits.rechercherProduitParId(1);

    // Vérifications
    assertNotNull(result, "Le produit recherché ne doit pas être null.");
    assertEquals(produit, result, "Le produit retourné doit correspondre au produit ajouté.");
}

@Test
public void testRechercherProduitParId_Inexistant() {
    // Création de l'instance de GestionProduits
    GestionProduits gestionProduits = new GestionProduits();

    // Recherche d'un produit avec un ID inexistant
    Produit result = gestionProduits.rechercherProduitParId(999);

    // Vérification
    assertNull(result, "La recherche d'un produit inexistant doit retourner null.");
}

@Test
public void testRechercherProduitParId_AvecListeVide() {
    GestionProduits gestionProduits = new GestionProduits();

    // Recherche d'un produit avec une liste de produits vide
    Produit result = gestionProduits.rechercherProduitParId(1);

    // Vérification
    assertNull(result, "La recherche dans une liste vide doit retourner null.");
}


@Test
public void testAjouterProduit_Succes() {
    // Création de l'instance de GestionProduits
    GestionProduits gestionProduits = new GestionProduits();

    // Création d'un produit mocké
    Produit produit = mock(Produit.class);
    when(produit.getId()).thenReturn(1);

    // Ajout du produit
    gestionProduits.ajouterProduit(produit);

    // Vérifications
    assertEquals(1, gestionProduits.getTousLesProduits().size(), "La liste des produits doit contenir un produit après l'ajout.");
    assertTrue(gestionProduits.getTousLesProduits().contains(produit), "Le produit ajouté doit être présent dans la liste.");
}

@Test
public void testAjouterProduit_Null() {
    // Création de l'instance de GestionProduits
    GestionProduits gestionProduits = new GestionProduits();

    // Tentative d'ajout d'un produit null
    Exception exception = assertThrows(IllegalArgumentException.class, () -> {
        gestionProduits.ajouterProduit(null);
    });

    // Vérification de l'exception
    assertEquals("Le produit ne peut pas être null.", exception.getMessage(), "Un message d'erreur approprié doit être levé.");
}

@Test
public void testAjouterProduit_Duplication() {
    // Création de l'instance de GestionProduits
    GestionProduits gestionProduits = new GestionProduits();

    // Création de deux produits avec le même ID
    Produit produit1 = mock(Produit.class);
    Produit produit2 = mock(Produit.class);
    when(produit1.getId()).thenReturn(1);
    when(produit2.getId()).thenReturn(1);

    // Ajout du premier produit
    gestionProduits.ajouterProduit(produit1);

    // Tentative d'ajout du deuxième produit avec le même ID
    Exception exception = assertThrows(IllegalArgumentException.class, () -> {
        gestionProduits.ajouterProduit(produit2);
    });

    // Vérification de l'exception
    assertEquals("Un produit avec cet ID existe déjà.", exception.getMessage(), "Un message d'erreur approprié doit être levé.");
}

@Test
public void testGestionProduits_Constructeur() {
    // Création de l'instance de GestionProduits
    GestionProduits gestionProduits = new GestionProduits();

    // Vérification que la liste des produits est initialisée correctement
    assertNotNull(gestionProduits.getTousLesProduits(), "La liste des produits doit être initialisée et non null.");
    assertTrue(gestionProduits.getTousLesProduits().isEmpty(), "La liste des produits doit être vide à l'initialisation.");
}


@Test
public void testSupprimerProduit_Succes() {
    // Création de l'instance de GestionProduits
    GestionProduits gestionProduits = new GestionProduits();

    // Création d'un produit mocké
    Produit produit = mock(Produit.class);
    when(produit.getId()).thenReturn(1);

    // Ajout du produit à la liste
    gestionProduits.ajouterProduit(produit);

    // Suppression du produit
    gestionProduits.supprimerProduit(1);

    // Vérifications
    assertTrue(gestionProduits.getTousLesProduits().isEmpty(), "La liste des produits doit être vide après suppression.");
    assertFalse(gestionProduits.getTousLesProduits().contains(produit), "Le produit supprimé ne doit plus être présent dans la liste.");
}

@Test
public void testSupprimerProduit_NonExistant() {
    // Création de l'instance de GestionProduits
    GestionProduits gestionProduits = new GestionProduits();

    // Création d'un produit mocké
    Produit produit = mock(Produit.class);
    when(produit.getId()).thenReturn(1);

    // Ajout d'un produit
    gestionProduits.ajouterProduit(produit);

    // Tentative de suppression d'un produit avec un ID inexistant
    gestionProduits.supprimerProduit(999);

    // Vérifications
    assertEquals(1, gestionProduits.getTousLesProduits().size(), "La suppression d'un produit inexistant ne doit pas affecter la liste.");
    assertTrue(gestionProduits.getTousLesProduits().contains(produit), "Le produit existant doit toujours être présent.");
}

@Test
public void testSupprimerProduit_ListeVide() {
    // Création de l'instance de GestionProduits
    GestionProduits gestionProduits = new GestionProduits();

    // Tentative de suppression d'un produit dans une liste vide
    gestionProduits.supprimerProduit(1);

    // Vérification
    assertTrue(gestionProduits.getTousLesProduits().isEmpty(), "La liste des produits doit rester vide après une suppression dans une liste vide.");
}

@Test
public void testGetTousLesProduits_Vide() {
    // Création de l'instance de GestionProduits
    GestionProduits gestionProduits = new GestionProduits();

    // Appel de la méthode pour récupérer tous les produits
    List<Produit> produits = gestionProduits.getTousLesProduits();

    // Vérifications
    assertNotNull(produits, "La liste des produits ne doit pas être null.");
    assertTrue(produits.isEmpty(), "La liste des produits doit être vide initialement.");
}

@Test
public void testGetTousLesProduits_AvecProduits() {
    // Création de l'instance de GestionProduits
    GestionProduits gestionProduits = new GestionProduits();

    // Création de produits mockés
    Produit produit1 = mock(Produit.class);
    Produit produit2 = mock(Produit.class);
    when(produit1.getId()).thenReturn(1);
    when(produit2.getId()).thenReturn(2);

    // Ajout des produits
    gestionProduits.ajouterProduit(produit1);
    gestionProduits.ajouterProduit(produit2);

    // Appel de la méthode pour récupérer tous les produits
    List<Produit> produits = gestionProduits.getTousLesProduits();

    // Vérifications
    assertNotNull(produits, "La liste des produits ne doit pas être null.");
    assertEquals(2, produits.size(), "La liste des produits doit contenir deux éléments.");
    assertTrue(produits.contains(produit1), "La liste doit contenir le premier produit ajouté.");
    assertTrue(produits.contains(produit2), "La liste doit contenir le deuxième produit ajouté.");
}


}
