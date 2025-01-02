import dao.ProduitDAO;
import java.sql.Connection;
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
import model.Produit;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestProduitDao {
  @Test
public void testAjouterProduit() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);

    ProduitDAO produitDAO = new ProduitDAO(mockConnection);
    Produit produit = new Produit(1, "Produit A", "Description A", 10.5, 20, "Catégorie A");

    produitDAO.ajouterProduit(produit);

    verify(mockConnection).prepareStatement("INSERT INTO produits (nom, description, prix, quantite, categorie) VALUES (?, ?, ?, ?, ?)");
    verify(mockPreparedStatement).setString(1, "Produit A");
    verify(mockPreparedStatement).setString(2, "Description A");
    verify(mockPreparedStatement).setDouble(3, 10.5);
    verify(mockPreparedStatement).setInt(4, 20);
    verify(mockPreparedStatement).setString(5, "Catégorie A");
    verify(mockPreparedStatement).executeUpdate();
}


@Test
public void testObtenirProduitParId() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);
    ResultSet mockResultSet = mock(ResultSet.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
    when(mockPreparedStatement.executeQuery()).thenReturn(mockResultSet);
    when(mockResultSet.next()).thenReturn(true);
    when(mockResultSet.getInt("id")).thenReturn(1);
    when(mockResultSet.getString("nom")).thenReturn("Produit A");
    when(mockResultSet.getString("description")).thenReturn("Description A");
    when(mockResultSet.getDouble("prix")).thenReturn(10.5);
    when(mockResultSet.getInt("quantite")).thenReturn(20);
    when(mockResultSet.getString("categorie")).thenReturn("Catégorie A");

    ProduitDAO produitDAO = new ProduitDAO(mockConnection);
    Produit produit = produitDAO.obtenirProduitParId(1);

    assertNotNull(produit);
    assertEquals(1, produit.getId());
    assertEquals("Produit A", produit.getNom());
    assertEquals("Description A", produit.getDescription());
    assertEquals(10.5, produit.getPrix(), 0.01);
    assertEquals(20, produit.getQuantite());
    assertEquals("Catégorie A", produit.getCategorie());
}

  @Test
public void testObtenirTousLesProduits() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    Statement mockStatement = mock(Statement.class);
    ResultSet mockResultSet = mock(ResultSet.class);

    when(mockConnection.createStatement()).thenReturn(mockStatement);
    when(mockStatement.executeQuery(anyString())).thenReturn(mockResultSet);
    when(mockResultSet.next()).thenReturn(true).thenReturn(true).thenReturn(false);
    when(mockResultSet.getInt("id")).thenReturn(1, 2);
    when(mockResultSet.getString("nom")).thenReturn("Produit A", "Produit B");
    when(mockResultSet.getString("description")).thenReturn("Description A", "Description B");
    when(mockResultSet.getDouble("prix")).thenReturn(10.5, 15.0);
    when(mockResultSet.getInt("quantite")).thenReturn(20, 30);
    when(mockResultSet.getString("categorie")).thenReturn("Catégorie A", "Catégorie B");

    ProduitDAO produitDAO = new ProduitDAO(mockConnection);
    List<Produit> produits = produitDAO.obtenirTousLesProduits();

    assertEquals(2, produits.size());
    assertEquals("Produit A", produits.get(0).getNom());
    assertEquals("Produit B", produits.get(1).getNom());
}


@Test
public void testMettreAJourProduit() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);

    ProduitDAO produitDAO = new ProduitDAO(mockConnection);
    Produit produit = new Produit(1, "Produit A", "Description A", 12.0, 25, "Catégorie Modifiée");

    produitDAO.mettreAJourProduit(produit);

    verify(mockPreparedStatement).setString(1, "Produit A");
    verify(mockPreparedStatement).setString(2, "Description A");
    verify(mockPreparedStatement).setDouble(3, 12.0);
    verify(mockPreparedStatement).setInt(4, 25);
    verify(mockPreparedStatement).setString(5, "Catégorie Modifiée");
    verify(mockPreparedStatement).setInt(6, 1);
    verify(mockPreparedStatement).executeUpdate();
}

@Test
public void testSupprimerProduit() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    PreparedStatement mockPreparedStatement = mock(PreparedStatement.class);

    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);

    ProduitDAO produitDAO = new ProduitDAO(mockConnection);

    produitDAO.supprimerProduit(1);

    verify(mockPreparedStatement).setInt(1, 1);
    verify(mockPreparedStatement).executeUpdate();
}

@Test
public void testObtenirTousLesProduitsVide() throws SQLException {
    Connection mockConnection = mock(Connection.class);
    Statement mockStatement = mock(Statement.class);
    ResultSet mockResultSet = mock(ResultSet.class);

    when(mockConnection.createStatement()).thenReturn(mockStatement);
    when(mockStatement.executeQuery(anyString())).thenReturn(mockResultSet);
    when(mockResultSet.next()).thenReturn(false); // Simule une table vide

    ProduitDAO produitDAO = new ProduitDAO(mockConnection);

    List<Produit> produits = produitDAO.obtenirTousLesProduits();

    assertNotNull(produits);
    assertTrue(produits.isEmpty(), "La liste des produits doit être vide.");
}




}
