package Vues;

import java.awt.BasicStroke;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Path2D;
import java.util.List;
import javax.accessibility.AccessibleContext;
import javax.accessibility.AccessibleRole;
import javax.swing.JComponent;
import model.Fleur;
import model.Prix;

/**
 * Planche d'herbier : des fleurs posées à plat, étiquetées en bout de tige.
 */
class PlancheHerbier extends JComponent {

    private static final double LARGEUR = 142;
    private static final double HAUTEUR = 300;

    private final List<? extends Fleur> fleurs;
    private final int colonnes;

    PlancheHerbier(List<? extends Fleur> fleurs, int colonnes) {
        this.fleurs = fleurs;
        this.colonnes = colonnes;
        setPreferredSize(new Dimension(700, 620));
        getAccessibleContext().setAccessibleName("Planche d'herbier");
        StringBuilder noms = new StringBuilder();
        fleurs.forEach(f -> noms.append(f.getNom()).append(", ").append(Prix.format(f.getPrix())).append(". "));
        getAccessibleContext().setAccessibleDescription(noms.toString().trim());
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
        int lignes = (fleurs.size() + colonnes - 1) / colonnes;
        double l = getWidth() / (double) colonnes;
        double h = getHeight() / (double) lignes;
        double echelle = Math.min(l / LARGEUR, h / HAUTEUR);
        for (int i = 0; i < fleurs.size(); i++) {
            Graphics2D case_ = (Graphics2D) g.create();
            case_.translate((i % colonnes + .5) * l, (i / colonnes + .5) * h);
            case_.scale(echelle, echelle);
            specimen(case_, fleurs.get(i), i);
            case_.dispose();
        }
        g.dispose();
    }

    // Repère centré sur la case : tête en haut, étiquette en bas
    private static void specimen(Graphics2D g, Fleur fleur, int i) {
        String nom = fleur.getNom();
        double courbe = (i % 2 == 0 ? 1 : -1) * (9 + i % 3 * 5);
        double teteX = courbe * .7;
        double teteY = -92;
        double pied = 98;
        Path2D tige = new Path2D.Double();
        tige.moveTo(teteX, teteY);
        tige.quadTo(-courbe * 1.5, 10, 0, pied);
        g.setColor(Herbier.TIGE);
        g.setStroke(new BasicStroke(2.2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.draw(tige);
        // Points de la courbe où s'attachent les feuilles
        double[][] feuilles = {{.42, -.95, 46}, {.58, .9, 52}, {.76, -.7, 40}};
        for (double[] f : feuilles) {
            double t = f[0];
            double x = (1 - t) * (1 - t) * teteX + 2 * t * (1 - t) * (-courbe * 1.5);
            double y = (1 - t) * (1 - t) * teteY + 2 * t * (1 - t) * 10 + t * t * pied;
            Herbier.feuille(g, nom, x, y, f[2], f[1]);
        }
        Herbier.tete(g, nom, teteX, teteY, 41, courbe * .012);
        Herbier.etiquette(g, -60, 100, 120, 42, 0, nom, Prix.format(fleur.getPrix()));
    }
}
