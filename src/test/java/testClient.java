import model.Client;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class testClient{
@Test
public void testConstructeurParDefaut() {
    Client client = new Client();
    assertNull(client.getPreferences(), "Les préférences doivent être nulles par défaut.");
}

//test du constructeur avec parametres
@Test
public void testConstructeurAvecParametres() {
    Client client = new Client(1, "Dupont", "Jean", "jean.dupont@example.com", "motdepasse123", "123 rue de Paris", "Préférence A");

    assertEquals(1, client.getId(), "L'ID doit être correctement initialisé.");
    assertEquals("Dupont", client.getNom(), "Le nom doit être correctement initialisé.");
    assertEquals("Jean", client.getPrenom(), "Le prénom doit être correctement initialisé.");
    assertEquals("jean.dupont@example.com", client.getEmail(), "L'email doit être correctement initialisé.");
    assertEquals("motdepasse123", client.getMotDePasse(), "Le mot de passe doit être correctement initialisé.");
    assertEquals("123 rue de Paris", client.getAdresse(), "L'adresse doit être correctement initialisée.");
    assertEquals("Préférence A", client.getPreferences(), "Les préférences doivent être correctement initialisées.");
}


@Test
public void testGettersSettersPreferences() {
    Client client = new Client();
    client.setPreferences("Préférence B");

    assertEquals("Préférence B", client.getPreferences(), "Le getter doit retourner la valeur correctement définie.");
}

@Test
public void testToString() {
    Client client = new Client(1, "Dupont", "Jean", "jean.dupont@example.com", "motdepasse123", "123 rue de Paris", "Préférence A");

    // Le mot de passe n'apparaît volontairement pas dans toString (cf. Utilisateur.toString)
    String expected = "Utilisateur{id=1, nom='Dupont', prenom='Jean', email='jean.dupont@example.com', adresse='123 rue de Paris'}, preferences='Préférence A'";
    assertEquals(expected, client.toString(), "La méthode toString doit retourner une chaîne correctement formatée.");
    assertFalse(client.toString().contains("motdepasse123"), "toString ne doit pas exposer le mot de passe.");
}

@Test
public void testPreferencesNull() {
    Client client = new Client(1, "Dupont", "Jean", "jean.dupont@example.com", "motdepasse123", "123 rue de Paris", null);

    assertNull(client.getPreferences(), "Les préférences doivent être nulles si elles sont initialisées à null.");
}


@Test
public void testModificationPreferences() {
    Client client = new Client(1, "Dupont", "Jean", "jean.dupont@example.com", "motdepasse123", "123 rue de Paris", "Préférence A");

    client.setPreferences("Préférence C");
    assertEquals("Préférence C", client.getPreferences(), "Les préférences doivent être mises à jour correctement.");
}


}
