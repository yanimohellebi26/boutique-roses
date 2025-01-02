import dao.UtilisateurDAO;
import model.Utilisateur;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import services.GestionUtilisateurs;
import java.sql.SQLException;
import java.util.List;
import model.Client;
import model.Fleuriste;

public class testGestionUtilisateur {
  
    @Test
public void testAjouterUtilisateur() throws SQLException {
    UtilisateurDAO mockUtilisateurDAO = mock(UtilisateurDAO.class);
    GestionUtilisateurs gestionUtilisateurs = new GestionUtilisateurs(mockUtilisateurDAO);

    Utilisateur utilisateur = new Utilisateur(1, "Dupont", "Jean", "jean.dupont@example.com", "password123", "123 rue de Paris");

    gestionUtilisateurs.ajouterUtilisateur(utilisateur);

    verify(mockUtilisateurDAO).ajouterUtilisateur(utilisateur);
}


@Test
public void testSupprimerUtilisateur() throws SQLException {
    UtilisateurDAO mockUtilisateurDAO = mock(UtilisateurDAO.class);
    GestionUtilisateurs gestionUtilisateurs = new GestionUtilisateurs(mockUtilisateurDAO);

    int userId = 1;

    gestionUtilisateurs.supprimerUtilisateur(userId);

    verify(mockUtilisateurDAO).supprimerUtilisateur(userId);
}


@Test
public void testMettreAJourUtilisateur() throws SQLException {
    UtilisateurDAO mockUtilisateurDAO = mock(UtilisateurDAO.class);
    GestionUtilisateurs gestionUtilisateurs = new GestionUtilisateurs(mockUtilisateurDAO);

    Utilisateur utilisateur = new Utilisateur(1, "Dupont", "Jean", "jean.dupont@example.com", "newPassword", "456 rue modifiée");

    gestionUtilisateurs.mettreAJourUtilisateur(utilisateur);

    verify(mockUtilisateurDAO).mettreAJourUtilisateur(utilisateur);
}

@Test
public void testRechercherUtilisateurParId() throws SQLException {
    UtilisateurDAO mockUtilisateurDAO = mock(UtilisateurDAO.class);
    GestionUtilisateurs gestionUtilisateurs = new GestionUtilisateurs(mockUtilisateurDAO);

    Utilisateur utilisateur = new Utilisateur(1, "Dupont", "Jean", "jean.dupont@example.com", "password123", "123 rue de Paris");
    when(mockUtilisateurDAO.obtenirUtilisateurParId(1)).thenReturn(utilisateur);

    Utilisateur result = gestionUtilisateurs.rechercherUtilisateurParId(1);

    assertEquals(utilisateur, result);
    verify(mockUtilisateurDAO).obtenirUtilisateurParId(1);
}

@Test
public void testRechercherUtilisateursParNom() throws SQLException {
    UtilisateurDAO mockUtilisateurDAO = mock(UtilisateurDAO.class);
    GestionUtilisateurs gestionUtilisateurs = new GestionUtilisateurs(mockUtilisateurDAO);

    List<Utilisateur> utilisateurs = List.of(
        new Utilisateur(1, "Dupont", "Jean", "jean.dupont@example.com", "password123", "123 rue de Paris"),
        new Utilisateur(2, "Dupont", "Marie", "marie.dupont@example.com", "password456", "456 rue de Lyon")
    );

    when(mockUtilisateurDAO.obtenirUtilisateursParNom("Dupont")).thenReturn(utilisateurs);

    List<Utilisateur> result = gestionUtilisateurs.rechercherUtilisateursParNom("Dupont");

    assertEquals(utilisateurs, result);
    verify(mockUtilisateurDAO).obtenirUtilisateursParNom("Dupont");
}


@Test
public void testRechercherClientsParPreference() throws SQLException {
    UtilisateurDAO mockUtilisateurDAO = mock(UtilisateurDAO.class);
    GestionUtilisateurs gestionUtilisateurs = new GestionUtilisateurs(mockUtilisateurDAO);

    List<Client> clients = List.of(
        new Client(1, "Dupont", "Jean", "jean.dupont@example.com", "password123", "123 rue de Paris", "Fleurs tropicales"),
        new Client(2, "Martin", "Alice", "alice.martin@example.com", "password789", "456 rue de Nice", "Roses")
    );

    when(mockUtilisateurDAO.obtenirClientsParPreference("Roses")).thenReturn(clients);

    List<Client> result = gestionUtilisateurs.rechercherClientsParPreference("Roses");

    assertEquals(clients, result);
    verify(mockUtilisateurDAO).obtenirClientsParPreference("Roses");
}


@Test
public void testRechercherFleuristesParBoutique() throws SQLException {
    UtilisateurDAO mockUtilisateurDAO = mock(UtilisateurDAO.class);
    GestionUtilisateurs gestionUtilisateurs = new GestionUtilisateurs(mockUtilisateurDAO);

    List<Fleuriste> fleuristes = List.of(
        new Fleuriste(1, "Dupont", "Jean", "jean.dupont@example.com", "password123", "123 rue de Paris", "Boutique Jean"),
        new Fleuriste(2, "Martin", "Alice", "alice.martin@example.com", "password789", "456 rue de Nice", "Alice Florals")
    );

    when(mockUtilisateurDAO.obtenirFleuristesParBoutique("Boutique Jean")).thenReturn(fleuristes);

    List<Fleuriste> result = gestionUtilisateurs.rechercherFleuristesParBoutique("Boutique Jean");

    assertEquals(fleuristes, result);
    verify(mockUtilisateurDAO).obtenirFleuristesParBoutique("Boutique Jean");
}

@Test
public void testGetTousLesUtilisateurs() throws SQLException {
    UtilisateurDAO mockUtilisateurDAO = mock(UtilisateurDAO.class);
    GestionUtilisateurs gestionUtilisateurs = new GestionUtilisateurs(mockUtilisateurDAO);

    List<Utilisateur> utilisateurs = List.of(
        new Utilisateur(1, "Dupont", "Jean", "jean.dupont@example.com", "password123", "123 rue de Paris"),
        new Utilisateur(2, "Martin", "Alice", "alice.martin@example.com", "password789", "456 rue de Nice")
    );

    when(mockUtilisateurDAO.obtenirTousLesUtilisateurs()).thenReturn(utilisateurs);

    List<Utilisateur> result = gestionUtilisateurs.getTousLesUtilisateurs();

    assertEquals(utilisateurs, result);
    verify(mockUtilisateurDAO).obtenirTousLesUtilisateurs();
}


}
