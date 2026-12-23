package Vues;

import Controller.Controller;
import javax.swing.JButton;
import javax.swing.JLabel;
import model.Bouquet;
import model.FleurAbstraite;
import model.Panier;
import model.Prix;

public class VuePersonnalisationBouquetClient extends javax.swing.JFrame implements Observer{

    private Controller m_controller;
    private VueAccueilClient vue;
    private final DessinBouquet dessin = new DessinBouquet();
    private final JButton AjouterFleurBtn = new JButton();
    private final JButton RetirerFleurBtn = new JButton();
    private final JLabel PrixLabel = new JLabel();
    private boolean remplissage = true; // les listes se remplissent : ne pas toucher au bouquet

    /**
     * Creates new form VuePersonnalisationBouquetClient
     */
    public VuePersonnalisationBouquetClient(VueAccueilClient v,Controller c) {
        initComponents();
        nommerComposants();
        this.vue = v;
        this.m_controller = c;
        remplirListes();
        habiller();
        this.m_controller.abonne(dessin);
        this.m_controller.abonne(this);
        dessin.montrer(m_controller.getBouquetEnCours());
        bouquetModifie(m_controller.getBouquetEnCours());
    }

    // Noms des composants, utilisés par les tests d'interface pour les retrouver
    private void nommerComposants(){
        FleursComboBox.setName("FleursComboBox");
        PapierComboBox.setName("PapierComboBox");
        VaseComboBox.setName("VaseComboBox");
        DescriptionTextArea.setName("DescriptionTextArea");
        ValiderBtn.setName("ValiderBtn");
        AjouterFleurBtn.setName("AjouterFleurBtn");
        RetirerFleurBtn.setName("RetirerFleurBtn");
        dessin.setName("DessinBouquet");
    }

    private void remplirListes(){
        for(FleurAbstraite f : Herbier.especes()){
            FleursComboBox.addItem(f);
        }
        PapierComboBox.addItem("Papier kraft");
        PapierComboBox.addItem("Papier rose");
        PapierComboBox.addItem("Papier A4");
        VaseComboBox.addItem("Vase en verre");
        VaseComboBox.addItem("Vase jetable");

        // Reprendre le bouquet laissé en cours, ou partir du premier papier et du premier vase
        Bouquet enCours = m_controller.getBouquetEnCours();
        if(enCours.getPapier() != null){
            PapierComboBox.setSelectedItem(enCours.getPapier());
        }
        if(enCours.getVase() != null){
            VaseComboBox.setSelectedItem(enCours.getVase());
        }
        remplissage = false;
        m_controller.choisirPapier((String) PapierComboBox.getSelectedItem());
        m_controller.choisirVase((String) VaseComboBox.getSelectedItem());
    }

    private void habiller(){
        Theme.titre(jLabel1, "Votre bouquet");
        Theme.liste(FleursComboBox);
        Theme.liste(PapierComboBox);
        Theme.liste(VaseComboBox);
        Theme.recapitulatif(DescriptionTextArea, ScrollPaneDesc);
        Theme.total(PrixLabel);
        Theme.bouton(AjouterFleurBtn, "Ajouter la tige");
        Theme.bouton(RetirerFleurBtn, "Retirer");
        RetirerFleurBtn.setToolTipText("Retire la dernière tige ajoutée");
        Theme.boutonPrincipal(ValiderBtn, "Mettre au panier");
        Theme.bouton(BtnAccueil, "Retour à l'accueil");

        AjouterFleurBtn.addActionListener(e -> m_controller.ajouterFleur((FleurAbstraite) FleursComboBox.getSelectedItem()));
        RetirerFleurBtn.addActionListener(e -> m_controller.retirerDerniereFleur());

        Theme.Colonne commandes = new Theme.Colonne()
                .ajouter(jLabel1, 0)
                .ajouter(Theme.legende("Fleur", FleursComboBox), 20)
                .ajouter(Theme.rangee(10, new double[]{1, 0}, AjouterFleurBtn, RetirerFleurBtn), 10)
                .ajouter(Theme.rangee(10, new double[]{1, 1},
                        Theme.legende("Papier", PapierComboBox), Theme.legende("Vase", VaseComboBox)), 18)
                .etirer(ScrollPaneDesc, 20)
                .ajouter(PrixLabel, 12)
                .ajouter(ValiderBtn, 12)
                .ajouter(BtnAccueil, 10);
        Theme.composer(this, "Composer un bouquet", commandes, 330, dessin);
        getRootPane().setDefaultButton(AjouterFleurBtn);
    }

    @Override
    public void bouquetModifie(Bouquet b) {
        DescriptionTextArea.setText(b.estVide() ? "Aucune fleur pour l'instant." : b.getComposition().strip());
        DescriptionTextArea.setCaretPosition(0);
        PrixLabel.setText("Prix : " + Prix.format(b.calculerPrixTotal()));
        ValiderBtn.setEnabled(!b.estVide());
        RetirerFleurBtn.setEnabled(!b.estVide());
    }

    @Override
    public void miseAJour(Panier p) {
        DescriptionTextArea.setText("Dans votre panier :\n\n" + p.getDescription());
        DescriptionTextArea.setCaretPosition(0);
        PrixLabel.setText("Total du panier : " + Prix.format(p.calculerPrixTotal()));
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PanelPersonnalisation = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        FleursComboBox = new javax.swing.JComboBox<>();
        PapierComboBox = new javax.swing.JComboBox<>();
        VaseComboBox = new javax.swing.JComboBox<>();
        ScrollPaneDesc = new javax.swing.JScrollPane();
        DescriptionTextArea = new javax.swing.JTextArea();
        ValiderBtn = new javax.swing.JButton();
        BtnAccueil = new javax.swing.JButton();
        LabelAccueil = new javax.swing.JLabel();
        Pot1 = new javax.swing.JLabel();
        Pot2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        PanelPersonnalisation.setBackground(new java.awt.Color(226, 240, 203));
        PanelPersonnalisation.setPreferredSize(new java.awt.Dimension(700, 500));

        jLabel1.setFont(new java.awt.Font("Liberation Sans", 3, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Personnalisez votre bouquet");

        FleursComboBox.setBackground(new java.awt.Color(255, 245, 215));
        FleursComboBox.setForeground(new java.awt.Color(0, 0, 0));
        FleursComboBox.setPreferredSize(new java.awt.Dimension(165, 35));
        FleursComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                FleursComboBoxActionPerformed(evt);
            }
        });

        PapierComboBox.setBackground(new java.awt.Color(255, 245, 215));
        PapierComboBox.setForeground(new java.awt.Color(0, 0, 0));
        PapierComboBox.setPreferredSize(new java.awt.Dimension(165, 35));
        PapierComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PapierComboBoxActionPerformed(evt);
            }
        });

        VaseComboBox.setBackground(new java.awt.Color(255, 245, 215));
        VaseComboBox.setForeground(new java.awt.Color(0, 0, 0));
        VaseComboBox.setPreferredSize(new java.awt.Dimension(165, 35));
        VaseComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                VaseComboBoxActionPerformed(evt);
            }
        });

        DescriptionTextArea.setBackground(new java.awt.Color(255, 255, 255));
        DescriptionTextArea.setColumns(20);
        DescriptionTextArea.setRows(5);
        ScrollPaneDesc.setViewportView(DescriptionTextArea);

        ValiderBtn.setBackground(new java.awt.Color(255, 245, 215));
        ValiderBtn.setFont(new java.awt.Font("Liberation Sans", 1, 15)); // NOI18N
        ValiderBtn.setForeground(new java.awt.Color(0, 0, 0));
        ValiderBtn.setText("Validez et ajouter au panier");
        ValiderBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ValiderBtnActionPerformed(evt);
            }
        });

        BtnAccueil.setBackground(new java.awt.Color(226, 240, 203));
        BtnAccueil.setForeground(new java.awt.Color(0, 0, 0));
        BtnAccueil.setText("Accueil");
        BtnAccueil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAccueilActionPerformed(evt);
            }
        });

        LabelAccueil.setPreferredSize(new java.awt.Dimension(24, 24));

        Pot1.setPreferredSize(new java.awt.Dimension(80, 80));

        Pot2.setPreferredSize(new java.awt.Dimension(80, 80));

        javax.swing.GroupLayout PanelPersonnalisationLayout = new javax.swing.GroupLayout(PanelPersonnalisation);
        PanelPersonnalisation.setLayout(PanelPersonnalisationLayout);
        PanelPersonnalisationLayout.setHorizontalGroup(
            PanelPersonnalisationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelPersonnalisationLayout.createSequentialGroup()
                .addContainerGap(62, Short.MAX_VALUE)
                .addGroup(PanelPersonnalisationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelPersonnalisationLayout.createSequentialGroup()
                        .addGroup(PanelPersonnalisationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(PanelPersonnalisationLayout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addGap(70, 70, 70))
                            .addComponent(LabelAccueil, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(BtnAccueil)
                        .addGap(37, 37, 37))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelPersonnalisationLayout.createSequentialGroup()
                        .addComponent(FleursComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(36, 36, 36)
                        .addComponent(PapierComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(49, 49, 49)
                        .addComponent(VaseComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(58, 58, 58))))
            .addGroup(PanelPersonnalisationLayout.createSequentialGroup()
                .addGap(75, 75, 75)
                .addComponent(ScrollPaneDesc, javax.swing.GroupLayout.PREFERRED_SIZE, 550, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(PanelPersonnalisationLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Pot2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(170, 170, 170)
                .addComponent(ValiderBtn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(Pot1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        PanelPersonnalisationLayout.setVerticalGroup(
            PanelPersonnalisationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelPersonnalisationLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addGroup(PanelPersonnalisationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BtnAccueil)
                    .addComponent(LabelAccueil, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(PanelPersonnalisationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PapierComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(VaseComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(FleursComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(ScrollPaneDesc, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(PanelPersonnalisationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelPersonnalisationLayout.createSequentialGroup()
                        .addComponent(ValiderBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(91, 91, 91))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelPersonnalisationLayout.createSequentialGroup()
                        .addGroup(PanelPersonnalisationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(Pot2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Pot1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(23, 23, 23))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PanelPersonnalisation, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PanelPersonnalisation, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void FleursComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FleursComboBoxActionPerformed
        // La liste choisit l'espèce ; c'est « Ajouter la tige » qui la met dans le bouquet
    }//GEN-LAST:event_FleursComboBoxActionPerformed

    private void PapierComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PapierComboBoxActionPerformed
        if(!remplissage && PapierComboBox.getSelectedIndex() != -1){
            m_controller.choisirPapier((String) PapierComboBox.getSelectedItem());
        }
    }//GEN-LAST:event_PapierComboBoxActionPerformed

    private void VaseComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VaseComboBoxActionPerformed
        if(!remplissage && VaseComboBox.getSelectedIndex() != -1){
            m_controller.choisirVase((String) VaseComboBox.getSelectedItem());
        }
    }//GEN-LAST:event_VaseComboBoxActionPerformed

    private void ValiderBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ValiderBtnActionPerformed
        m_controller.validerBouquet();
    }//GEN-LAST:event_ValiderBtnActionPerformed

    private void BtnAccueilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAccueilActionPerformed
        m_controller.desabonne(dessin);
        m_controller.desabonne(this);
        this.vue.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_BtnAccueilActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnAccueil;
    private javax.swing.JTextArea DescriptionTextArea;
    private javax.swing.JComboBox<FleurAbstraite> FleursComboBox;
    private javax.swing.JLabel LabelAccueil;
    private javax.swing.JPanel PanelPersonnalisation;
    private javax.swing.JComboBox<String> PapierComboBox;
    private javax.swing.JLabel Pot1;
    private javax.swing.JLabel Pot2;
    private javax.swing.JScrollPane ScrollPaneDesc;
    private javax.swing.JButton ValiderBtn;
    private javax.swing.JComboBox<String> VaseComboBox;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
