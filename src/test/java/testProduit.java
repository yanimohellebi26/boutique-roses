import model.Produit;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class testProduit {
 @Test
public void testGettersSetters() {
    Produit produit = new Produit();

    produit.setId(1);
    produit.setNom("Rose");
    produit.setDescription("Une belle rose rouge");
    produit.setPrix(2.5);
    produit.setQuantite(10);
    produit.setCategorie("Rose");

    assertEquals(1, produit.getId(), "Le getter/setter pour ID doit fonctionner correctement.");
    assertEquals("Rose", produit.getNom(), "Le getter/setter pour nom doit fonctionner correctement.");
    assertEquals("Une belle rose rouge", produit.getDescription(), "Le getter/setter pour description doit fonctionner correctement.");
    assertEquals(2.5, produit.getPrix(), 0.01, "Le getter/setter pour prix doit fonctionner correctement.");
    assertEquals(10, produit.getQuantite(), "Le getter/setter pour quantité doit fonctionner correctement.");
    assertEquals("Rose", produit.getCategorie(), "Le getter/setter pour catégorie doit fonctionner correctement.");
}
   
    
    

@Test 
public void testEstEnStock(){
    Produit produit = new Produit(1,"Rose rouge","Une belle rose rouge",2.5,10,"Roses");
    assertTrue(produit.estEnStock(),"le produit doit être en stock si la quantité est suéprieure à 0");
    
    produit.setQuantite(0);
    assertFalse(produit.estEnStock(),"Le produit ne doit pas être en stock si la quantité est 0");
}  
 @Test
public void testDiminuerStock(){
Produit produit = new Produit(1,"Rose rouge","Une belle rose rouge",2.5,10,"Roses");
produit.diminuerStock(5);

assertEquals(5, produit.getQuantite(), "La quantité doit être réduite correctement apres une vente");
}

@Test
public void testDiminuerStockQuantiteTropGrande() {
    Produit produit = new Produit(1, "Rose Rouge", "Une belle rose rouge", 2.5, 10, "Roses");

    Exception exception = assertThrows(IllegalArgumentException.class, () -> {
        produit.diminuerStock(15);
    });
    assertEquals("Quantité vendue supérieure à la quantité en stock.", exception.getMessage());
}


@Test
public void testCalculerPrixTotal() {
    Produit produit = new Produit(1, "Rose Rouge", "Une belle rose rouge", 2.5, 10, "Roses");

    assertEquals(25.0, produit.calculerPrixTotal(), 0.01, "Le prix total doit être égal au prix unitaire multiplié par la quantité.");
}

@Test
public void testToString() {
    Produit produit = new Produit(1, "Rose Rouge", "Une belle rose rouge", 2.5, 10, "Roses");

    String expected = "Produit{id=1, nom='Rose Rouge', description='Une belle rose rouge', prix=2.5, quantite=10, categorie='Roses'}";
    assertEquals(expected, produit.toString(), "La méthode toString doit retourner une chaîne correctement formatée.");
}


@Test
public void testDiminuerStockQuantiteEgale() {
    Produit produit = new Produit(1, "Rose Rouge", "Une belle rose rouge", 2.5, 10, "Roses");

    produit.diminuerStock(10);

    assertEquals(0, produit.getQuantite(), "La quantité doit être 0 si la quantité vendue est égale à la quantité en stock.");
}

@Test
public void testCalculerPrixTotalQuantiteZero() {
    Produit produit = new Produit(1, "Rose Rouge", "Une belle rose rouge", 2.5, 0, "Roses");

    assertEquals(0.0, produit.calculerPrixTotal(), 0.01, "Le prix total doit être 0 lorsque la quantité est 0.");
}

@Test
public void testPrixNul() {
    // Un prix négatif est refusé (voir testSetPrixNegatif) ; un prix nul reste accepté
    Produit produit = new Produit();
    produit.setPrix(0.0);

    assertEquals(0.0, produit.getPrix(), "Un prix nul doit être accepté");
}

@Test
public void testSetQuantiteNegative() {
    Produit produit = new Produit(1, "Rose", "Une belle rose rouge", 2.5, 10, "Fleurs");

    Exception exception = assertThrows(IllegalArgumentException.class, () -> {
        produit.setQuantite(-5);
    });
    assertEquals("La quantité ne peut pas être négative.", exception.getMessage());
}


@Test
public void testSetPrixNegatif() {
    Produit produit = new Produit(1, "Rose", "Une belle rose rouge", 2.5, 10, "Fleurs");

    Exception exception = assertThrows(IllegalArgumentException.class, () -> {
        produit.setPrix(-1.0);
    });
    assertEquals("Le prix ne peut pas être négatif.", exception.getMessage());
}

@Test
public void testCalculerPrixTotalGrandStock() {
    Produit produit = new Produit(1, "Rose Rouge", "Une belle rose rouge", 2.5, 1_000_000, "Roses");

    assertEquals(2_500_000.0, produit.calculerPrixTotal(), 0.01, "Le prix total doit être correctement calculé pour un stock important.");
}


}


