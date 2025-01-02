import dao.CommandeDAO;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;
import model.Commande;
import model.Panier;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import java.sql.SQLException;
import java.sql.Statement;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class testCommandeDao {
    
    
    @Test
public void testObtenirCommandeParId_Trouve() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);
    ResultSet mockResultSet = mock(ResultSet.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
    when(mockPreparedStatement.executeQuery()).thenReturn(mockResultSet);
    when(mockResultSet.next()).thenReturn(true); // Simule la présence d'une commande
    when(mockResultSet.getInt("id")).thenReturn(1);
    when(mockResultSet.getString("panier")).thenReturn("{}"); // JSON vide pour simuler un panier
    when(mockResultSet.getString("clientNom")).thenReturn("Jean Dupont");
    when(mockResultSet.getString("clientAdresse")).thenReturn("123 Rue de Paris");
    when(mockResultSet.getTimestamp("dateCommande")).thenReturn(new Timestamp(new Date().getTime()));
    when(mockResultSet.getString("statut")).thenReturn("EN_COURS");

    CommandeDAO commandeDAO = new CommandeDAO(mockConnection);

    Commande commande = commandeDAO.obtenirCommandeParId(1);

    assertNotNull(commande, "La commande ne doit pas être null.");
    assertEquals(1, commande.getId(), "L'ID de la commande doit être 1.");
    assertEquals("Jean Dupont", commande.getClientNom(), "Le nom du client doit être 'Jean Dupont'.");
    assertEquals("123 Rue de Paris", commande.getClientAdresse(), "L'adresse du client doit être '123 Rue de Paris'.");
    assertEquals("EN_COURS", commande.getStatut(), "Le statut de la commande doit être 'EN_COURS'.");
}

@Test
public void testObtenirCommandeParId_Inexistante() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);
    ResultSet mockResultSet = mock(ResultSet.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
    when(mockPreparedStatement.executeQuery()).thenReturn(mockResultSet);
    when(mockResultSet.next()).thenReturn(false); // Simule l'absence d'une commande

    CommandeDAO commandeDAO = new CommandeDAO(mockConnection);

    Commande commande = commandeDAO.obtenirCommandeParId(999);

    assertNull(commande, "La commande doit être null pour un ID inexistant.");
}

@Test
public void testObtenirCommandeParId_Exception() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
    when(mockPreparedStatement.executeQuery()).thenThrow(new SQLException("Erreur SQL simulée"));

    CommandeDAO commandeDAO = new CommandeDAO(mockConnection);

    assertThrows(SQLException.class, () -> commandeDAO.obtenirCommandeParId(1), "Une exception SQL doit être levée.");
}

    
@Test
public void testObtenirCommandeParIdAvecDonneesManquantes() throws SQLException {
    Connection connection = mock(Connection.class);
    PreparedStatement preparedStatement = mock(PreparedStatement.class);
    ResultSet resultSet = mock(ResultSet.class);

    when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
    when(preparedStatement.executeQuery()).thenReturn(resultSet);
    when(resultSet.next()).thenReturn(true);
    when(resultSet.getString("panier")).thenReturn(null); // Panier manquant

    CommandeDAO commandeDAO = new CommandeDAO(connection);

    assertThrows(NullPointerException.class, () -> commandeDAO.obtenirCommandeParId(1), 
        "Un panier manquant doit lever une exception.");
}

@Test
public void testAjouterCommande() throws SQLException {
    Connection connection = mock(Connection.class);
    PreparedStatement preparedStatement = mock(PreparedStatement.class);

    when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);

    CommandeDAO commandeDAO = new CommandeDAO(connection);
    Date now = new Date();
    Commande commande = new Commande(
        1, new Panier(), "Jean Dupont", "123 Rue de Paris", now, "EN_COURS"
    );

    commandeDAO.ajouterCommande(commande);

    verify(preparedStatement).setTimestamp(4, new Timestamp(now.getTime())); // Comparaison avec une conversion explicite
    verify(preparedStatement).executeUpdate();
}



@Test
public void testObtenirToutesLesCommandes_Trouvees() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    Statement mockStatement = mock(Statement.class);
    ResultSet mockResultSet = mock(ResultSet.class);

    when(mockConnection.createStatement()).thenReturn(mockStatement);
    when(mockStatement.executeQuery(anyString())).thenReturn(mockResultSet);

    // Simule deux commandes trouvées dans la base de données
    when(mockResultSet.next()).thenReturn(true, true, false); // Deux résultats suivis de false
    when(mockResultSet.getInt("id")).thenReturn(1, 2);
    when(mockResultSet.getString("panier")).thenReturn("{}", "{}");
    when(mockResultSet.getString("clientNom")).thenReturn("Jean Dupont", "Marie Curie");
    when(mockResultSet.getString("clientAdresse")).thenReturn("123 Rue de Paris", "45 Boulevard Haussmann");
    when(mockResultSet.getTimestamp("dateCommande")).thenReturn(
        new Timestamp(new Date().getTime()),
        new Timestamp(new Date().getTime())
    );
    when(mockResultSet.getString("statut")).thenReturn("EN_COURS", "LIVREE");

    CommandeDAO commandeDAO = new CommandeDAO(mockConnection);

    List<Commande> commandes = commandeDAO.obtenirToutesLesCommandes();

    assertNotNull(commandes, "La liste des commandes ne doit pas être null.");
    assertEquals(2, commandes.size(), "La liste des commandes doit contenir deux éléments.");

    // Vérifications sur la première commande
    assertEquals(1, commandes.get(0).getId(), "L'ID de la première commande doit être 1.");
    assertEquals("Jean Dupont", commandes.get(0).getClientNom(), "Le nom du client de la première commande doit être 'Jean Dupont'.");
    assertEquals("EN_COURS", commandes.get(0).getStatut(), "Le statut de la première commande doit être 'EN_COURS'.");

    // Vérifications sur la deuxième commande
    assertEquals(2, commandes.get(1).getId(), "L'ID de la deuxième commande doit être 2.");
    assertEquals("Marie Curie", commandes.get(1).getClientNom(), "Le nom du client de la deuxième commande doit être 'Marie Curie'.");
    assertEquals("LIVREE", commandes.get(1).getStatut(), "Le statut de la deuxième commande doit être 'LIVREE'.");
}

@Test
public void testObtenirToutesLesCommandes_Vide() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    Statement mockStatement = mock(Statement.class);
    ResultSet mockResultSet = mock(ResultSet.class);

    when(mockConnection.createStatement()).thenReturn(mockStatement);
    when(mockStatement.executeQuery(anyString())).thenReturn(mockResultSet);

    // Simule aucun résultat trouvé
    when(mockResultSet.next()).thenReturn(false);

    CommandeDAO commandeDAO = new CommandeDAO(mockConnection);

    List<Commande> commandes = commandeDAO.obtenirToutesLesCommandes();

    assertNotNull(commandes, "La liste des commandes ne doit pas être null.");
    assertTrue(commandes.isEmpty(), "La liste des commandes doit être vide.");
}

@Test
public void testObtenirToutesLesCommandes_Exception() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    Statement mockStatement = mock(Statement.class);

    when(mockConnection.createStatement()).thenReturn(mockStatement);
    when(mockStatement.executeQuery(anyString())).thenThrow(new SQLException("Erreur SQL simulée"));

    CommandeDAO commandeDAO = new CommandeDAO(mockConnection);

    assertThrows(SQLException.class, 
        () -> commandeDAO.obtenirToutesLesCommandes(),
        "Une exception SQL doit être levée.");
}


@Test
public void testMettreAJourCommande_Succes() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);

    CommandeDAO commandeDAO = new CommandeDAO(mockConnection);

    // Création d'une commande à mettre à jour
    Panier panier = new Panier(); // Un panier simulé (vide ou minimal)
    Commande commande = new Commande(
        1, 
        panier, 
        "Jean Dupont", 
        "456 Rue de Nice", 
        new Date(), 
        "LIVREE"
    );

    commandeDAO.mettreAJourCommande(commande);

    verify(mockPreparedStatement).setString(eq(1), any(String.class)); // Panier converti en JSON
    verify(mockPreparedStatement).setString(2, "Jean Dupont");
    verify(mockPreparedStatement).setString(3, "456 Rue de Nice");
    verify(mockPreparedStatement).setTimestamp(eq(4), any(Timestamp.class)); // Date de la commande
    verify(mockPreparedStatement).setString(5, "LIVREE");
    verify(mockPreparedStatement).setInt(6, 1); // ID de la commande
    verify(mockPreparedStatement).executeUpdate();
}

@Test
public void testMettreAJourCommande_CommandeInexistante() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
    when(mockPreparedStatement.executeUpdate()).thenReturn(0); // Simule aucune mise à jour effectuée

    CommandeDAO commandeDAO = new CommandeDAO(mockConnection);

    Panier panier = new Panier();
    Commande commande = new Commande(
        999, 
        panier, 
        "Jean Dupont", 
        "456 Rue de Nice", 
        new Date(), 
        "LIVREE"
    );

    commandeDAO.mettreAJourCommande(commande);

    verify(mockPreparedStatement).executeUpdate();
}

@Test
public void testMettreAJourCommande_Exception() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
    when(mockPreparedStatement.executeUpdate()).thenThrow(new SQLException("Erreur SQL simulée"));

    CommandeDAO commandeDAO = new CommandeDAO(mockConnection);

    Panier panier = new Panier();
    Commande commande = new Commande(
        1, 
        panier, 
        "Jean Dupont", 
        "456 Rue de Nice", 
        new Date(), 
        "LIVREE"
    );

    assertThrows(SQLException.class, 
        () -> commandeDAO.mettreAJourCommande(commande),
        "Une exception SQL doit être levée.");
}





@Test
public void testAjouterCommande_Succes() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);

    CommandeDAO commandeDAO = new CommandeDAO(mockConnection);

    // Création d'une commande à ajouter
    Panier panier = new Panier(); // Un panier simulé (vide ou minimal)
    Date dateCommande = new Date();
    Commande commande = new Commande(
        1,
        panier,
        "Jean Dupont",
        "123 Rue de Paris",
        dateCommande,
        "EN_COURS"
    );

    commandeDAO.ajouterCommande(commande);

    verify(mockPreparedStatement).setString(eq(1), any(String.class)); // Panier converti en JSON
    verify(mockPreparedStatement).setString(2, "Jean Dupont");
    verify(mockPreparedStatement).setString(3, "123 Rue de Paris");
    verify(mockPreparedStatement).setTimestamp(eq(4), any(Timestamp.class)); // Date de la commande
    verify(mockPreparedStatement).setString(5, "EN_COURS");
    verify(mockPreparedStatement).executeUpdate();
}

@Test
public void testAjouterCommande_PanierVide() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);

    CommandeDAO commandeDAO = new CommandeDAO(mockConnection);

    // Création d'une commande avec un panier vide
    Panier panier = new Panier();
    Date dateCommande = new Date();
    Commande commande = new Commande(
        2,
        panier,
        "Marie Curie",
        "45 Boulevard Haussmann",
        dateCommande,
        "EN_COURS"
    );

    commandeDAO.ajouterCommande(commande);

    verify(mockPreparedStatement).setString(eq(1), any(String.class)); // Panier vide en JSON
    verify(mockPreparedStatement).setString(2, "Marie Curie");
    verify(mockPreparedStatement).setString(3, "45 Boulevard Haussmann");
    verify(mockPreparedStatement).setTimestamp(eq(4), any(Timestamp.class));
    verify(mockPreparedStatement).setString(5, "EN_COURS");
    verify(mockPreparedStatement).executeUpdate();
}

@Test
public void testAjouterCommande_Exception() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
    when(mockPreparedStatement.executeUpdate()).thenThrow(new SQLException("Erreur SQL simulée"));

    CommandeDAO commandeDAO = new CommandeDAO(mockConnection);

    Panier panier = new Panier();
    Date dateCommande = new Date();
    Commande commande = new Commande(
        3,
        panier,
        "Albert Einstein",
        "99 Avenue de la Science",
        dateCommande,
        "EN_COURS"
    );

    assertThrows(SQLException.class, 
        () -> commandeDAO.ajouterCommande(commande),
        "Une exception SQL doit être levée.");
}




@Test
public void testSupprimerCommande() throws SQLException {
    Connection connection = mock(Connection.class);
    PreparedStatement preparedStatement = mock(PreparedStatement.class);

    when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);

    CommandeDAO commandeDAO = new CommandeDAO(connection);

    commandeDAO.supprimerCommande(1);

    verify(preparedStatement).setInt(1, 1);
    verify(preparedStatement).executeUpdate();
}



@Test
public void testSupprimerCommandeInexistante() throws SQLException {
    Connection connection = mock(Connection.class);
    PreparedStatement preparedStatement = mock(PreparedStatement.class);

    when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
    when(preparedStatement.executeUpdate()).thenReturn(0); // Simule aucune ligne supprimée

    CommandeDAO commandeDAO = new CommandeDAO(connection);
    commandeDAO.supprimerCommande(999); // ID inexistant

    verify(preparedStatement).setInt(1, 999);
    verify(preparedStatement).executeUpdate();
}


@Test
public void testAjouterCommandeAvecPanier() throws SQLException {
    Connection connection = mock(Connection.class);
    PreparedStatement preparedStatement = mock(PreparedStatement.class);

    when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);

    CommandeDAO commandeDAO = new CommandeDAO(connection);
    Panier panier = new Panier(); 
    Date now = new Date();
    Commande commande = new Commande(1, panier, "Jean Dupont", "123 Rue de Paris", now, "EN_COURS");

    commandeDAO.ajouterCommande(commande);

    verify(preparedStatement).setString(eq(1), any(String.class)); 
    verify(preparedStatement).setString(2, "Jean Dupont");
    verify(preparedStatement).setString(3, "123 Rue de Paris");
    verify(preparedStatement).setTimestamp(4, new Timestamp(now.getTime()));
    verify(preparedStatement).setString(5, "EN_COURS");
    verify(preparedStatement).executeUpdate();
}



@Test
public void testObtenirCommandeParIdInexistante() throws SQLException {
    Connection connection = mock(Connection.class);
    PreparedStatement preparedStatement = mock(PreparedStatement.class);
    ResultSet resultSet = mock(ResultSet.class);

    when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
    when(preparedStatement.executeQuery()).thenReturn(resultSet);
    when(resultSet.next()).thenReturn(false);
    CommandeDAO commandeDAO = new CommandeDAO(connection);

    Commande commande = commandeDAO.obtenirCommandeParId(999); 
    assertNull(commande, "La commande doit être null pour un ID inexistant.");
}


@Test
public void testObtenirToutesLesCommandesVide() throws SQLException {
    Connection connection = mock(Connection.class);
    Statement statement = mock(Statement.class);
    ResultSet resultSet = mock(ResultSet.class);

    when(connection.createStatement()).thenReturn(statement);
    when(statement.executeQuery(anyString())).thenReturn(resultSet);
    when(resultSet.next()).thenReturn(false);
    CommandeDAO commandeDAO = new CommandeDAO(connection);

    List<Commande> commandes = commandeDAO.obtenirToutesLesCommandes();

    assertNotNull(commandes);
    assertTrue(commandes.isEmpty(), "La liste des commandes doit être vide.");
}


@Test
public void testAjouterCommandeAvecException() throws SQLException {
    Connection connection = mock(Connection.class);
    PreparedStatement preparedStatement = mock(PreparedStatement.class);

    when(connection.prepareStatement(anyString())).thenThrow(new SQLException("Erreur SQL simulée"));

    CommandeDAO commandeDAO = new CommandeDAO(connection);
    Commande commande = new Commande(1, new Panier(), "Jean Dupont", "123 Rue de Paris", new Date(), "EN_COURS");

    assertThrows(SQLException.class, () -> commandeDAO.ajouterCommande(commande), "Une exception SQL doit être levée.");
}


@Test
public void testMettreAJourCommandeInexistante() throws SQLException {
    Connection connection = mock(Connection.class);
    PreparedStatement preparedStatement = mock(PreparedStatement.class);

    when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
    when(preparedStatement.executeUpdate()).thenReturn(0); // Simule aucune mise à jour effectuée

    CommandeDAO commandeDAO = new CommandeDAO(connection);
    Commande commande = new Commande(1, new Panier(), "Jean Dupont", "456 Rue modifiée", new Date(), "LIVREE");

    commandeDAO.mettreAJourCommande(commande);

    verify(preparedStatement).executeUpdate();
}

@Test
public void testSupprimerCommande_Succes() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);

    CommandeDAO commandeDAO = new CommandeDAO(mockConnection);

    // Suppression d'une commande existante
    int commandeId = 1;

    commandeDAO.supprimerCommande(commandeId);

    verify(mockPreparedStatement).setInt(1, commandeId); // Vérifie que l'ID est bien défini
    verify(mockPreparedStatement).executeUpdate(); // Vérifie que la requête est exécutée
}

@Test
public void testSupprimerCommande_Inexistante() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
    when(mockPreparedStatement.executeUpdate()).thenReturn(0); // Simule aucune suppression effectuée

    CommandeDAO commandeDAO = new CommandeDAO(mockConnection);

    // Suppression d'une commande inexistante
    int commandeId = 999;

    commandeDAO.supprimerCommande(commandeId);

    verify(mockPreparedStatement).setInt(1, commandeId); // Vérifie que l'ID est bien défini
    verify(mockPreparedStatement).executeUpdate(); // Vérifie que la méthode tente l'exécution
}

@Test
public void testSupprimerCommande_Exception() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
    when(mockPreparedStatement.executeUpdate()).thenThrow(new SQLException("Erreur SQL simulée"));

    CommandeDAO commandeDAO = new CommandeDAO(mockConnection);

    // Suppression avec une exception SQL
    int commandeId = 1;

    assertThrows(SQLException.class, 
        () -> commandeDAO.supprimerCommande(commandeId),
        "Une exception SQL doit être levée.");
}


@Test
public void testConstructeurCommandeDAO() {
    // Simule une connexion
    Connection mockConnection = mock(Connection.class);

    // Crée une instance de CommandeDAO avec la connexion simulée
    CommandeDAO commandeDAO = new CommandeDAO(mockConnection);

    // Vérifie que l'objet est correctement initialisé
    assertNotNull(commandeDAO, "L'objet CommandeDAO ne doit pas être null.");
}



@Test
public void testConvertirJsonEnPanier_Vide() {
    CommandeDAO commandeDAO = new CommandeDAO(null); // Pas besoin de connexion pour ce test

    String json = "{\"articles\": []}"; // JSON représentant un panier vide

    Panier panier = commandeDAO.convertirJsonEnPanier(json);

    assertNotNull(panier, "Le panier ne doit pas être null.");
    assertTrue(panier.getArticles().isEmpty(), "Le panier doit être vide.");
}

@Test
public void testConvertirJsonEnPanier_JsonInvalide() {
    CommandeDAO commandeDAO = new CommandeDAO(null); // Pas besoin de connexion pour ce test

    String json = "invalid-json"; // Chaîne JSON invalide

    Panier panier = commandeDAO.convertirJsonEnPanier(json);

    assertNull(panier, "La méthode doit retourner null pour un JSON invalide.");
}




}
