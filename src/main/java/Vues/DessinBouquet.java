package Vues;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import javax.accessibility.AccessibleContext;
import javax.accessibility.AccessibleRole;
import javax.swing.JComponent;
import javax.swing.Timer;
import model.Bouquet;
import model.Fleur;
import model.Panier;
import model.Prix;

/**
 * Dessine un bouquet : ses tiges, son papier et son vase, avec une étiquette par espèce.
 * Abonné au contrôleur, il se redessine à chaque modification du bouquet en cours.
 *
 * Le dessin est fait dans un repère fixe, posé au milieu du bord de la table
 * (y négatif vers le haut), puis mis à l'échelle du composant.
 */
public class DessinBouquet extends JComponent implements Observer {

    private static final double HAUTEUR = 640;
    private static final double LARGEUR_ETIQUETTES = 780;
    private static final double LARGEUR_SEULE = 430;
    private static final double LIEN = -178;          // là où les tiges sont liées
    private static final double CENTRE = -385;        // centre du dôme de fleurs
    private static final double ANGLE_OR = Math.toRadians(137.508);
    private static final int DUREE_POUSSE = 260;

    private final boolean avecEtiquettes;
    private final String nom;   // nom du bouquet quand il est posé sur l'étal du panier
    private double prix;
    private final List<Fleur> fleurs = new ArrayList<>();
    private String papier;
    private String vase;

    private double pousse = 1;   // avancement de la dernière tige, de 0 à 1
    private long debutPousse;
    private final Timer horloge = new Timer(16, e -> avancerPousse());

    public DessinBouquet() {
        this(null);
    }

    /** Bouquet posé sur l'étal : une seule étiquette, à son nom, sous la table. */
    public DessinBouquet(String nom) {
        this.nom = nom;
        this.avecEtiquettes = nom == null;
        setPreferredSize(avecEtiquettes ? new Dimension(740, 640) : new Dimension(215, 330));
    }

    /** Montre un bouquet donné, sans animation. */
    public void montrer(Bouquet b) {
        fleurs.clear();
        fleurs.addAll(b.getFleurs());
        papier = b.getPapier();
        vase = b.getVase();
        prix = b.calculerPrixTotal();
        getAccessibleContext().setAccessibleName("Dessin du bouquet");
        getAccessibleContext().setAccessibleDescription(b.getResume());
        repaint();
    }

    @Override
    public void bouquetModifie(Bouquet b) {
        boolean nouvelleTige = b.getFleurs().size() > fleurs.size();
        montrer(b);
        if (nouvelleTige && isShowing()) {
            pousse = 0;
            debutPousse = System.currentTimeMillis();
            horloge.restart();
        } else {
            horloge.stop();
            pousse = 1;
        }
    }

    @Override
    public void miseAJour(Panier p) {
        // Le dessin suit le bouquet en cours, pas le panier
    }

    private void avancerPousse() {
        double t = Math.min(1, (System.currentTimeMillis() - debutPousse) / (double) DUREE_POUSSE);
        pousse = 1 - Math.pow(1 - t, 3);
        if (t >= 1 || !isShowing()) {
            pousse = 1;
            horloge.stop();
        }
        repaint();
    }

    @Override
    public AccessibleContext getAccessibleContext() {
        if (accessibleContext == null) {
            accessibleContext = new AccessibleJComponent() {
                @Override
                public AccessibleRole getAccessibleRole() {
                    return AccessibleRole.CANVAS;
                }
            };
        }
        return accessibleContext;
    }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0.create();
        Herbier.lisser(g);
        double largeur = avecEtiquettes ? LARGEUR_ETIQUETTES : LARGEUR_SEULE;
        double sousTable = avecEtiquettes ? 0 : 76;   // place de l'étiquette, à taille fixe
        double echelle = Math.min(getWidth() / largeur, (getHeight() - sousTable) / HAUTEUR);
        g.translate(getWidth() / 2.0, (getHeight() - sousTable) / 2.0 + echelle * (HAUTEUR / 2 - 34));
        if (!avecEtiquettes && !nom.isEmpty()) {
            Herbier.etiquette(g, -62, 24, 124, 42, 0, nom, Prix.format(prix));
        }
        g.scale(echelle, echelle);

        List<Point2D> tetes = placerTetes();
        double etendue = 0;
        for (Point2D t : tetes) {
            etendue = Math.max(etendue, Math.abs(t.getX()));
        }

        g.setColor(Theme.TRAIT);
        g.setStroke(new BasicStroke(1.4f));
        double table = avecEtiquettes ? 190 : getWidth() / 2.0 / echelle;
        g.draw(new Line2D.Double(-table, 0, table, 0));

        double ouverture = Math.max(92, etendue * .86 + 26);
        papierArriere(g, ouverture);
        for (int i = 0; i < tetes.size(); i++) {
            tige(g, i, tetes.get(i));
        }
        papierAvant(g, ouverture);
        vase(g);

        double r = rayon();
        Integer[] ordre = new Integer[tetes.size()];
        for (int i = 0; i < ordre.length; i++) {
            ordre[i] = i;
        }
        // Les fleurs du haut sont derrière, celles du bas devant
        java.util.Arrays.sort(ordre, Comparator.comparingDouble(i -> tetes.get(i).getY()));
        for (int i : ordre) {
            Point2D t = tetes.get(i);
            double p = i == tetes.size() - 1 ? pousse : 1;
            Herbier.tete(g, fleurs.get(i).getNom(), t.getX(), t.getY(), r * (.25 + .75 * p), inclinaison(t));
        }
        if (avecEtiquettes) {
            if (fleurs.isEmpty()) {
                inviter(g);
            } else {
                etiqueter(g, tetes, r);
            }
        }
        g.dispose();
    }

    private double rayon() {
        return Math.max(20, Math.min(44, 158 / Math.sqrt(Math.max(1, fleurs.size()))));
    }

    // Chaque tige garde sa place quand on en ajoute une autre (spirale de tournesol),
    // jusqu'à une quinzaine de fleurs ; au-delà, le dôme se resserre.
    private List<Point2D> placerTetes() {
        int n = fleurs.size();
        double pas = Math.min(46, 178 / Math.sqrt(Math.max(1, n)));
        List<Point2D> points = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            double d = pas * Math.sqrt(i + .3);
            double a = i * ANGLE_OR - 1.9;
            double x = d * Math.cos(a) * 1.04;
            double y = CENTRE + d * Math.sin(a) * .84;
            if (i == n - 1 && pousse < 1) {
                x *= pousse;
                y = LIEN + (y - LIEN) * (.35 + .65 * pousse);
            }
            points.add(new Point2D.Double(x, y));
        }
        return points;
    }

    private static double inclinaison(Point2D tete) {
        return Math.atan2(tete.getX(), LIEN - tete.getY() + 60) * .9;
    }

    private void tige(Graphics2D g, int i, Point2D tete) {
        double x = tete.getX();
        Path2D p = new Path2D.Double();
        p.moveTo(x, tete.getY());
        p.quadTo(x * .42, (tete.getY() + LIEN) / 2 + 18, x * .07, LIEN);
        // Sous le lien, les tiges se croisent jusqu'au fond du vase
        p.lineTo(-x * .16, -16);
        g.setColor(Herbier.TIGE);
        g.setStroke(new BasicStroke(2.3f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.draw(p);
        if (i % 2 == 0) {
            double cote = x < 0 ? -1 : 1;
            Herbier.feuille(g, fleurs.get(i).getNom(), x * .62, (tete.getY() * .62 + LIEN * .38), 74, cote * (.75 + (i % 3) * .22));
        }
    }

    private static Color couleurPapier(String papier) {
        if (papier.contains("kraft")) {
            return new Color(0xCDB08B);
        }
        return papier.contains("rose") ? new Color(0xE6C6CC) : new Color(0xF5F7F8);
    }

    private void papierArriere(Graphics2D g, double o) {
        if (papier == null) {
            return;
        }
        Path2D p = new Path2D.Double();
        p.moveTo(-24, LIEN);
        p.lineTo(-o * 1.06, -352);
        p.lineTo(-o * .74, -424);
        p.lineTo(-o * .3, -398);
        p.lineTo(o * .1, -446);
        p.lineTo(o * .52, -402);
        p.lineTo(o * .84, -418);
        p.lineTo(o * 1.08, -346);
        p.lineTo(24, LIEN);
        p.lineTo(33, -128);
        p.lineTo(-33, -128);
        p.closePath();
        Color c = Herbier.ton(couleurPapier(papier), .92);
        g.setColor(c);
        g.fill(p);
        g.setColor(Herbier.ton(c, .86));
        g.setStroke(new BasicStroke(1.1f));
        g.draw(p);
    }

    private void papierAvant(Graphics2D g, double o) {
        if (papier == null) {
            return;
        }
        Color c = couleurPapier(papier);
        // Deux rabats croisés devant les tiges
        pan(g, Herbier.ton(c, .97), new double[][]{{o * 1.08, -346}, {o * .2, -262}, {-22, LIEN - 6}, {24, LIEN}});
        pan(g, c, new double[][]{{-o * 1.06, -352}, {-o * .34, -286}, {22, LIEN - 14}, {24, LIEN}, {-24, LIEN}});
        g.setColor(Herbier.TIGE);
        g.setStroke(new BasicStroke(5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.draw(new Line2D.Double(-23, LIEN, 23, LIEN));
    }

    private static void pan(Graphics2D g, Color c, double[][] points) {
        Path2D p = new Path2D.Double();
        p.moveTo(points[0][0], points[0][1]);
        for (int i = 1; i < points.length; i++) {
            p.lineTo(points[i][0], points[i][1]);
        }
        p.closePath();
        g.setColor(c);
        g.fill(p);
        g.setColor(Herbier.ton(c, .82));
        g.setStroke(new BasicStroke(1.1f));
        g.draw(p);
    }

    private void vase(Graphics2D g) {
        if (vase == null) {
            return;
        }
        if (vase.contains("verre")) {
            Path2D verre = forme(52, 38, 150);
            g.setColor(new Color(255, 255, 255, 70));
            g.fill(verre);
            g.setColor(new Color(120, 160, 180, 85));   // eau
            g.fill(forme(47, 38, 100));
            g.setColor(new Color(0x7F98A6));
            g.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g.draw(verre);
            g.setColor(new Color(255, 255, 255, 170));
            g.setStroke(new BasicStroke(3.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g.draw(new Line2D.Double(-39, -134, -31, -40));
        } else {
            // Gobelet en carton, opaque : on ne voit plus les tiges
            Color carton = new Color(0x9FB0A4);
            g.setColor(carton);
            g.fill(forme(48, 34, 140));
            g.setColor(Herbier.ton(carton, .88));
            g.setStroke(new BasicStroke(1.4f));
            for (int i = -3; i <= 3; i++) {
                g.draw(new Line2D.Double(i * 12.5, -128, i * 9, -3));
            }
            g.setColor(Herbier.ton(carton, 1.35));
            g.fill(new java.awt.geom.RoundRectangle2D.Double(-53, -146, 106, 13, 6, 6));
        }
    }

    private static Path2D forme(double haut, double bas, double hauteur) {
        Path2D p = new Path2D.Double();
        p.moveTo(-haut, -hauteur);
        p.lineTo(-bas, -5);
        p.quadTo(-bas, -1, -bas + 5, -1);
        p.lineTo(bas - 5, -1);
        p.quadTo(bas, -1, bas, -5);
        p.lineTo(haut, -hauteur);
        p.closePath();
        return p;
    }

    private static void inviter(Graphics2D g) {
        g.setColor(Theme.ENCRE_DOUCE);
        Font f = Theme.texte(18f);
        g.setFont(f);
        String[] lignes = {"Choisissez une fleur,", "puis ajoutez une première tige."};
        for (int i = 0; i < lignes.length; i++) {
            g.drawString(lignes[i], (float) (-g.getFontMetrics().stringWidth(lignes[i]) / 2.0), -500 + i * 25);
        }
    }

    // Une espèce et ses deux fleurs les plus au bord, une de chaque côté
    private record Repere(String espece, String texte, String prix, Point2D aGauche, Point2D aDroite) {
        Point2D tete(int cote) {
            return cote < 0 ? aGauche : aDroite;
        }
    }

    private void etiqueter(Graphics2D g, List<Point2D> tetes, double r) {
        List<Repere> gauche = new ArrayList<>();
        List<Repere> droite = new ArrayList<>();
        Bouquet compte = new Bouquet();
        fleurs.forEach(compte::ajouterFleur);
        List<Repere> tous = new ArrayList<>();
        for (Map.Entry<String, Integer> espece : compte.compterParEspece().entrySet()) {
            Point2D aGauche = null;
            Point2D aDroite = null;
            double prixTige = 0;
            for (int i = 0; i < fleurs.size(); i++) {
                if (fleurs.get(i).getNom().equals(espece.getKey())) {
                    Point2D t = tetes.get(i);
                    prixTige = fleurs.get(i).getPrix();
                    aGauche = aGauche == null || t.getX() < aGauche.getX() ? t : aGauche;
                    aDroite = aDroite == null || t.getX() > aDroite.getX() ? t : aDroite;
                }
            }
            String texte = espece.getValue() == 1 ? espece.getKey() : espece.getValue() + " × " + espece.getKey();
            tous.add(new Repere(espece.getKey(), texte, Prix.format(prixTige), aGauche, aDroite));
        }
        // Chaque espèce va du côté dont elle est le plus proche, à parts égales,
        // pour que les fils traversent le moins possible le bouquet
        tous.sort(Comparator.comparingDouble(e -> e.aGauche().getX() + e.aDroite().getX()));
        for (int i = 0; i < tous.size(); i++) {
            boolean versGauche = tous.size() == 1 ? tous.get(i).aGauche().getX() < 0 : i < (tous.size() + 1) / 2;
            (versGauche ? gauche : droite).add(tous.get(i));
        }
        colonne(g, gauche, -1, r);
        colonne(g, droite, 1, r);
    }

    private static void colonne(Graphics2D g, List<Repere> reperes, int cote, double r) {
        final double l = 150;
        final double h = 42;
        final double pas = 62;
        reperes.sort(Comparator.comparingDouble(e -> e.tete(cote).getY()));
        double haut = -596;
        double[] ys = new double[reperes.size()];
        for (int i = 0; i < ys.length; i++) {
            ys[i] = Math.max(reperes.get(i).tete(cote).getY() - h / 2, i == 0 ? haut : ys[i - 1] + pas);
        }
        double x = cote < 0 ? -LARGEUR_ETIQUETTES / 2 + 6 : LARGEUR_ETIQUETTES / 2 - 6 - l;
        double pointe = cote < 0 ? x + l - 8 : x + 8;
        g.setStroke(new BasicStroke(1.1f));
        for (int i = 0; i < ys.length; i++) {
            Point2D t = reperes.get(i).tete(cote);
            double bord = reperes.get(i).espece().equals("Lavande") ? .3 : .8;
            g.setColor(Herbier.TIGE);
            g.draw(new Line2D.Double(pointe, ys[i] + h / 2, t.getX() + cote * r * bord, t.getY()));
            Herbier.etiquette(g, x, ys[i], l, h, -cote, reperes.get(i).texte(), reperes.get(i).prix());
        }
    }
}
