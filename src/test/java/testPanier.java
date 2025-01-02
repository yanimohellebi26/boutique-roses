

import model.Article;
import model.Panier;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class testPanier {
 @Test
public void testConstructeur() {
    Panier panier = new Panier();
    assertNotNull(panier.getArticles(), "La liste des articles ne doit pas être null.");
    assertEquals(0, panier.getArticles().size(), "Le panier doit être initialisé vide.");
}

   
@Test
public void testAjouterArticle() {
    Panier panier = new Panier();
    Article mockArticle = mock(Article.class);

    panier.ajouterArticle(mockArticle);
    assertEquals(1, panier.getArticles().size(), "Le panier doit contenir 1 article après l'ajout.");
    assertTrue(panier.getArticles().contains(mockArticle), "Le panier doit contenir l'article ajouté.");
}

@Test
public void testAjouterArticlesMultiples() {
    Panier panier = new Panier();
    Article mockArticle1 = mock(Article.class);
    Article mockArticle2 = mock(Article.class);

    panier.ajouterArticle(mockArticle1);
    panier.ajouterArticle(mockArticle2);

    assertEquals(2, panier.getArticles().size(), "Le panier doit contenir 2 articles après l'ajout.");
}



@Test
public void testAjouterArticleNull() {
    Panier panier = new Panier();

    Exception exception = assertThrows(IllegalArgumentException.class, () -> {
        panier.ajouterArticle(null);
    });
    assertEquals("L'article ne peut pas être null.", exception.getMessage());
}

@Test
public void testSupprimerArticle() {
    Panier panier = new Panier();
    Article mockArticle = mock(Article.class);

    panier.ajouterArticle(mockArticle);
    panier.supprimerArticle(mockArticle);

    assertEquals(0, panier.getArticles().size(), "Le panier doit être vide après la suppression de l'article.");
    assertFalse(panier.getArticles().contains(mockArticle), "Le panier ne doit plus contenir l'article supprimé.");
}


@Test
public void testSupprimerArticleNonPresent() {
    Panier panier = new Panier();
    Article mockArticle = mock(Article.class);

    panier.supprimerArticle(mockArticle);

    assertEquals(0, panier.getArticles().size(), "Le panier doit rester vide après la suppression d'un article non présent.");
}

@Test
public void testCalculerPrixTotal() {
    Panier panier = new Panier();
    Article mockArticle1 = mock(Article.class);
    Article mockArticle2 = mock(Article.class);

    when(mockArticle1.calculerPrixTotal()).thenReturn(10.0);
    when(mockArticle2.calculerPrixTotal()).thenReturn(15.0);

    panier.ajouterArticle(mockArticle1);
    panier.ajouterArticle(mockArticle2);

    assertEquals(25.0, panier.calculerPrixTotal(), 0.01, "Le prix total doit être la somme des prix des articles.");
}


@Test
public void testToStringAvecArticlesMultiples() {
    Panier panier = new Panier();
    Article mockArticle1 = mock(Article.class);
    Article mockArticle2 = mock(Article.class);

    when(mockArticle1.toString()).thenReturn("Article 1");
    when(mockArticle2.toString()).thenReturn("Article 2");
    when(mockArticle1.calculerPrixTotal()).thenReturn(10.0);
    when(mockArticle2.calculerPrixTotal()).thenReturn(15.0);

    panier.ajouterArticle(mockArticle1);
    panier.ajouterArticle(mockArticle2);

    String result = panier.toString();
    assertTrue(result.contains("Article 1"), "La méthode toString doit inclure 'Article 1'.");
    assertTrue(result.contains("Article 2"), "La méthode toString doit inclure 'Article 2'.");
    assertTrue(result.contains("Prix total : 25.0 €"), "La méthode toString doit inclure le prix total correct.");
}


@Test
public void testPanierVide() {
    Panier panier = new Panier();

    assertEquals(0.0, panier.calculerPrixTotal(), 0.01, "Le prix total d'un panier vide doit être 0.");
    String result = panier.toString();
    assertTrue(result.contains("Contenu du panier :"), "La méthode toString doit contenir 'Contenu du panier :' pour un panier vide.");
    assertTrue(result.contains("Prix total : 0.0 €"), "La méthode toString doit indiquer un prix total de 0 pour un panier vide.");
}


@Test
public void testCalculerPrixTotalPanierVide() {
    Panier panier = new Panier();
    assertEquals(0.0, panier.calculerPrixTotal(), 0.01, "Le prix total d'un panier vide doit être 0.");
}

    

@Test
public void testGettersHerites() {
    Panier panier = new Panier();

    assertEquals("Panier", panier.getNom(), "Le nom du panier doit être 'Panier'.");
    assertEquals("Panier contenant des articles divers", panier.getDescription(), "La description du panier doit être correcte.");
    assertEquals(0.0, panier.getPrix(), 0.01, "Le prix du panier doit être 0 pour un panier vide.");
}

}
