package Vues;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Rectangle;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;
import java.awt.geom.RoundRectangle2D;
import java.io.IOException;
import java.io.InputStream;
import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.border.Border;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.plaf.basic.BasicCheckBoxUI;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicScrollBarUI;
import javax.swing.plaf.basic.BasicSpinnerUI;
import javax.swing.plaf.basic.BasicTextAreaUI;
import javax.swing.plaf.basic.BasicTextFieldUI;
import javax.swing.plaf.basic.BasicPasswordFieldUI;
import javax.swing.text.JTextComponent;

/**
 * Habillage commun des fenêtres client : gris-bleu d'une planche d'herbier,
 * vert de feuillage, et la police National Park (panneaux gravés des parcs).
 *
 * Les fichiers .form de NetBeans restent la description des composants ; chaque vue
 * appelle ces méthodes après initComponents() pour les habiller et les disposer.
 */
final class Theme {

    static final Color FOND = new Color(0xDCE5EB);
    static final Color CARTON = new Color(0xF6F9FA);
    static final Color TRAIT = new Color(0x9FB0BA);
    static final Color ENCRE = new Color(0x22312A);
    static final Color ENCRE_DOUCE = new Color(0x4D5F57);
    static final Color FEUILLAGE = new Color(0x47664F);
    static final Color CHOIX = new Color(0xC8D7CC);
    static final Color ALERTE = new Color(0x93362F);

    static final Dimension FENETRE = new Dimension(1080, 680);
    private static final int ARRONDI = 6;

    private static final Font REGULIERE = charger("NationalPark-Regular.ttf", Font.PLAIN);
    private static final Font GRASSE = charger("NationalPark-Bold.ttf", Font.BOLD);

    private Theme() {
    }

    private static Font charger(String fichier, int style) {
        try (InputStream flux = Theme.class.getResourceAsStream("/fonts/" + fichier)) {
            if (flux != null) {
                return Font.createFont(Font.TRUETYPE_FONT, flux);
            }
        } catch (IOException | FontFormatException e) {
            System.err.println("Police " + fichier + " illisible : " + e.getMessage());
        }
        return new Font(Font.SANS_SERIF, style, 12);
    }

    static Font texte(float taille) {
        return REGULIERE.deriveFont(taille);
    }

    static Font gras(float taille) {
        return GRASSE.deriveFont(taille);
    }

    /** Fenêtre en deux parties : les commandes à gauche, le dessin à droite. */
    static void composer(JFrame fenetre, String titre, JComponent commandes, int largeur, JComponent dessin) {
        JPanel racine = new JPanel(new BorderLayout(28, 0));
        racine.setBackground(FOND);
        racine.setBorder(BorderFactory.createEmptyBorder(28, 36, 28, 24));
        racine.setPreferredSize(FENETRE);
        commandes.setPreferredSize(new Dimension(largeur, 10));
        racine.add(commandes, BorderLayout.WEST);
        racine.add(dessin, BorderLayout.CENTER);
        fenetre.setContentPane(racine);
        fenetre.setTitle(titre);
        fenetre.pack();
        fenetre.setMinimumSize(new Dimension(900, 660));
        fenetre.setLocationRelativeTo(null);
    }

    /** Colonne de composants alignés à gauche, tous de la même largeur. */
    static final class Colonne extends JPanel {
        private int ligne;

        Colonne() {
            super(new GridBagLayout());
            setOpaque(false);
        }

        Colonne ajouter(JComponent c, int espaceAvant) {
            return poser(c, espaceAvant, 0);
        }

        /** Le composant prend toute la hauteur qui reste. */
        Colonne etirer(JComponent c, int espaceAvant) {
            return poser(c, espaceAvant, 1);
        }

        Colonne ressort() {
            JPanel vide = new JPanel(null);
            vide.setOpaque(false);
            return poser(vide, 0, 1);
        }

        private Colonne poser(JComponent c, int espaceAvant, double poids) {
            add(c, new GridBagConstraints(0, ligne++, 1, 1, 1, poids, GridBagConstraints.NORTHWEST,
                    poids > 0 ? GridBagConstraints.BOTH : GridBagConstraints.HORIZONTAL,
                    new Insets(espaceAvant, 0, 0, 0), 0, 0));
            return this;
        }
    }

    /** Composants côte à côte ; poids 0 = largeur naturelle. */
    static JPanel rangee(int ecart, double[] poids, JComponent... composants) {
        JPanel p = new JPanel(new GridBagLayout());
        p.setOpaque(false);
        for (int i = 0; i < composants.length; i++) {
            if (poids[i] > 0) {
                composants[i].setPreferredSize(new Dimension(10, composants[i].getPreferredSize().height));
            }
            p.add(composants[i], new GridBagConstraints(i, 0, 1, 1, poids[i], 0, GridBagConstraints.WEST,
                    GridBagConstraints.HORIZONTAL, new Insets(0, i == 0 ? 0 : ecart, 0, 0), 0, 0));
        }
        return p;
    }

    /** Étiquette au-dessus de son champ. */
    static JPanel legende(String texte, JComponent champ) {
        JLabel l = new JLabel(texte);
        etiquette(l);
        l.setLabelFor(champ);
        JPanel p = new JPanel(new BorderLayout(0, 5));
        p.setOpaque(false);
        p.add(l, BorderLayout.NORTH);
        p.add(champ, BorderLayout.CENTER);
        return p;
    }

    static void titre(JLabel l, String texte) {
        l.setText(texte);
        l.setFont(gras(28f));
        l.setForeground(ENCRE);
        l.setHorizontalAlignment(SwingConstants.LEFT);
    }

    static void etiquette(JLabel l) {
        l.setFont(texte(15f));
        l.setForeground(ENCRE_DOUCE);
    }

    /** Texte qui passe à la ligne, avec la place réservée pour un nombre de lignes. */
    static JTextArea paragraphe(String texte, int lignes) {
        JTextArea t = new JTextArea(texte);
        t.setUI(new BasicTextAreaUI());
        t.setEditable(false);
        t.setFocusable(false);
        t.setOpaque(false);
        t.setLineWrap(true);
        t.setWrapStyleWord(true);
        t.setFont(texte(15f));
        t.setForeground(ENCRE_DOUCE);
        t.setBorder(BorderFactory.createEmptyBorder());
        Dimension d = new Dimension(10, lignes * t.getFontMetrics(t.getFont()).getHeight() + 2);
        t.setPreferredSize(d);
        t.setMinimumSize(d);
        return t;
    }

    /** Place réservée aux messages d'erreur ou d'information. */
    static JTextArea message() {
        return paragraphe("", 3);
    }

    static void dire(JTextArea message, String texte, boolean erreur) {
        message.setForeground(erreur ? ALERTE : ENCRE);
        message.setText(texte);
    }

    static void total(JLabel l) {
        l.setFont(gras(20f));
        l.setForeground(ENCRE);
    }

    static void champ(JTextComponent c) {
        if (c instanceof javax.swing.JPasswordField p) {
            p.setUI(new BasicPasswordFieldUI());
        } else if (c instanceof javax.swing.JTextField t) {
            t.setUI(new BasicTextFieldUI());
        }
        c.setText("");
        c.setFont(texte(16f));
        c.setForeground(ENCRE);
        c.setBackground(CARTON);
        c.setCaretColor(ENCRE);
        c.setSelectionColor(CHOIX);
        c.setSelectedTextColor(ENCRE);
        cadre(c, new Insets(8, 10, 8, 10));
        c.setPreferredSize(new Dimension(10, 40));
        c.setMinimumSize(new Dimension(10, 40));
    }

    // Trait fin, qui passe au vert quand le composant a le focus
    private static void cadre(JComponent c, Insets marge) {
        Border repos = new Contour(TRAIT, 1f, marge);
        Border actif = new Contour(FEUILLAGE, 2f, marge);
        c.setBorder(repos);
        c.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                c.setBorder(actif);
            }

            @Override
            public void focusLost(FocusEvent e) {
                c.setBorder(repos);
            }
        });
    }

    private record Contour(Color couleur, float epaisseur, Insets marge) implements Border {
        @Override
        public void paintBorder(Component c, Graphics g0, int x, int y, int l, int h) {
            Graphics2D g = (Graphics2D) g0.create();
            Herbier.lisser(g);
            g.setColor(couleur);
            g.setStroke(new BasicStroke(epaisseur));
            double d = epaisseur / 2;
            g.draw(new java.awt.geom.Rectangle2D.Double(x + d, y + d, l - epaisseur, h - epaisseur));
            g.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(marge.top, marge.left, marge.bottom, marge.right);
        }

        @Override
        public boolean isBorderOpaque() {
            return false;
        }
    }

    /** Texte en lecture seule posé directement sur le fond. */
    static void recapitulatif(JTextArea t, JScrollPane defilement) {
        t.setUI(new BasicTextAreaUI());
        t.setEditable(false);
        t.setFocusable(false);
        t.setLineWrap(true);
        t.setWrapStyleWord(true);
        t.setFont(texte(16f));
        t.setForeground(ENCRE);
        t.setBackground(FOND);
        t.setBorder(BorderFactory.createEmptyBorder());
        defilement(defilement);
        defilement.setBorder(BorderFactory.createEmptyBorder());
    }

    static void zoneDeSaisie(JTextArea t, JScrollPane defilement) {
        t.setUI(new BasicTextAreaUI());
        t.setLineWrap(true);
        t.setWrapStyleWord(true);
        t.setFont(texte(16f));
        t.setForeground(ENCRE);
        t.setBackground(CARTON);
        t.setCaretColor(ENCRE);
        t.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        defilement(defilement);
        defilement.setBorder(BorderFactory.createLineBorder(TRAIT));
    }

    static void defilement(JScrollPane s) {
        s.setBackground(FOND);
        s.getViewport().setBackground(FOND);
        for (JScrollBar barre : new JScrollBar[]{s.getVerticalScrollBar(), s.getHorizontalScrollBar()}) {
            boolean verticale = barre.getOrientation() == JScrollBar.VERTICAL;
            barre.setUI(new Ascenseur());
            barre.setUnitIncrement(18);
            barre.setPreferredSize(verticale ? new Dimension(10, 10) : new Dimension(10, 10));
        }
    }

    private static final class Ascenseur extends BasicScrollBarUI {
        @Override
        protected JButton createDecreaseButton(int orientation) {
            return sansTaille();
        }

        @Override
        protected JButton createIncreaseButton(int orientation) {
            return sansTaille();
        }

        private static JButton sansTaille() {
            JButton b = new JButton();
            b.setPreferredSize(new Dimension(0, 0));
            b.setFocusable(false);
            return b;
        }

        @Override
        protected void paintTrack(Graphics g, JComponent c, Rectangle r) {
            g.setColor(FOND);
            g.fillRect(r.x, r.y, r.width, r.height);
        }

        @Override
        protected void paintThumb(Graphics g0, JComponent c, Rectangle r) {
            Graphics2D g = (Graphics2D) g0.create();
            Herbier.lisser(g);
            g.setColor(TRAIT);
            g.fill(new RoundRectangle2D.Double(r.x + 2, r.y + 2, r.width - 4, r.height - 4, 6, 6));
            g.dispose();
        }
    }

    static void boutonPrincipal(AbstractButton b, String texte) {
        bouton(b, texte, FEUILLAGE, Color.WHITE, null);
    }

    static void bouton(AbstractButton b, String texte) {
        bouton(b, texte, FOND, ENCRE, TRAIT);
    }

    private static void bouton(AbstractButton b, String texte, Color fond, Color encre, Color trait) {
        b.setText(texte);
        b.setUI(new Plat(fond, trait));
        b.setFont(gras(16f));
        b.setForeground(encre);
        b.setOpaque(false);
        b.setRolloverEnabled(true);
        b.setFocusPainted(true);
        b.setHorizontalAlignment(SwingConstants.CENTER);
        b.setHorizontalTextPosition(SwingConstants.CENTER);
        b.setBorder(BorderFactory.createEmptyBorder(9, 16, 9, 16));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(null);
        Dimension d = b.getPreferredSize();
        b.setPreferredSize(new Dimension(d.width, 42));
        b.setMinimumSize(new Dimension(d.width, 42));
    }

    private static final class Plat extends BasicButtonUI {
        private final Color fond;
        private final Color trait;

        Plat(Color fond, Color trait) {
            this.fond = fond;
            this.trait = trait;
        }

        @Override
        public void paint(Graphics g0, JComponent c) {
            AbstractButton b = (AbstractButton) c;
            Graphics2D g = (Graphics2D) g0.create();
            Herbier.lisser(g);
            Color f = fond;
            if (!b.isEnabled()) {
                f = new Color(0xC6D1D7);
            } else if (b.getModel().isPressed()) {
                f = Herbier.ton(fond, .84);
            } else if (b.getModel().isRollover()) {
                f = Herbier.ton(fond, .93);
            }
            int l = c.getWidth();
            int h = c.getHeight();
            g.setColor(f);
            g.fill(new RoundRectangle2D.Double(.5, .5, l - 1, h - 1, ARRONDI, ARRONDI));
            if (trait != null && b.isEnabled()) {
                g.setColor(trait);
                g.draw(new RoundRectangle2D.Double(.5, .5, l - 1, h - 1, ARRONDI, ARRONDI));
            }
            g.dispose();
            Herbier.lisser((Graphics2D) g0);
            super.paint(g0, c);
        }

        @Override
        protected void paintText(Graphics g, AbstractButton b, Rectangle r, String texte) {
            g.setColor(b.isEnabled() ? b.getForeground() : ENCRE_DOUCE);
            g.drawString(texte, r.x, r.y + g.getFontMetrics().getAscent());
        }

        @Override
        protected void paintFocus(Graphics g0, AbstractButton b, Rectangle v, Rectangle t, Rectangle i) {
            Graphics2D g = (Graphics2D) g0.create();
            Herbier.lisser(g);
            g.setColor(trait == null ? Color.WHITE : FEUILLAGE);
            g.setStroke(new BasicStroke(1.6f));
            g.draw(new RoundRectangle2D.Double(3.5, 3.5, b.getWidth() - 7, b.getHeight() - 7, 4, 4));
            g.dispose();
        }

        @Override
        protected void paintButtonPressed(Graphics g, AbstractButton b) {
            // L'état enfoncé est déjà peint dans paint()
        }
    }

    static void liste(JComboBox<?> c) {
        c.setUI(new Liste());
        c.setFont(texte(16f));
        c.setForeground(ENCRE);
        c.setBackground(CARTON);
        c.setMaximumRowCount(10);
        cadre(c, new Insets(2, 6, 2, 2));
        c.setPreferredSize(new Dimension(10, 42));
        c.setMinimumSize(new Dimension(10, 42));
        c.setRenderer(new CelluleListe());
    }

    /** Cellule d'une liste : la valeur, et sa fleur quand c'en est une. */
    private static final class CelluleListe extends javax.swing.DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(javax.swing.JList<?> l, Object valeur, int i, boolean choisi, boolean focus) {
            boolean fleur = valeur instanceof model.Fleur;
            String texte = String.valueOf(valeur);
            if (fleur) {
                model.Fleur f = (model.Fleur) valeur;
                texte = f.getNom() + ", " + model.Prix.format(f.getPrix());
            }
            super.getListCellRendererComponent(l, valeur == null ? "" : texte, i, choisi, false);
            setIcon(fleur ? Herbier.icone(((model.Fleur) valeur).getNom(), 24) : null);
            setIconTextGap(10);
            setFont(Theme.texte(16f));
            setForeground(ENCRE);
            setBackground(choisi && i >= 0 ? CHOIX : CARTON);
            setBorder(BorderFactory.createEmptyBorder(5, i < 0 ? 4 : 10, 5, 8));
            return this;
        }
    }

    private static final class Liste extends BasicComboBoxUI {
        @Override
        protected JButton createArrowButton() {
            JButton b = new JButton() {
                @Override
                protected void paintComponent(Graphics g0) {
                    chevron(g0, getWidth(), getHeight(), 1);
                }
            };
            b.setBorder(BorderFactory.createEmptyBorder());
            b.setContentAreaFilled(false);
            b.setFocusable(false);
            return b;
        }

        @Override
        public void paintCurrentValue(Graphics g, Rectangle r, boolean focus) {
            super.paintCurrentValue(g, r, false);
        }

        @Override
        public void paintCurrentValueBackground(Graphics g, Rectangle r, boolean focus) {
            g.setColor(CARTON);
            g.fillRect(r.x, r.y, r.width, r.height);
        }
    }

    private static void chevron(Graphics g0, int l, int h, int sens) {
        Graphics2D g = (Graphics2D) g0.create();
        Herbier.lisser(g);
        g.setColor(ENCRE_DOUCE);
        g.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        Path2D p = new Path2D.Double();
        p.moveTo(l / 2.0 - 5, h / 2.0 - 2.5 * sens);
        p.lineTo(l / 2.0, h / 2.0 + 2.5 * sens);
        p.lineTo(l / 2.0 + 5, h / 2.0 - 2.5 * sens);
        g.draw(p);
        g.dispose();
    }

    static void compteur(JSpinner s) {
        s.setUI(new BasicSpinnerUI() {
            private Component fleche(int sens) {
                JButton b = new JButton() {
                    @Override
                    protected void paintComponent(Graphics g0) {
                        chevron(g0, getWidth(), getHeight(), sens);
                    }
                };
                b.setBorder(BorderFactory.createEmptyBorder());
                b.setContentAreaFilled(false);
                b.setFocusable(false);
                b.setPreferredSize(new Dimension(30, 18));
                return b;
            }

            @Override
            protected Component createNextButton() {
                Component b = fleche(-1);
                installNextButtonListeners(b);
                return b;
            }

            @Override
            protected Component createPreviousButton() {
                Component b = fleche(1);
                installPreviousButtonListeners(b);
                return b;
            }
        });
        s.setBackground(CARTON);
        s.setBorder(new Contour(TRAIT, 1f, new Insets(2, 8, 2, 2)));
        if (s.getEditor() instanceof JSpinner.DefaultEditor e) {
            e.setOpaque(false);
            e.getTextField().setFont(texte(16f));
            e.getTextField().setForeground(ENCRE);
            e.getTextField().setBackground(CARTON);
            e.getTextField().setBorder(BorderFactory.createEmptyBorder());
            e.getTextField().setHorizontalAlignment(SwingConstants.LEFT);
        }
        s.setPreferredSize(new Dimension(10, 42));
    }

    static void choix(JCheckBox c) {
        c.setUI(new BasicCheckBoxUI());
        c.setOpaque(false);
        c.setFont(texte(16f));
        c.setForeground(ENCRE);
        c.setIconTextGap(9);
        c.setFocusPainted(false);
        c.setIcon(new Pastille());
        c.setBorder(BorderFactory.createEmptyBorder(4, 0, 4, 0));
        c.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    private static final class Pastille implements Icon {
        @Override
        public void paintIcon(Component c, Graphics g0, int x, int y) {
            AbstractButton b = (AbstractButton) c;
            Graphics2D g = (Graphics2D) g0.create();
            Herbier.lisser(g);
            g.setColor(CARTON);
            g.fill(new Ellipse2D.Double(x + 1, y + 1, 18, 18));
            boolean actif = b.isSelected() || b.isFocusOwner();
            g.setColor(actif ? FEUILLAGE : TRAIT);
            g.setStroke(new BasicStroke(b.isFocusOwner() ? 2.4f : 1.4f));
            g.draw(new Ellipse2D.Double(x + 1.5, y + 1.5, 17, 17));
            if (b.isSelected()) {
                g.fill(new Ellipse2D.Double(x + 5.5, y + 5.5, 9, 9));
            }
            g.dispose();
        }

        @Override
        public int getIconWidth() {
            return 20;
        }

        @Override
        public int getIconHeight() {
            return 20;
        }
    }
}
