import model.Utilisateur;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestUtilisateur {
 @Test
public void testConstructeurParDefaut() {
    Utilisateur utilisateur = new Utilisateur();

    assertEquals(0, utilisateur.getId(), "L'ID doit être initialisé à 0.");
    assertNull(utilisateur.getNom(), "Le nom doit être initialisé à null.");
    assertNull(utilisateur.getPrenom(), "Le prénom doit être initialisé à null.");
    assertNull(utilisateur.getEmail(), "L'email doit être initialisé à null.");
    assertNull(utilisateur.getMotDePasse(), "Le mot de passe doit être initialisé à null.");
    assertNull(utilisateur.getAdresse(), "L'adresse doit être initialisée à null.");
}



@Test
public void testGettersSetters() {
    Utilisateur utilisateur = new Utilisateur();

    utilisateur.setId(1);
    utilisateur.setNom("Dupont");
    utilisateur.setPrenom("Jean");
    utilisateur.setEmail("jean.dupont@example.com");
    utilisateur.setMotDePasse("password123");
    utilisateur.setAdresse("123 rue de Paris");

    assertEquals(1, utilisateur.getId(), "Le getter/setter pour ID doit fonctionner correctement.");
    assertEquals("Dupont", utilisateur.getNom(), "Le getter/setter pour nom doit fonctionner correctement.");
    assertEquals("Jean", utilisateur.getPrenom(), "Le getter/setter pour prénom doit fonctionner correctement.");
    assertEquals("jean.dupont@example.com", utilisateur.getEmail(), "Le getter/setter pour email doit fonctionner correctement.");
    assertEquals("password123", utilisateur.getMotDePasse(), "Le getter/setter pour mot de passe doit fonctionner correctement.");
    assertEquals("123 rue de Paris", utilisateur.getAdresse(), "Le getter/setter pour adresse doit fonctionner correctement.");
}



@Test
public void testConstructeurAvecParametres() {
    Utilisateur utilisateur = new Utilisateur(1, "Dupont", "Jean", "jean.dupont@example.com", "password123", "123 rue de Paris");

    assertEquals(1, utilisateur.getId(), "L'ID doit être correctement initialisé.");
    assertEquals("Dupont", utilisateur.getNom(), "Le nom doit être correctement initialisé.");
    assertEquals("Jean", utilisateur.getPrenom(), "Le prénom doit être correctement initialisé.");
    assertEquals("jean.dupont@example.com", utilisateur.getEmail(), "L'email doit être correctement initialisé.");
    assertEquals("password123", utilisateur.getMotDePasse(), "Le mot de passe doit être correctement initialisé.");
    assertEquals("123 rue de Paris", utilisateur.getAdresse(), "L'adresse doit être correctement initialisée.");
}


@Test 
public void testToString(){
     Utilisateur utilisateur = new Utilisateur(1, "Dupond", "Jean","Jean.Dupont@example.com", "password123", "123 rue de paris");
     String expected = "Utilisateur{id=1, nom='Dupont', prenom='Jean',email='jean.dupont@example.com', adresse='123 rue de paris'}";
     assertEquals(expected, utilisateur.toString(),"La méthode toString doit retourner une chaine correctement formatée");
}




 
}
