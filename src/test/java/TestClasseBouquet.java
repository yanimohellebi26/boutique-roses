/*import model.Bouquet;
import static org.mockito.Mockito.*;
import model.Fleur;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestClasseBouquet {
    @Test 
    public void testConstructeur(){
        Bouquet bouquet = new Bouquet("Bouquet Garni" , "Un bouquet pour les occasions spéciales");
        assertEquals("Bouquet Garni", bouquet.getNom());
        assertEquals("Un bouquet pour les occasions spéciales",bouquet.getDescription());
        assertEquals(0, bouquet.calculerPrixTotal(),"Le prix total doit être 0");   
    }
    
    @Test 
    public void testAjouterFleur() {
        Fleur mockfleur = mock(Fleur.class);
        when(mockfleur.calculerPrixTotal()).thenReturn(2.5);
        
        //Creation du bouquet
        Bouquet bouquet = new Bouquet("Bouquet garni", "Un bouquet pour les occasions spéciales");

        bouquet.ajouterFleur(mockfleur);
        
        assertEquals(2.5, bouquet.calculerPrixTotal(), 0.01, "Le prix total doit refleter le prix de la fleur ajoutée");
    }
    
    @Test
public void testAjouterPlusieursFleurs() {
    Bouquet bouquet = new Bouquet("Bouquet Varié", "Description Test");

    Fleur mockFleur1 = mock(Fleur.class);
    when(mockFleur1.calculerPrixTotal()).thenReturn(2.5);

    Fleur mockFleur2 = mock(Fleur.class);
    when(mockFleur2.calculerPrixTotal()).thenReturn(3.0);

    bouquet.ajouterFleur(mockFleur1);
    bouquet.ajouterFleur(mockFleur2);

    assertEquals(5.5, bouquet.calculerPrixTotal(), 0.01, "Le prix total doit être la somme des prix des fleurs.");
}

  public void testAjouterFleurInvalide() {
    Bouquet bouquet = new Bouquet("Bouquet Garni", "Description Test");

    
    Exception exception = assertThrows(IllegalArgumentException.class, () -> {
        bouquet.ajouterFleur(null);
    });

    assertEquals("Fleur invalide.", exception.getMessage(), "Le message de l'exception doit être 'Fleur invalide.'");
}
  
  
  
  @Test
public void testAjouterGrandNombreDeFleurs() {
    Bouquet bouquet = new Bouquet("Bouquet XXL", "Description Test");

    for (int i = 0; i < 1000; i++) {
        Fleur mockFleur = mock(Fleur.class);
        when(mockFleur.calculerPrixTotal()).thenReturn(1.0);
        bouquet.ajouterFleur(mockFleur);
    }

    // Vérification du prix total
    assertEquals(1000.0, bouquet.calculerPrixTotal(), 0.01, "Le prix total doit être 1000 après ajout de 1000 fleurs à 1.0 chacune.");
}

    
    @Test
    public void testSupprimerFleur(){
        Fleur mockfleur = mock(Fleur.class);
        when(mockfleur.calculerPrixTotal()).thenReturn(2.5);
        
        //Création du bouquet
        Bouquet bouquet = new Bouquet("Bouquet test", "Description Test");
        bouquet.ajouterFleur(mockfleur);
        bouquet.supprimerFleur(mockfleur);
        
        //verifier via le prix total
        assertEquals(0, bouquet.calculerPrixTotal(), 0.01, "Le prix total doit être 0 après suppression de la fleur");
        
    }
    
    
    @Test
public void testSupprimerFleurNonPresente() {
    Bouquet bouquet = new Bouquet("Bouquet Test", "Description Test");

    Fleur mockFleur = mock(Fleur.class);
    bouquet.supprimerFleur(mockFleur);

    assertEquals(0, bouquet.calculerPrixTotal(), "Le prix total doit rester 0 après suppression d'une fleur non existante.");
}

    
    
    @Test 
    public void testCalculerPrixTotal(){
        Bouquet bouquet = new Bouquet("Bouquet garni" , "Un bouquet pour les occasions");
        
        Fleur mockfleur1 = mock(Fleur.class);
        when(mockfleur1.calculerPrixTotal()).thenReturn(2.5);
        
        Fleur mockfleur2 = mock(Fleur.class);
        when(mockfleur2.calculerPrixTotal()).thenReturn(3.5);
        
        bouquet.ajouterFleur(mockfleur1);
        bouquet.ajouterFleur(mockfleur2);
        
        bouquet.calculerPrixTotal();
        
        verify(mockfleur1, times(1)).calculerPrixTotal();
        verify(mockfleur2, times(1)).calculerPrixTotal();
        
    }
    
    
  
    @Test
public void testToString() {
    Bouquet bouquet = new Bouquet("Bouquet romantique", "Un bouquet pour les occasions spéciales");
    Fleur mockFleur = mock(Fleur.class);
    when(mockFleur.toString()).thenReturn("Rose");
    when(mockFleur.calculerPrixTotal()).thenReturn(2.5);

    bouquet.ajouterFleur(mockFleur);

    String expected = "Bouquet : Bouquet romantique\n" +
                      "Un bouquet pour les occasions spéciales\n" +
                      "Contenu du bouquet :\n" +
                      "Rose\n" +
                      "Prix total : 2.5 €";

    String result = bouquet.toString();
    assertEquals(expected, result, "La méthode toString doit produire la chaîne attendue.");
}
    
    
  
    
    @Test
public void testToStringAvecPlusieursFleurs() {
    Bouquet bouquet = new Bouquet("Bouquet Multiple", "Description Test");

    Fleur mockFleur1 = mock(Fleur.class);
    when(mockFleur1.toString()).thenReturn("Rose");
    when(mockFleur1.calculerPrixTotal()).thenReturn(2.5);

    Fleur mockFleur2 = mock(Fleur.class);
    when(mockFleur2.toString()).thenReturn("Tulipe");
    when(mockFleur2.calculerPrixTotal()).thenReturn(3.0);

    bouquet.ajouterFleur(mockFleur1);
    bouquet.ajouterFleur(mockFleur2);

    String result = bouquet.toString();
    assertTrue(result.contains("Rose"), "La description de la première fleur doit être incluse.");
    assertTrue(result.contains("Tulipe"), "La description de la deuxième fleur doit être incluse.");
    assertTrue(result.contains("Prix total : 5.5 €"), "Le prix total doit être correctement calculé.");
}

    
    
    @Test
public void testToStringBouquetVide() {
    Bouquet bouquet = new Bouquet("Bouquet Vide", "Description Vide");

    String expected = "Bouquet : Bouquet Vide\n" +
                      "Description Vide\n" +
                      "Contenu du bouquet :\n" +
                      "Prix total : 0.0 €";

    assertEquals(expected, bouquet.toString(), "La méthode toString doit gérer un bouquet vide correctement.");
}
    

@Test
public void testEtatInitialBouquet() {
    Bouquet bouquet = new Bouquet("Bouquet Garni", "Description Test");

    assertEquals(0, bouquet.calculerPrixTotal(), "Le prix total initial doit être 0.");
}


@Test
public void testBouquetGrandNombreDeFleurs() {
    Bouquet bouquet = new Bouquet("Bouquet XXL", "Test Grand Volume");

    Fleur mockFleur = mock(Fleur.class);
    when(mockFleur.calculerPrixTotal()).thenReturn(1.0);

    for (int i = 0; i < 10_000; i++) {
        bouquet.ajouterFleur(mockFleur);
    }

    assertEquals(10_000.0, bouquet.calculerPrixTotal(), 0.01, "Le prix total doit refléter correctement un grand nombre de fleurs.");
}

@Test
public void testCalculerPrixTotalAvecPrixDifferents() {
    Bouquet bouquet = new Bouquet("Bouquet Mélangé", "Test Prix Différents");

    Fleur mockFleur1 = mock(Fleur.class);
    when(mockFleur1.calculerPrixTotal()).thenReturn(2.5);

    Fleur mockFleur2 = mock(Fleur.class);
    when(mockFleur2.calculerPrixTotal()).thenReturn(2.0);

    Fleur mockFleur3 = mock(Fleur.class);
    when(mockFleur3.calculerPrixTotal()).thenReturn(3.5);

    bouquet.ajouterFleur(mockFleur1);
    bouquet.ajouterFleur(mockFleur2);
    bouquet.ajouterFleur(mockFleur3);

    assertEquals(8.0, bouquet.calculerPrixTotal(), 0.01, "Le prix total doit refléter correctement la somme des prix différents.");
}





    
}
*/
