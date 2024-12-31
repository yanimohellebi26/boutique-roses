import model.Fleuriste;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class testFleuriste {

@Test
public void testConstructeurParDefaut() {
    Fleuriste fleuriste = new Fleuriste();

    // Vérification des champs hérités
    assertEquals(0, fleuriste.getId(), "L'ID doit être 0 par défaut.");
    assertNull(fleuriste.getNom(), "Le nom doit être null par défaut.");
    assertNull(fleuriste.getPrenom(), "Le prénom doit être null par défaut.");
    assertNull(fleuriste.getEmail(), "L'email doit être null par défaut.");
    assertNull(fleuriste.getMotDePasse(), "Le mot de passe doit être null par défaut.");
    assertNull(fleuriste.getAdresse(), "L'adresse doit être null par défaut.");

    // Vérification des champs spécifiques
    assertNull(fleuriste.getBoutique(), "La boutique doit être null par défaut.");
}

@Test
public void testConstructeurAvecParametres() {
    Fleuriste fleuriste = new Fleuriste(1, "Dupont", "Jean", "jean.dupont@example.com", "password123", "123 rue de Paris", "La Rose Magique");

    // Vérification des champs hérités
    assertEquals(1, fleuriste.getId(), "L'ID doit être correctement initialisé.");
    assertEquals("Dupont", fleuriste.getNom(), "Le nom doit être correctement initialisé.");
    assertEquals("Jean", fleuriste.getPrenom(), "Le prénom doit être correctement initialisé.");
    assertEquals("jean.dupont@example.com", fleuriste.getEmail(), "L'email doit être correctement initialisé.");
    assertEquals("password123", fleuriste.getMotDePasse(), "Le mot de passe doit être correctement initialisé.");
    assertEquals("123 rue de Paris", fleuriste.getAdresse(), "L'adresse doit être correctement initialisée.");

    // Vérification des champs spécifiques
    assertEquals("La Rose Magique", fleuriste.getBoutique(), "La boutique doit être correctement initialisée.");
}

@Test
public void testGettersSetters() {
    Fleuriste fleuriste = new Fleuriste();
    fleuriste.setBoutique("Le Jardin Fleuri");

    assertEquals("Le Jardin Fleuri", fleuriste.getBoutique(), "Le getter/setter pour la boutique doit fonctionner correctement.");
}

@Test
public void testGettersSettersHerites() {
    Fleuriste fleuriste = new Fleuriste();

    fleuriste.setId(1);
    fleuriste.setNom("Dupont");
    fleuriste.setPrenom("Jean");
    fleuriste.setEmail("jean.dupont@example.com");
    fleuriste.setMotDePasse("password123");
    fleuriste.setAdresse("123 rue de Paris");

    assertEquals(1, fleuriste.getId(), "Le getter/setter pour ID doit fonctionner correctement.");
    assertEquals("Dupont", fleuriste.getNom(), "Le getter/setter pour nom doit fonctionner correctement.");
    assertEquals("Jean", fleuriste.getPrenom(), "Le getter/setter pour prénom doit fonctionner correctement.");
    assertEquals("jean.dupont@example.com", fleuriste.getEmail(), "Le getter/setter pour email doit fonctionner correctement.");
    assertEquals("password123", fleuriste.getMotDePasse(), "Le getter/setter pour mot de passe doit fonctionner correctement.");
    assertEquals("123 rue de Paris", fleuriste.getAdresse(), "Le getter/setter pour adresse doit fonctionner correctement.");
}

@Test
public void testToString() {
    Fleuriste fleuriste = new Fleuriste(1, "Dupont", "Jean", "jean.dupont@example.com", "password123", "123 rue de Paris", "La Rose Magique");

    String expected = "Utilisateur{id=1, nom='Dupont', prenom='Jean', email='jean.dupont@example.com', adresse='123 rue de Paris'}, boutique='La Rose Magique'";
    assertEquals(expected, fleuriste.toString(), "La méthode toString doit retourner une chaîne correctement formatée.");
}

@Test
public void testModificationBoutique() {
    Fleuriste fleuriste = new Fleuriste(1, "Dupont", "Jean", "jean.dupont@example.com", "password123", "123 rue de Paris", "La Rose Magique");

    fleuriste.setBoutique("Le Jardin Fleuri");
    assertEquals("Le Jardin Fleuri", fleuriste.getBoutique(), "La boutique doit être mise à jour correctement.");
}

@Test
public void testSetBoutiqueVide() {
    Fleuriste fleuriste = new Fleuriste(1, "Dupont", "Jean", "jean.dupont@example.com", "password123", "123 rue de Paris", "La Rose Magique");

    Exception exception = assertThrows(IllegalArgumentException.class, () -> {
        fleuriste.setBoutique("");
    });
    assertEquals("La boutique ne peut pas être nulle ou vide.", exception.getMessage());
}

@Test
public void testSetBoutiqueNull() {
    Fleuriste fleuriste = new Fleuriste(1, "Dupont", "Jean", "jean.dupont@example.com", "password123", "123 rue de Paris", "La Rose Magique");

    Exception exception = assertThrows(IllegalArgumentException.class, () -> {
        fleuriste.setBoutique(null);
    });
    assertEquals("La boutique ne peut pas être nulle ou vide.", exception.getMessage());
}


}
