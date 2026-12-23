
import java.util.Date;
import model.Commande;
import model.FleurAbstraite;
import model.Panier;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;




public class TestFleurAbstraite {
 @Test 
public void testConstructeur() {
    FleurAbstraite spyFleur = spy(new FleurAbstraite("Rose", "Belle rose rouge", 2.5) {});

    assertEquals("Rose", spyFleur.getNom(), "Le nom doit être initialisé correctement.");
    assertEquals("Belle rose rouge", spyFleur.getDescription(), "La description doit être initialisée correctement.");
    assertEquals(2.5, spyFleur.getPrix(), 0.01, "Le prix doit être initialisé correctement.");
}

@Test
public void testGetters() {
    FleurAbstraite spyFleur = spy(new FleurAbstraite("Tulipe", "Tulipe jaune éclatante", 1.5) {});

    assertEquals("Tulipe", spyFleur.getNom(), "Le getter pour le nom doit retourner la valeur correcte.");
    assertEquals("Tulipe jaune éclatante", spyFleur.getDescription(), "Le getter pour la description doit retourner la valeur correcte.");
    assertEquals(1.5, spyFleur.getPrix(), 0.01, "Le getter pour le prix doit retourner la valeur correcte.");
}


@Test
public void testCalculerPrixTotal() {
    FleurAbstraite spyFleur = spy(new FleurAbstraite("Orchidée", "Orchidée exotique", 4.0) {});

    assertEquals(4.0, spyFleur.calculerPrixTotal(), 0.01, "La méthode calculerPrixTotal doit retourner le prix.");
}

@Test
public void testToString() {
    FleurAbstraite spyFleur = spy(new FleurAbstraite("Lys", "Lys blanc pur", 3.0) {});

    String result = spyFleur.toString();

    assertTrue(result.contains("Lys"), "La chaîne doit contenir le nom.");
    assertTrue(result.contains("(Lys blanc pur)"), "La chaîne doit contenir la description.");
    assertTrue(result.contains(" 3,00 €"), "La chaîne doit contenir le prix formaté et le symbole euro.");
}



@Test
public void testNomOuDescriptionNull() {
    FleurAbstraite spyFleurNomNull = spy(new FleurAbstraite(null, "Description valide", 1.0) {});
    assertNull(spyFleurNomNull.getNom(), "Le nom doit être null");

    FleurAbstraite spyFleurDescriptionNull = spy(new FleurAbstraite("Nom valide", null, 1.0) {});
    assertNull(spyFleurDescriptionNull.getDescription(), "La description doit être null");

}

@Test
public void testPrixZero() {
    FleurAbstraite fleur = new FleurAbstraite("Rose", "Belle rose rouge", 0) {};
    assertEquals(0, fleur.getPrix(), 0.01, "Le prix de 0 doit être accepté.");
}




}
