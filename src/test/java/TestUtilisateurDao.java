import dao.UtilisateurDAO;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.List;
import model.Client;
import model.Fleuriste;
import model.Produit;
import model.Utilisateur;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import services.GestionUtilisateurs;


public class TestUtilisateurDao {

    @Test
    public void testEmailDejaPrisSurUneVraieBase() throws SQLException {
        try (Connection connexion = DriverManager.getConnection("jdbc:sqlite::memory:")) {
            UtilisateurDAO dao = new UtilisateurDAO(connexion);
            Client premier = new Client(1, "Martin", "Alex", "alex@example.com", "essai", "3 rue Haute 69005", "Roses");
            Client doublon = new Client(2, "Durand", "Camille", "alex@example.com", "essai", "12 rue Basse 69001", "Lys");

            SQLException sansTable = assertThrows(SQLException.class, () -> dao.ajouterUtilisateur(premier));
            assertFalse(UtilisateurDAO.estEmailDejaPris(sansTable), "Une autre panne n'est pas un doublon.");

            dao.creerTableUtilisateurs();
            dao.ajouterUtilisateur(premier);
            SQLException refus = assertThrows(SQLException.class, () -> dao.ajouterUtilisateur(doublon));
            assertTrue(UtilisateurDAO.estEmailDejaPris(refus), "Message reçu : " + refus.getMessage());
            assertEquals(1, dao.obtenirTousLesUtilisateurs().size());
        }
    }

  @Test
public void testAjouterClient() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);

    UtilisateurDAO utilisateurDAO = new UtilisateurDAO(mockConnection);
    Client client = new Client(1, "Dupont", "Jean", "jean.dupont@example.com", "password123", "123 rue de Paris", "Fleurs tropicales");

    utilisateurDAO.ajouterUtilisateur(client);

    verify(mockPreparedStatement).setString(1, "Dupont");
    verify(mockPreparedStatement).setString(2, "Jean");
    verify(mockPreparedStatement).setString(3, "jean.dupont@example.com");
    verify(mockPreparedStatement).setString(4, "password123");
    verify(mockPreparedStatement).setString(5, "123 rue de Paris");
    verify(mockPreparedStatement).setString(6, "Client");
    verify(mockPreparedStatement).setString(7, "Fleurs tropicales");
    verify(mockPreparedStatement).setNull(8, Types.VARCHAR);
    verify(mockPreparedStatement).executeUpdate();
}

@Test
public void testAjouterFleuriste() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);

    UtilisateurDAO utilisateurDAO = new UtilisateurDAO(mockConnection);
    Fleuriste fleuriste = new Fleuriste(1, "Martin", "Alice", "alice.martin@example.com", "password789", "456 rue de Nice", "Alice Florals");

    utilisateurDAO.ajouterUtilisateur(fleuriste);

    verify(mockPreparedStatement).setString(1, "Martin");
    verify(mockPreparedStatement).setString(2, "Alice");
    verify(mockPreparedStatement).setString(3, "alice.martin@example.com");
    verify(mockPreparedStatement).setString(4, "password789");
    verify(mockPreparedStatement).setString(5, "456 rue de Nice");
    verify(mockPreparedStatement).setString(6, "Fleuriste");
    verify(mockPreparedStatement).setNull(7, Types.VARCHAR);
    verify(mockPreparedStatement).setString(8, "Alice Florals");
    verify(mockPreparedStatement).executeUpdate();
}

    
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
public void testObtenirClientsParPreference_Trouves() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);
    ResultSet mockResultSet = mock(ResultSet.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
    when(mockPreparedStatement.executeQuery()).thenReturn(mockResultSet);

    // Simuler deux clients avec la même préférence
    when(mockResultSet.next()).thenReturn(true, true, false);
    when(mockResultSet.getInt("id")).thenReturn(1, 2);
    when(mockResultSet.getString("nom")).thenReturn("Dupont", "Martin");
    when(mockResultSet.getString("prenom")).thenReturn("Jean", "Alice");
    when(mockResultSet.getString("email")).thenReturn("jean.dupont@example.com", "alice.martin@example.com");
    when(mockResultSet.getString("motDePasse")).thenReturn("password123", "securePassword789");
    when(mockResultSet.getString("adresse")).thenReturn("123 rue de Paris", "456 rue de Nice");
    when(mockResultSet.getString("preferences")).thenReturn("Fleurs tropicales", "Fleurs tropicales");

    UtilisateurDAO utilisateurDAO = new UtilisateurDAO(mockConnection);

    List<Client> clients = utilisateurDAO.obtenirClientsParPreference("Fleurs tropicales");

    assertNotNull(clients, "La liste des clients ne doit pas être null.");
    assertEquals(2, clients.size(), "La liste des clients doit contenir deux éléments.");
    assertEquals("Jean", clients.get(0).getPrenom(), "Le prénom du premier client doit être 'Jean'.");
    assertEquals("Alice", clients.get(1).getPrenom(), "Le prénom du deuxième client doit être 'Alice'.");
    assertEquals("Fleurs tropicales", clients.get(0).getPreferences(), "Les préférences doivent correspondre.");
    assertEquals("Fleurs tropicales", clients.get(1).getPreferences(), "Les préférences doivent correspondre.");
}

@Test
public void testObtenirClientsParPreference_Vide() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);
    ResultSet mockResultSet = mock(ResultSet.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
    when(mockPreparedStatement.executeQuery()).thenReturn(mockResultSet);

    // Simuler aucun client trouvé
    when(mockResultSet.next()).thenReturn(false);

    UtilisateurDAO utilisateurDAO = new UtilisateurDAO(mockConnection);

    List<Client> clients = utilisateurDAO.obtenirClientsParPreference("Fleurs rares");

    assertNotNull(clients, "La liste des clients ne doit pas être null.");
    assertTrue(clients.isEmpty(), "La liste des clients doit être vide.");
}

@Test
public void testObtenirClientsParPreference_Exception() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
    when(mockPreparedStatement.executeQuery()).thenThrow(new SQLException("Erreur SQL simulée"));

    UtilisateurDAO utilisateurDAO = new UtilisateurDAO(mockConnection);

    assertThrows(SQLException.class, 
        () -> utilisateurDAO.obtenirClientsParPreference("Fleurs tropicales"),
        "Une exception SQL doit être levée.");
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
public void testObtenirUtilisateurParEmailEtMotDePasse() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);
    ResultSet mockResultSet = mock(ResultSet.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
    when(mockPreparedStatement.executeQuery()).thenReturn(mockResultSet);
    when(mockResultSet.next()).thenReturn(true);
    when(mockResultSet.getString("type")).thenReturn("Client");
    when(mockResultSet.getInt("id")).thenReturn(1);
    when(mockResultSet.getString("nom")).thenReturn("Dupont");
    when(mockResultSet.getString("prenom")).thenReturn("Jean");
    when(mockResultSet.getString("email")).thenReturn("jean.dupont@example.com");
    when(mockResultSet.getString("motDePasse")).thenReturn("password123");
    when(mockResultSet.getString("adresse")).thenReturn("123 rue de Paris");
    when(mockResultSet.getString("preferences")).thenReturn("Fleurs tropicales");

    UtilisateurDAO utilisateurDAO = new UtilisateurDAO(mockConnection);

    Utilisateur utilisateur = utilisateurDAO.obtenirUtilisateurParEmailEtMotDePasse("jean.dupont@example.com", "password123");

    assertNotNull(utilisateur);
    assertEquals("Dupont", utilisateur.getNom());
    assertEquals("Jean", utilisateur.getPrenom());
}



@Test
public void testObtenirUtilisateurParIdInexistant() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);
    ResultSet mockResultSet = mock(ResultSet.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
    when(mockPreparedStatement.executeQuery()).thenReturn(mockResultSet);
    when(mockResultSet.next()).thenReturn(false); // Aucun utilisateur trouvé

    UtilisateurDAO utilisateurDAO = new UtilisateurDAO(mockConnection);

    Utilisateur utilisateur = utilisateurDAO.obtenirUtilisateurParId(999);

    assertNull(utilisateur, "La méthode doit retourner null si aucun utilisateur n'est trouvé.");
}

@Test
public void testObtenirUtilisateurParId_Client() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);
    ResultSet mockResultSet = mock(ResultSet.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
    when(mockPreparedStatement.executeQuery()).thenReturn(mockResultSet);
    when(mockResultSet.next()).thenReturn(true); // Simule qu'une ligne est trouvée
    when(mockResultSet.getInt("id")).thenReturn(1);
    when(mockResultSet.getString("nom")).thenReturn("Dupont");
    when(mockResultSet.getString("prenom")).thenReturn("Jean");
    when(mockResultSet.getString("email")).thenReturn("jean.dupont@example.com");
    when(mockResultSet.getString("motDePasse")).thenReturn("password123");
    when(mockResultSet.getString("adresse")).thenReturn("123 rue de Paris");
    when(mockResultSet.getString("type")).thenReturn("Client");
    when(mockResultSet.getString("preferences")).thenReturn("Fleurs tropicales");

    UtilisateurDAO utilisateurDAO = new UtilisateurDAO(mockConnection);

    Utilisateur utilisateur = utilisateurDAO.obtenirUtilisateurParId(1);

    assertNotNull(utilisateur, "L'utilisateur ne doit pas être null.");
    assertTrue(utilisateur instanceof Client, "L'utilisateur doit être une instance de Client.");
    assertEquals("Dupont", utilisateur.getNom(), "Le nom doit être 'Dupont'.");
    assertEquals("Jean", utilisateur.getPrenom(), "Le prénom doit être 'Jean'.");
    assertEquals("jean.dupont@example.com", utilisateur.getEmail(), "L'email doit correspondre.");
}

@Test
public void testObtenirUtilisateurParId_Fleuriste() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);
    ResultSet mockResultSet = mock(ResultSet.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
    when(mockPreparedStatement.executeQuery()).thenReturn(mockResultSet);
    when(mockResultSet.next()).thenReturn(true); // Simule qu'une ligne est trouvée
    when(mockResultSet.getInt("id")).thenReturn(2);
    when(mockResultSet.getString("nom")).thenReturn("Martin");
    when(mockResultSet.getString("prenom")).thenReturn("Alice");
    when(mockResultSet.getString("email")).thenReturn("alice.martin@example.com");
    when(mockResultSet.getString("motDePasse")).thenReturn("securepass");
    when(mockResultSet.getString("adresse")).thenReturn("456 rue de Nice");
    when(mockResultSet.getString("type")).thenReturn("Fleuriste");
    when(mockResultSet.getString("boutique")).thenReturn("Alice Florals");

    UtilisateurDAO utilisateurDAO = new UtilisateurDAO(mockConnection);

    Utilisateur utilisateur = utilisateurDAO.obtenirUtilisateurParId(2);

    assertNotNull(utilisateur, "L'utilisateur ne doit pas être null.");
    assertTrue(utilisateur instanceof Fleuriste, "L'utilisateur doit être une instance de Fleuriste.");
    assertEquals("Martin", utilisateur.getNom(), "Le nom doit être 'Martin'.");
    assertEquals("Alice", utilisateur.getPrenom(), "Le prénom doit être 'Alice'.");
    assertEquals("alice.martin@example.com", utilisateur.getEmail(), "L'email doit correspondre.");
}

@Test
public void testObtenirUtilisateursParNom_Trouves() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);
    ResultSet mockResultSet = mock(ResultSet.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
    when(mockPreparedStatement.executeQuery()).thenReturn(mockResultSet);
    when(mockResultSet.next()).thenReturn(true, true, false); // Deux utilisateurs trouvés
    when(mockResultSet.getString("type")).thenReturn("Client", "Fleuriste");
    when(mockResultSet.getInt("id")).thenReturn(1, 2);
    when(mockResultSet.getString("nom")).thenReturn("Dupont", "Dupont");
    when(mockResultSet.getString("prenom")).thenReturn("Jean", "Marie");
    when(mockResultSet.getString("email")).thenReturn("jean.dupont@example.com", "marie.dupont@example.com");
    when(mockResultSet.getString("motDePasse")).thenReturn("password123", "password456");
    when(mockResultSet.getString("adresse")).thenReturn("123 rue de Paris", "456 rue de Lyon");
    when(mockResultSet.getString("preferences")).thenReturn("Fleurs tropicales", null);
    when(mockResultSet.getString("boutique")).thenReturn(null, "Marie Florals");

    UtilisateurDAO utilisateurDAO = new UtilisateurDAO(mockConnection);

    List<Utilisateur> utilisateurs = utilisateurDAO.obtenirUtilisateursParNom("Dupont");

    assertNotNull(utilisateurs, "La liste des utilisateurs ne doit pas être null.");
    assertEquals(2, utilisateurs.size(), "La liste des utilisateurs doit contenir deux éléments.");
    assertTrue(utilisateurs.get(0) instanceof Client, "Le premier utilisateur doit être un Client.");
    assertTrue(utilisateurs.get(1) instanceof Fleuriste, "Le deuxième utilisateur doit être un Fleuriste.");
    assertEquals("Jean", utilisateurs.get(0).getPrenom(), "Le prénom du premier utilisateur doit être 'Jean'.");
    assertEquals("Marie", utilisateurs.get(1).getPrenom(), "Le prénom du deuxième utilisateur doit être 'Marie'.");
}

@Test
public void testObtenirUtilisateursParNom_Inexistant() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);
    ResultSet mockResultSet = mock(ResultSet.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
    when(mockPreparedStatement.executeQuery()).thenReturn(mockResultSet);
    when(mockResultSet.next()).thenReturn(false); // Aucun utilisateur trouvé

    UtilisateurDAO utilisateurDAO = new UtilisateurDAO(mockConnection);

    List<Utilisateur> utilisateurs = utilisateurDAO.obtenirUtilisateursParNom("Inconnu");

    assertNotNull(utilisateurs, "La liste des utilisateurs ne doit pas être null.");
    assertTrue(utilisateurs.isEmpty(), "La liste des utilisateurs doit être vide.");
}

@Test
public void testObtenirUtilisateursParNom_Exception() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
    when(mockPreparedStatement.executeQuery()).thenThrow(new SQLException("Erreur SQL simulée"));

    UtilisateurDAO utilisateurDAO = new UtilisateurDAO(mockConnection);

    assertThrows(SQLException.class, 
        () -> utilisateurDAO.obtenirUtilisateursParNom("Dupont"),
        "Une exception SQL doit être levée.");
}

@Test
public void testObtenirTousLesUtilisateurs_Trouves() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    Statement mockStatement = mock(Statement.class);
    ResultSet mockResultSet = mock(ResultSet.class);

    when(mockConnection.createStatement()).thenReturn(mockStatement);
    when(mockStatement.executeQuery(anyString())).thenReturn(mockResultSet);

    // Simuler deux utilisateurs (Client et Fleuriste)
    when(mockResultSet.next()).thenReturn(true, true, false);
    when(mockResultSet.getInt("id")).thenReturn(1, 2);
    when(mockResultSet.getString("nom")).thenReturn("Dupont", "Martin");
    when(mockResultSet.getString("prenom")).thenReturn("Jean", "Alice");
    when(mockResultSet.getString("email")).thenReturn("jean.dupont@example.com", "alice.martin@example.com");
    when(mockResultSet.getString("motDePasse")).thenReturn("password123", "securepass");
    when(mockResultSet.getString("adresse")).thenReturn("123 rue de Paris", "456 rue de Nice");
    when(mockResultSet.getString("type")).thenReturn("Client", "Fleuriste");
    when(mockResultSet.getString("preferences")).thenReturn("Fleurs tropicales", null);
    when(mockResultSet.getString("boutique")).thenReturn(null, "Alice Florals");

    UtilisateurDAO utilisateurDAO = new UtilisateurDAO(mockConnection);

    List<Utilisateur> utilisateurs = utilisateurDAO.obtenirTousLesUtilisateurs();

    assertNotNull(utilisateurs, "La liste des utilisateurs ne doit pas être null.");
    assertEquals(2, utilisateurs.size(), "La liste des utilisateurs doit contenir deux éléments.");
    assertTrue(utilisateurs.get(0) instanceof Client, "Le premier utilisateur doit être un Client.");
    assertTrue(utilisateurs.get(1) instanceof Fleuriste, "Le deuxième utilisateur doit être un Fleuriste.");
    assertEquals("Jean", utilisateurs.get(0).getPrenom(), "Le prénom du premier utilisateur doit être 'Jean'.");
    assertEquals("Alice", utilisateurs.get(1).getPrenom(), "Le prénom du deuxième utilisateur doit être 'Alice'.");
}

@Test
public void testObtenirTousLesUtilisateurs_Vide() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    Statement mockStatement = mock(Statement.class);
    ResultSet mockResultSet = mock(ResultSet.class);

    when(mockConnection.createStatement()).thenReturn(mockStatement);
    when(mockStatement.executeQuery(anyString())).thenReturn(mockResultSet);

    // Simuler qu'aucun utilisateur n'est trouvé
    when(mockResultSet.next()).thenReturn(false);

    UtilisateurDAO utilisateurDAO = new UtilisateurDAO(mockConnection);

    List<Utilisateur> utilisateurs = utilisateurDAO.obtenirTousLesUtilisateurs();

    assertNotNull(utilisateurs, "La liste des utilisateurs ne doit pas être null.");
    assertTrue(utilisateurs.isEmpty(), "La liste des utilisateurs doit être vide.");
}

@Test
public void testObtenirTousLesUtilisateurs_Exception() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    Statement mockStatement = mock(Statement.class);

    when(mockConnection.createStatement()).thenReturn(mockStatement);
    when(mockStatement.executeQuery(anyString())).thenThrow(new SQLException("Erreur SQL simulée"));

    UtilisateurDAO utilisateurDAO = new UtilisateurDAO(mockConnection);

    assertThrows(SQLException.class,
        utilisateurDAO::obtenirTousLesUtilisateurs,
        "Une exception SQL doit être levée.");
}


@Test
public void testMettreAJourUtilisateur_Client() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);

    UtilisateurDAO utilisateurDAO = new UtilisateurDAO(mockConnection);
    Client client = new Client(
        1, "Dupont", "Jean", "jean.dupont@example.com", 
        "newPassword123", "123 rue de Paris", "Fleurs tropicales"
    );

    utilisateurDAO.mettreAJourUtilisateur(client);

    verify(mockPreparedStatement).setString(1, "Dupont");
    verify(mockPreparedStatement).setString(2, "Jean");
    verify(mockPreparedStatement).setString(3, "jean.dupont@example.com");
    verify(mockPreparedStatement).setString(4, "newPassword123");
    verify(mockPreparedStatement).setString(5, "123 rue de Paris");
    verify(mockPreparedStatement).setString(6, "Fleurs tropicales");
    verify(mockPreparedStatement).setNull(7, Types.VARCHAR);
    verify(mockPreparedStatement).setInt(8, 1);
    verify(mockPreparedStatement).executeUpdate();
}

@Test
public void testMettreAJourUtilisateur_Fleuriste() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);

    UtilisateurDAO utilisateurDAO = new UtilisateurDAO(mockConnection);
    Fleuriste fleuriste = new Fleuriste(
        2, "Martin", "Alice", "alice.martin@example.com", 
        "securePassword789", "456 rue de Nice", "Alice Florals"
    );

    utilisateurDAO.mettreAJourUtilisateur(fleuriste);

    verify(mockPreparedStatement).setString(1, "Martin");
    verify(mockPreparedStatement).setString(2, "Alice");
    verify(mockPreparedStatement).setString(3, "alice.martin@example.com");
    verify(mockPreparedStatement).setString(4, "securePassword789");
    verify(mockPreparedStatement).setString(5, "456 rue de Nice");
    verify(mockPreparedStatement).setNull(6, Types.VARCHAR);
    verify(mockPreparedStatement).setString(7, "Alice Florals");
    verify(mockPreparedStatement).setInt(8, 2);
    verify(mockPreparedStatement).executeUpdate();
}

@Test
public void testMettreAJourUtilisateur_Exception() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
    when(mockPreparedStatement.executeUpdate()).thenThrow(new SQLException("Erreur SQL simulée"));

    UtilisateurDAO utilisateurDAO = new UtilisateurDAO(mockConnection);
    Utilisateur utilisateur = new Utilisateur(
        3, "Doe", "John", "john.doe@example.com", 
        "password456", "789 rue de Marseille"
    );

    assertThrows(SQLException.class, 
        () -> utilisateurDAO.mettreAJourUtilisateur(utilisateur), 
        "Une exception SQL doit être levée.");
}

@Test
public void testObtenirFleuristesParBoutique_Trouves() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);
    ResultSet mockResultSet = mock(ResultSet.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
    when(mockPreparedStatement.executeQuery()).thenReturn(mockResultSet);

    // Simuler deux fleuristes dans la même boutique
    when(mockResultSet.next()).thenReturn(true, true, false);
    when(mockResultSet.getInt("id")).thenReturn(1, 2);
    when(mockResultSet.getString("nom")).thenReturn("Dupont", "Martin");
    when(mockResultSet.getString("prenom")).thenReturn("Jean", "Alice");
    when(mockResultSet.getString("email")).thenReturn("jean.dupont@example.com", "alice.martin@example.com");
    when(mockResultSet.getString("motDePasse")).thenReturn("password123", "securePassword789");
    when(mockResultSet.getString("adresse")).thenReturn("123 rue de Paris", "456 rue de Nice");
    when(mockResultSet.getString("boutique")).thenReturn("Les Fleurs de Jean", "Les Fleurs de Jean");

    UtilisateurDAO utilisateurDAO = new UtilisateurDAO(mockConnection);

    List<Fleuriste> fleuristes = utilisateurDAO.obtenirFleuristesParBoutique("Les Fleurs de Jean");

    assertNotNull(fleuristes, "La liste des fleuristes ne doit pas être null.");
    assertEquals(2, fleuristes.size(), "La liste des fleuristes doit contenir deux éléments.");
    assertEquals("Jean", fleuristes.get(0).getPrenom(), "Le prénom du premier fleuriste doit être 'Jean'.");
    assertEquals("Alice", fleuristes.get(1).getPrenom(), "Le prénom du deuxième fleuriste doit être 'Alice'.");
    assertEquals("Les Fleurs de Jean", fleuristes.get(0).getBoutique(), "Le nom de la boutique doit correspondre.");
    assertEquals("Les Fleurs de Jean", fleuristes.get(1).getBoutique(), "Le nom de la boutique doit correspondre.");
}

@Test
public void testObtenirFleuristesParBoutique_Vide() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);
    ResultSet mockResultSet = mock(ResultSet.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
    when(mockPreparedStatement.executeQuery()).thenReturn(mockResultSet);

    // Simuler aucun fleuriste trouvé
    when(mockResultSet.next()).thenReturn(false);

    UtilisateurDAO utilisateurDAO = new UtilisateurDAO(mockConnection);

    List<Fleuriste> fleuristes = utilisateurDAO.obtenirFleuristesParBoutique("Inconnue");

    assertNotNull(fleuristes, "La liste des fleuristes ne doit pas être null.");
    assertTrue(fleuristes.isEmpty(), "La liste des fleuristes doit être vide.");
}

@Test
public void testObtenirFleuristesParBoutique_Exception() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
    when(mockPreparedStatement.executeQuery()).thenThrow(new SQLException("Erreur SQL simulée"));

    UtilisateurDAO utilisateurDAO = new UtilisateurDAO(mockConnection);

    assertThrows(SQLException.class,
        () -> utilisateurDAO.obtenirFleuristesParBoutique("Les Fleurs de Jean"),
        "Une exception SQL doit être levée.");
}



}
