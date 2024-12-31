
import java.util.Date;
import model.Commande;
import model.Panier;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;




public class testCommande {
   
    
 @Test
public void testGettersSetters() {
    Panier mockPanier = mock(Panier.class);
    Date dateCommande = new Date();

    Commande commande = new Commande(0, null, null, null, null, null);
    commande.setId(1);
    commande.setPanier(mockPanier);
    commande.setClientNom("Jean Dupont");
    commande.setClientAdresse("123 rue de Paris");
    commande.setDateCommande(dateCommande);
    commande.setStatut("Livré");

    assertEquals(1, commande.getId(), "Le getter/setter pour ID doit fonctionner correctement.");
    assertEquals(mockPanier, commande.getPanier(), "Le getter/setter pour Panier doit fonctionner correctement.");
    assertEquals("Jean Dupont", commande.getClientNom(), "Le getter/setter pour ClientNom doit fonctionner correctement.");
    assertEquals("123 rue de Paris", commande.getClientAdresse(), "Le getter/setter pour ClientAdresse doit fonctionner correctement.");
    assertEquals(dateCommande, commande.getDateCommande(), "Le getter/setter pour DateCommande doit fonctionner correctement.");
    assertEquals("Livré", commande.getStatut(), "Le getter/setter pour Statut doit fonctionner correctement.");
}


@Test
public void testCalculerPrixTotal() {
    Panier mockPanier = mock(Panier.class);
    when(mockPanier.calculerPrixTotal()).thenReturn(200.0);

    Commande commande = new Commande(1, mockPanier, "Jean Dupont", "123 rue de Paris", new Date(), "En cours");

    assertEquals(200.0, commande.calculerPrixTotal(), 0.01, "Le prix total de la commande doit correspondre à celui du panier.");
    verify(mockPanier, times(1)).calculerPrixTotal();
}

@Test
public void testToString() {
    Panier mockPanier = mock(Panier.class);
    when(mockPanier.toString()).thenReturn("Panier[...]");
    when(mockPanier.calculerPrixTotal()).thenReturn(150.0);

    Date dateCommande = new Date();
    Commande commande = new Commande(1, mockPanier, "Jean Dupont", "123 rue de Paris", dateCommande, "En cours");

    String expected = "Commande{" +
                      "id=1, panier=Panier[...], clientNom='Jean Dupont', clientAdresse='123 rue de Paris', " +
                      "dateCommande=" + dateCommande +
                      ", statut='En cours', prixTotal=150.0}";

    assertEquals(expected, commande.toString(), "La méthode toString doit retourner une chaîne correctement formatée.");
}

@Test
public void testCommandeAvecPanierNull() {
    Commande commande = new Commande(1, null, "Jean Dupont", "123 rue de Paris", new Date(), "En cours");

    assertNull(commande.getPanier(), "Le panier doit être null.");
    assertThrows(NullPointerException.class, () -> commande.calculerPrixTotal(), "Une NullPointerException doit être levée si le panier est null.");
}


@Test
public void testCommandeAvecValeursNulles() {
    Commande commande = new Commande(1, mock(Panier.class), null, null, new Date(), null);

    assertNull(commande.getClientNom(), "Le nom du client doit être null.");
    assertNull(commande.getClientAdresse(), "L'adresse du client doit être null.");
    assertNull(commande.getStatut(), "Le statut doit être null.");
}


@Test
public void testToStringAvecValeursNulles() {
    Panier mockPanier = mock(Panier.class);
    when(mockPanier.toString()).thenReturn("Panier[null]");
    when(mockPanier.calculerPrixTotal()).thenReturn(0.0);

    Date dateCommande = new Date();
    Commande commande = new Commande(1, mockPanier, null, null, dateCommande, null);

    String expected = "Commande{" +
                      "id=1, panier=Panier[null], clientNom='null', clientAdresse='null', " +
                      "dateCommande=" + dateCommande +
                      ", statut='null', prixTotal=0.0}";

    assertEquals(expected, commande.toString(), "La méthode toString doit gérer correctement les valeurs nulles.");
}

@Test
public void testCommandeAvecDatesDifferentes() {
    Date dateFuture = new Date(System.currentTimeMillis() + 100000); // Date dans le futur
    Date datePasse = new Date(System.currentTimeMillis() - 100000); // Date dans le passé

    Commande commandeFuture = new Commande(1, mock(Panier.class), "Jean Dupont", "123 rue de Paris", dateFuture, "En cours");
    Commande commandePasse = new Commande(2, mock(Panier.class), "Marie Curie", "456 avenue de Lyon", datePasse, "Livré");

    assertEquals(dateFuture, commandeFuture.getDateCommande(), "La date de commande future doit être correcte.");
    assertEquals(datePasse, commandePasse.getDateCommande(), "La date de commande passée doit être correcte.");
}


}
