package Vues;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;
import java.util.List;
import javax.swing.Icon;
import model.Chrysanthème;
import model.FleurAbstraite;
import model.Gerbera;
import model.Jasmin;
import model.Lavande;
import model.Lys;
import model.Marguerite;
import model.Orchidee;
import model.Pivoine;
import model.Rose;
import model.Tulipe;

/**
 * Dessin des fleurs en papier découpé : une forme et une couleur par espèce.
 * Chaque tête est dessinée autour de l'origine, la tige partant vers le bas.
 */
final class Herbier {

    static final Color TIGE = new Color(0x3F5B47);
    static final Color FEUILLE = new Color(0x6B8A6E);
    private static final Color FEUILLE_OMBRE = new Color(0x557359);
    private static final Color POLLEN = new Color(0xD9A93A);
    private static final Color TERRE = new Color(0x6A4A36);

    private Herbier() {
    }

    /** Les espèces vendues, dans l'ordre de l'étal. */
    static List<FleurAbstraite> especes() {
        return List.of(new Rose(), new Tulipe(), new Pivoine(), new Gerbera(), new Marguerite(),
                new Chrysanthème(), new Lys(), new Orchidee(), new Jasmin(), new Lavande());
    }

    static Color couleur(String nom) {
        return switch (nom) {
            case "Rose" -> new Color(0xB4485A);
            case "Tulipe" -> new Color(0xE9C64B);
            case "Pivoine" -> new Color(0xE2A3B3);
            case "Gerbera" -> new Color(0xDD7B42);
            case "Marguerite" -> new Color(0xFCFCF8);
            case "Chrysanthème" -> new Color(0xC99532);
            case "Lys" -> new Color(0xF3F2E2);
            case "Orchidée" -> new Color(0x9A4F80);
            case "Jasmin" -> new Color(0xFAF3DC);
            case "Lavande" -> new Color(0x8379B4);
            default -> new Color(0xC9A0A0);
        };
    }

    static Color ton(Color c, double facteur) {
        if (facteur <= 1) {
            return new Color((int) (c.getRed() * facteur), (int) (c.getGreen() * facteur), (int) (c.getBlue() * facteur));
        }
        double t = facteur - 1;
        return new Color((int) (c.getRed() + (255 - c.getRed()) * t), (int) (c.getGreen() + (255 - c.getGreen()) * t),
                (int) (c.getBlue() + (255 - c.getBlue()) * t));
    }

    static void lisser(Graphics2D g) {
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
    }

    /** Tête de fleur de rayon r, centrée en (x, y) et inclinée d'un angle en radians. */
    static void tete(Graphics2D g0, String nom, double x, double y, double r, double angle) {
        Graphics2D g = (Graphics2D) g0.create();
        lisser(g);
        g.translate(x, y);
        g.rotate(angle);
        g.setStroke(new BasicStroke((float) Math.max(0.7, r * 0.03), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        Color c = couleur(nom);
        switch (nom) {
            case "Rose" -> rose(g, r, c);
            case "Tulipe" -> tulipe(g, r, c);
            case "Pivoine" -> pivoine(g, r, c);
            case "Gerbera" -> {
                couronne(g, 16, r, r * .17, .15, .2, ton(c, .84));
                couronne(g, 16, r * .86, r * .16, .15, 0, c);
                disque(g, 0, 0, r * .34, TERRE);
                disque(g, 0, 0, r * .2, ton(c, .7));
            }
            case "Chrysanthème" -> {
                couronne(g, 20, r, r * .13, .55, 0, ton(c, .8));
                couronne(g, 17, r * .8, r * .13, .55, .1, ton(c, .92));
                couronne(g, 13, r * .58, r * .13, .55, .2, c);
                couronne(g, 9, r * .34, r * .11, .5, .3, ton(c, 1.25));
            }
            case "Lys" -> lys(g, r * 1.08, c);
            case "Orchidée" -> orchidee(g, r, c);
            case "Jasmin" -> jasmin(g, r, c);
            case "Lavande" -> lavande(g, r, c);
            default -> {
                couronne(g, 13, r, r * .2, 0, 0, c);
                disque(g, 0, 0, r * .27, POLLEN);
                disque(g, 0, 0, r * .15, ton(POLLEN, .85));
            }
        }
        g.dispose();
    }

    // Pétale partant de l'origine vers le haut ; pointe = 0 pour un bout rond, 1 pour un bout effilé
    private static Path2D petale(double longueur, double largeur, double pointe) {
        Path2D p = new Path2D.Double();
        double k = largeur * 1.33;
        p.moveTo(0, 0);
        p.curveTo(-k * .55, -longueur * .25, -k * 1.2, -longueur * (1.02 - pointe * .3), -k * .12 * (1 - pointe), -longueur);
        p.lineTo(k * .12 * (1 - pointe), -longueur);
        p.curveTo(k * 1.2, -longueur * (1.02 - pointe * .3), k * .55, -longueur * .25, 0, 0);
        p.closePath();
        return p;
    }

    private static void decoupe(Graphics2D g, java.awt.Shape forme, Color c) {
        g.setColor(c);
        g.fill(forme);
        g.setColor(ton(c, .78));
        g.draw(forme);
    }

    private static void couronne(Graphics2D g, int n, double longueur, double largeur, double pointe, double depart, Color c) {
        Path2D p = petale(longueur, largeur, pointe);
        for (int i = 0; i < n; i++) {
            decoupe(g, AffineTransform.getRotateInstance(depart + 2 * Math.PI * i / n).createTransformedShape(p), c);
        }
    }

    private static void disque(Graphics2D g, double x, double y, double r, Color c) {
        g.setColor(c);
        g.fill(new Ellipse2D.Double(x - r, y - r, 2 * r, 2 * r));
    }

    private static void rose(Graphics2D g, double r, Color c) {
        couronne(g, 5, r, r * .58, 0, .2, ton(c, .86));
        couronne(g, 5, r * .78, r * .48, 0, .83, c);
        couronne(g, 4, r * .54, r * .38, 0, .3, ton(c, 1.14));
        disque(g, 0, 0, r * .3, c);
        // Cœur enroulé, d'un seul trait
        Path2D spirale = new Path2D.Double();
        for (int i = 0; i <= 44; i++) {
            double a = i * .27;
            double d = r * .3 * i / 44;
            if (i == 0) {
                spirale.moveTo(0, 0);
            } else {
                spirale.lineTo(d * Math.cos(a), d * Math.sin(a));
            }
        }
        g.setColor(ton(c, .62));
        g.setStroke(new BasicStroke((float) (r * .05), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.draw(spirale);
    }

    private static void tulipe(Graphics2D g, double r, Color c) {
        AffineTransform bas = AffineTransform.getTranslateInstance(0, r * .85);
        Path2D p = petale(r * 1.75, r * .5, .55);
        for (double a : new double[]{-.2, .2}) {
            AffineTransform t = new AffineTransform(bas);
            t.rotate(a);
            decoupe(g, t.createTransformedShape(p), ton(c, .84));
        }
        for (double a : new double[]{-.42, .42}) {
            AffineTransform t = new AffineTransform(bas);
            t.rotate(a);
            decoupe(g, t.createTransformedShape(petale(r * 1.62, r * .48, .6)), ton(c, .93));
        }
        decoupe(g, bas.createTransformedShape(petale(r * 1.55, r * .58, .45)), c);
    }

    private static void pivoine(Graphics2D g, double r, Color c) {
        couronne(g, 9, r, r * .36, 0, 0, ton(c, .9));
        couronne(g, 8, r * .8, r * .33, 0, .3, c);
        couronne(g, 7, r * .6, r * .28, 0, .1, ton(c, 1.22));
        couronne(g, 6, r * .4, r * .22, 0, .4, ton(c, .94));
        couronne(g, 5, r * .22, r * .13, 0, 0, ton(c, .78));
    }

    private static void lys(Graphics2D g, double r, Color c) {
        couronne(g, 3, r, r * .25, 1, Math.PI / 3, ton(c, .93));
        couronne(g, 3, r, r * .29, .95, 0, c);
        for (int i = 0; i < 6; i++) {
            double a = i * Math.PI / 3 + .52;
            double x = Math.sin(a) * r * .42;
            double y = -Math.cos(a) * r * .42;
            g.setColor(ton(FEUILLE, 1.2));
            g.draw(new java.awt.geom.Line2D.Double(0, 0, x, y));
            disque(g, x, y, r * .06, new Color(0xA85B2C));
        }
        disque(g, 0, 0, r * .09, FEUILLE);
    }

    private static void orchidee(Graphics2D g, double r, Color c) {
        couronne(g, 3, r, r * .27, .3, 0, ton(c, 1.35));
        Path2D aile = petale(r * .98, r * .52, 0);
        for (double a : new double[]{-1.25, 1.25}) {
            decoupe(g, AffineTransform.getRotateInstance(a).createTransformedShape(aile), c);
        }
        Path2D labelle = petale(r * .62, r * .3, .2);
        decoupe(g, AffineTransform.getRotateInstance(Math.PI).createTransformedShape(labelle), ton(c, .68));
        disque(g, 0, 0, r * .14, POLLEN);
    }

    private static void jasmin(Graphics2D g, double r, Color c) {
        double[][] etoiles = {{-.5, .32, .44}, {.52, .28, .44}, {-.36, -.5, .42}, {.42, -.52, .4}, {0, -.05, .52}};
        g.setColor(TIGE);
        for (double[] e : etoiles) {
            g.draw(new java.awt.geom.Line2D.Double(0, r * .95, e[0] * r, e[1] * r));
        }
        for (double[] e : etoiles) {
            AffineTransform avant = g.getTransform();
            g.translate(e[0] * r, e[1] * r);
            couronne(g, 5, r * e[2], r * e[2] * .27, .5, e[0], c);
            disque(g, 0, 0, r * .07, POLLEN);
            g.setTransform(avant);
        }
    }

    private static void lavande(Graphics2D g, double r, Color c) {
        g.setColor(TIGE);
        g.draw(new java.awt.geom.Line2D.Double(0, r, 0, -r * 1.1));
        for (int i = 0; i < 7; i++) {
            double y = r * .85 - i * r * .32;
            double taille = r * (.4 - i * .028);
            for (double a : new double[]{-.85, .85, 0}) {
                AffineTransform t = AffineTransform.getTranslateInstance(0, y);
                t.rotate(a);
                decoupe(g, t.createTransformedShape(petale(taille, taille * .4, .2)), a == 0 ? ton(c, 1.18) : c);
            }
        }
    }

    /** Feuille attachée en (x, y), d'une longueur et d'un angle donnés. */
    static void feuille(Graphics2D g, String nom, double x, double y, double longueur, double angle) {
        // Feuilles étroites pour les bulbes, l'orchidée et la lavande ; ovales pour les autres
        double largeur = switch (nom) {
            case "Tulipe", "Orchidée" -> .16;
            case "Lys", "Lavande" -> .1;
            default -> .24;
        };
        AffineTransform t = AffineTransform.getTranslateInstance(x, y);
        t.rotate(angle);
        g.setColor(FEUILLE);
        g.fill(t.createTransformedShape(petale(longueur, longueur * largeur, .9)));
        g.setColor(FEUILLE_OMBRE);
        g.setStroke(new BasicStroke(1f));
        g.draw(t.createTransformedShape(new java.awt.geom.Line2D.Double(0, 0, 0, -longueur * .85)));
    }

    /**
     * Étiquette de jardinier : un carton à bout pointu, percé d'un trou.
     * sens : -1 si la pointe est à gauche, 1 à droite, 0 en haut.
     */
    static void etiquette(Graphics2D g, double x, double y, double l, double h, int sens, String nom, String prix) {
        double p = sens == 0 ? 13 : 15;
        Path2D carton = new Path2D.Double();
        double trouX;
        double trouY;
        double texteX;
        double texteY = y;
        if (sens == 0) {
            carton.moveTo(x + l / 2 - 11, y - p);
            carton.lineTo(x + l / 2 + 11, y - p);
            carton.lineTo(x + l, y);
            carton.lineTo(x + l, y + h);
            carton.lineTo(x, y + h);
            carton.lineTo(x, y);
            trouX = x + l / 2;
            trouY = y - p + 7;
            texteX = x + l / 2;
        } else if (sens > 0) {
            carton.moveTo(x, y);
            carton.lineTo(x + l - p, y);
            carton.lineTo(x + l, y + h / 2 - 7);
            carton.lineTo(x + l, y + h / 2 + 7);
            carton.lineTo(x + l - p, y + h);
            carton.lineTo(x, y + h);
            trouX = x + l - 8;
            trouY = y + h / 2;
            texteX = x + (l - p) / 2 + 1;
        } else {
            carton.moveTo(x + l, y);
            carton.lineTo(x + p, y);
            carton.lineTo(x, y + h / 2 - 7);
            carton.lineTo(x, y + h / 2 + 7);
            carton.lineTo(x + p, y + h);
            carton.lineTo(x + l, y + h);
            trouX = x + 8;
            trouY = y + h / 2;
            texteX = x + p + (l - p) / 2 - 1;
        }
        carton.closePath();
        g.setColor(Theme.CARTON);
        g.fill(carton);
        g.setStroke(new BasicStroke(1f));
        g.setColor(Theme.TRAIT);
        g.draw(carton);
        disque(g, trouX, trouY, 2.6, TIGE);

        g.setColor(Theme.ENCRE);
        ecrire(g, nom, Theme.gras(14f), texteX, texteY + h / 2 - 3);
        g.setColor(Theme.ENCRE_DOUCE);
        ecrire(g, prix, Theme.texte(13f), texteX, texteY + h / 2 + 13);
    }

    private static void ecrire(Graphics2D g, String texte, Font police, double centreX, double base) {
        g.setFont(police);
        FontMetrics m = g.getFontMetrics();
        g.drawString(texte, (float) (centreX - m.stringWidth(texte) / 2.0), (float) base);
    }

    /** Petite fleur pour les listes de choix. */
    static Icon icone(String nom, int cote) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                tete((Graphics2D) g, nom, x + cote / 2.0, y + cote / 2.0, cote * .44, 0);
            }

            @Override
            public int getIconWidth() {
                return cote;
            }

            @Override
            public int getIconHeight() {
                return cote;
            }
        };
    }
}
