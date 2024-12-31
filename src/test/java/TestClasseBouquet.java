import model.Bouquet;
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
    public void testToString(){
        Bouquet bouquet = new Bouquet("Bouquet romantique" , "Un bouquet pour les occasions spéciales");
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
    assertTrue(result.contains("Bouquet : Bouquet Romantique"),"Le nom doit être inclu.");
    assertTrue(result.contains("Un bouquet pour les occasions spéciales"), "La description doit être incluse.");
    assertTrue(result.contains("Rose"), "La description de la fleur doit être incluse.");
    assertTrue(result.contains("Prix total : 2.5 €"), "Le prix total doit être inclus.");
    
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
public void testPerformanceCalculPrixTotal() {
    Bouquet bouquet = new Bouquet("Bouquet XXL", "Test Performance");

    for (int i = 0; i < 1_000_000; i++) {
        Fleur mockFleur = mock(Fleur.class);
        when(mockFleur.calculerPrixTotal()).thenReturn(1.0);
        bouquet.ajouterFleur(mockFleur);
    }

    long startTime = System.currentTimeMillis();
    double total = bouquet.calculerPrixTotal();
    long endTime = System.currentTimeMillis();

    assertEquals(1_000_000, total, 0.01, "Le prix total doit être correct.");
    assertTrue((endTime - startTime) < 1000, "Le calcul du prix total doit être rapide (moins d'une seconde).");
}

    
}

