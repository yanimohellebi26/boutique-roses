import model.Commande;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import services.GestionCommandes;

public class testGestionCommande {
 @Test
public void testConstructeur() {
    GestionCommandes gestionCommandes = new GestionCommandes();
    assertTrue(gestionCommandes.obtenirToutesLesCommandes().isEmpty(), "La liste des commandes doit être initialisée vide.");
}

@Test
public void testAjouterCommande() {
    GestionCommandes gestionCommandes = new GestionCommandes();
    Commande mockCommande = mock(Commande.class);

    gestionCommandes.ajouterCommande(mockCommande);

    assertEquals(1, gestionCommandes.obtenirToutesLesCommandes().size(), "La liste des commandes doit contenir une commande après ajout.");
    assertTrue(gestionCommandes.obtenirToutesLesCommandes().contains(mockCommande), "La commande ajoutée doit être présente dans la liste.");
}


@Test
public void testAjouterCommandeNull() {
    GestionCommandes gestionCommandes = new GestionCommandes();

    Exception exception = assertThrows(IllegalArgumentException.class, () -> {
        gestionCommandes.ajouterCommande(null);
    });
    assertEquals("La commande ne peut pas être null.", exception.getMessage());
}

@Test
public void testSupprimerCommande() {
    GestionCommandes gestionCommandes = new GestionCommandes();
    Commande mockCommande = mock(Commande.class);
    when(mockCommande.getId()).thenReturn(1);

    gestionCommandes.ajouterCommande(mockCommande);
    gestionCommandes.supprimerCommande(1);

    assertTrue(gestionCommandes.obtenirToutesLesCommandes().isEmpty(), "La liste des commandes doit être vide après suppression.");
}

@Test
public void testSupprimerCommandeNonExistante() {
    GestionCommandes gestionCommandes = new GestionCommandes();
    Commande mockCommande = mock(Commande.class);
    when(mockCommande.getId()).thenReturn(1);

    gestionCommandes.ajouterCommande(mockCommande);
    gestionCommandes.supprimerCommande(2); // ID inexistant

    assertEquals(1, gestionCommandes.obtenirToutesLesCommandes().size(), "La suppression d'un ID inexistant ne doit pas affecter la liste.");
}

@Test
public void testMettreAJourCommande() {
    GestionCommandes gestionCommandes = new GestionCommandes();
    Commande ancienneCommande = mock(Commande.class);
    Commande nouvelleCommande = mock(Commande.class);
    when(ancienneCommande.getId()).thenReturn(1);
    when(nouvelleCommande.getId()).thenReturn(1);

    gestionCommandes.ajouterCommande(ancienneCommande);
    gestionCommandes.mettreAJourCommande(nouvelleCommande);

    assertEquals(nouvelleCommande, gestionCommandes.obtenirCommandeParId(1), "La commande doit être mise à jour.");
}


@Test
public void testMettreAJourCommandeNonExistante() {
    GestionCommandes gestionCommandes = new GestionCommandes();
    Commande nouvelleCommande = mock(Commande.class);
    when(nouvelleCommande.getId()).thenReturn(1);

    Exception exception = assertThrows(IllegalArgumentException.class, () -> {
        gestionCommandes.mettreAJourCommande(nouvelleCommande);
    });
    assertEquals("Commande avec ID 1 non trouvée.", exception.getMessage());
}


@Test
public void testObtenirCommandeParId() {
    GestionCommandes gestionCommandes = new GestionCommandes();
    Commande mockCommande = mock(Commande.class);
    when(mockCommande.getId()).thenReturn(1);

    gestionCommandes.ajouterCommande(mockCommande);
    Commande result = gestionCommandes.obtenirCommandeParId(1);

    assertEquals(mockCommande, result, "La commande avec l'ID 1 doit être retournée.");
}

@Test
public void testObtenirCommandeNonExistante() {
    GestionCommandes gestionCommandes = new GestionCommandes();
    Commande result = gestionCommandes.obtenirCommandeParId(1);

    assertNull(result, "L'obtention d'une commande avec un ID inexistant doit retourner null.");
}

@Test
public void testToString() {
    GestionCommandes gestionCommandes = new GestionCommandes();
    Commande mockCommande = mock(Commande.class);
    when(mockCommande.toString()).thenReturn("Commande{id=1}");

    gestionCommandes.ajouterCommande(mockCommande);
    String result = gestionCommandes.toString();

    assertTrue(result.contains("Liste des commandes :"), "La méthode toString doit inclure 'Liste des commandes :'.");
    assertTrue(result.contains("Commande{id=1}"), "La méthode toString doit inclure les détails des commandes.");
}


}
