/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Vues;

import dao.UtilisateurDAO;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import model.Lys;
import model.Client;
import model.Fleuriste;
import model.Utilisateur;
import services.GestionUtilisateurs;

public class VueCreationDeCompte extends javax.swing.JFrame {
    
    private final String url;
    private final JTextArea MessageLabel = Theme.message();
    private final ButtonGroup roles = new ButtonGroup();

    /**
     * Creates new form VueCreationDeCompte
     */
    public VueCreationDeCompte() {
        this("jdbc:sqlite:utilisateurs.db");
    }

    /** Même écran sur une autre base : les tests en utilisent une temporaire. */
    public VueCreationDeCompte(String url) {
        this.url = url;
        initComponents();
        nommer();
        habiller();
    }

    // Noms par lesquels les tests retrouvent les composants
    private void nommer(){
        ClientCheckBox.setName("ClientCheckBox");
        FleuristeCheckBox.setName("FleuristeCheckBox");
        PrenomTextField.setName("PrenomTextField");
        NomTextField.setName("NomTextField");
        EmailTextField.setName("EmailTextField");
        MDPField.setName("MDPField");
        NumRueField.setName("NumRueField");
        RueField.setName("RueField");
        CPField.setName("CPField");
        CreerCompteBtn.setName("CreerCompteBtn");
        MessageLabel.setName("MessageLabel");
    }

    private void habiller(){
        Theme.titre(jLabel1, "Créez votre compte");
        for(JTextField champ : champs()){
            Theme.champ(champ);
        }
        Theme.choix(ClientCheckBox);
        Theme.choix(FleuristeCheckBox);
        roles.add(ClientCheckBox);
        roles.add(FleuristeCheckBox);
        Theme.boutonPrincipal(CreerCompteBtn, "Créer le compte");
        Theme.bouton(AnnulerBtn, "Effacer");
        Theme.etiquette(jLabel4);
        Theme.bouton(ConnecterBtn, "Se connecter");
        double[] moities = {1, 1};

        Theme.Colonne commandes = new Theme.Colonne()
                .ajouter(jLabel1, 0)
                .ajouter(Theme.rangee(12, moities, ClientCheckBox, FleuristeCheckBox), 16)
                .ajouter(Theme.rangee(12, moities,
                        Theme.legende("Prénom", PrenomTextField), Theme.legende("Nom", NomTextField)), 14)
                .ajouter(Theme.legende("E-mail", EmailTextField), 12)
                .ajouter(Theme.legende("Mot de passe", MDPField), 12)
                .ajouter(Theme.rangee(12, new double[]{1, 3, 1.5}, Theme.legende("N°", NumRueField),
                        Theme.legende("Rue", RueField), Theme.legende("Code postal", CPField)), 12)
                .ajouter(MessageLabel, 12)
                .ajouter(Theme.rangee(10, new double[]{1, 0}, CreerCompteBtn, AnnulerBtn), 4)
                .ressort()
                .ajouter(Theme.rangee(10, new double[]{1, 0}, jLabel4, ConnecterBtn), 0);
        Theme.composer(this, "Créer un compte", commandes, 440, new PlancheHerbier(List.of(new Lys()), 1));
        getRootPane().setDefaultButton(CreerCompteBtn);
    }

    private JTextField[] champs(){
        return new JTextField[]{EmailTextField, MDPField, NomTextField, PrenomTextField, NumRueField, RueField, CPField};
    }

    String getEmail(){
        return EmailTextField.getText();   
    }
    
    String getNom(){
        return NomTextField.getText();
    }
    
    String getPrenom(){
        return PrenomTextField.getText();
    }
    
    String getAdresse(){
        String adresse = NumRueField.getText() + " " + RueField.getText() + " " + CPField.getText();
        return adresse;
    }
    
    String getMDP(){
        return new String(MDPField.getPassword());
    }
    
    // Méthode pour tester si l'utilisateur a entrer son Email
    boolean EmailValide(){
        String email = EmailTextField.getText();
        String Emailvalide = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        return !email.trim().isEmpty() && email.matches(Emailvalide);
    }
    
    // Méthode pour tester si l'utilisateur a entrer son Nom
    boolean NomValide(){
        String nom = NomTextField.getText();
        return !nom.trim().isEmpty();
    }
    
    // Méthode pour tester si l'utilisateur a entrer son Prénom
    boolean PrenomValide(){
        String prenom = PrenomTextField.getText();
        return !prenom.trim().isEmpty();
    }
    
    // Méthode pour tester si l'utilisateur a entrer son Mot de passe
    boolean MDPValide(){
        String mdp = new String(MDPField.getPassword()).trim();
        return !mdp.isEmpty() && !mdp.equals("motdepasse");
    }
    
    boolean AdresseValide(){
        String adresse = this.getAdresse();
        String adresseValide = "^\\d+\\s[a-zA-ZÀ-ÿ\\s]+\\s\\d{5}$";
        return adresse.matches(adresseValide);
    }
    
    boolean CheckFleuriste(){
        return FleuristeCheckBox.isSelected();
    }
    
    boolean CheckClient(){
        return ClientCheckBox.isSelected();
    }
    
    void resetAll(){
        for(JTextField champ : champs()){
            champ.setText("");
        }
        roles.clearSelection();
        MessageLabel.setText("");
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PanelCreationDeCompte = new javax.swing.JPanel();
        EmailTextField = new javax.swing.JTextField();
        NomTextField = new javax.swing.JTextField();
        PrenomTextField = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        FleuristeCheckBox = new javax.swing.JCheckBox();
        ClientCheckBox = new javax.swing.JCheckBox();
        CreerCompteBtn = new javax.swing.JButton();
        AnnulerBtn = new javax.swing.JButton();
        ConnecterBtn = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        Fleur1 = new javax.swing.JLabel();
        Fleur2 = new javax.swing.JLabel();
        Fleur3 = new javax.swing.JLabel();
        Fleur4 = new javax.swing.JLabel();
        Pots = new javax.swing.JLabel();
        MDPField = new javax.swing.JPasswordField();
        NumRueField = new javax.swing.JTextField();
        RueField = new javax.swing.JTextField();
        CPField = new javax.swing.JTextField();
        Fleur5 = new javax.swing.JLabel();
        Fleur6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        PanelCreationDeCompte.setBackground(new java.awt.Color(255, 227, 227));
        PanelCreationDeCompte.setForeground(new java.awt.Color(255, 227, 227));
        PanelCreationDeCompte.setPreferredSize(new java.awt.Dimension(700, 500));

        EmailTextField.setBackground(new java.awt.Color(255, 255, 255));
        EmailTextField.setText("E-mail");

        NomTextField.setBackground(new java.awt.Color(255, 255, 255));
        NomTextField.setText("Nom");

        PrenomTextField.setBackground(new java.awt.Color(255, 255, 255));
        PrenomTextField.setText("Prénom");
        PrenomTextField.setPreferredSize(new java.awt.Dimension(200, 30));

        jLabel1.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Créez votre compte");

        jLabel2.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText(" sur Votre E-Boutique de Fleurs");

        FleuristeCheckBox.setBackground(new java.awt.Color(255, 227, 227));
        FleuristeCheckBox.setForeground(new java.awt.Color(0, 0, 0));
        FleuristeCheckBox.setText("Je suis fleuriste");

        ClientCheckBox.setBackground(new java.awt.Color(255, 227, 227));
        ClientCheckBox.setForeground(new java.awt.Color(0, 0, 0));
        ClientCheckBox.setText("Je suis client");

        CreerCompteBtn.setBackground(new java.awt.Color(226, 240, 203));
        CreerCompteBtn.setForeground(new java.awt.Color(0, 0, 0));
        CreerCompteBtn.setText("Créer un compte");
        CreerCompteBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CreerCompteBtnActionPerformed(evt);
            }
        });

        AnnulerBtn.setBackground(new java.awt.Color(245, 245, 245));
        AnnulerBtn.setForeground(new java.awt.Color(0, 0, 0));
        AnnulerBtn.setText("Annuler");
        AnnulerBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AnnulerBtnActionPerformed(evt);
            }
        });

        ConnecterBtn.setBackground(new java.awt.Color(245, 245, 245));
        ConnecterBtn.setForeground(new java.awt.Color(0, 0, 0));
        ConnecterBtn.setText("Connectez-vous ici");
        ConnecterBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ConnecterBtnActionPerformed(evt);
            }
        });

        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Vous avez déjà un compte ? ");

        Fleur1.setMaximumSize(new java.awt.Dimension(40, 40));
        Fleur1.setMinimumSize(new java.awt.Dimension(40, 40));
        Fleur1.setPreferredSize(new java.awt.Dimension(30, 30));

        Fleur2.setPreferredSize(new java.awt.Dimension(30, 30));

        Fleur3.setPreferredSize(new java.awt.Dimension(30, 30));

        Fleur4.setPreferredSize(new java.awt.Dimension(30, 30));

        Pots.setPreferredSize(new java.awt.Dimension(150, 150));

        MDPField.setBackground(new java.awt.Color(255, 255, 255));
        MDPField.setText("motdepasse");
        MDPField.setPreferredSize(new java.awt.Dimension(200, 30));

        NumRueField.setBackground(new java.awt.Color(255, 255, 255));
        NumRueField.setText("N°rue");
        NumRueField.setPreferredSize(new java.awt.Dimension(200, 30));

        RueField.setBackground(new java.awt.Color(255, 255, 255));
        RueField.setText("Rue");
        RueField.setPreferredSize(new java.awt.Dimension(100, 30));

        CPField.setBackground(new java.awt.Color(255, 255, 255));
        CPField.setText("Code postal");
        CPField.setPreferredSize(new java.awt.Dimension(100, 30));

        Fleur5.setPreferredSize(new java.awt.Dimension(30, 30));

        Fleur6.setPreferredSize(new java.awt.Dimension(30, 30));

        javax.swing.GroupLayout PanelCreationDeCompteLayout = new javax.swing.GroupLayout(PanelCreationDeCompte);
        PanelCreationDeCompte.setLayout(PanelCreationDeCompteLayout);
        PanelCreationDeCompteLayout.setHorizontalGroup(
            PanelCreationDeCompteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelCreationDeCompteLayout.createSequentialGroup()
                .addGroup(PanelCreationDeCompteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelCreationDeCompteLayout.createSequentialGroup()
                        .addGap(0, 12, Short.MAX_VALUE)
                        .addComponent(Fleur5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(290, 290, 290)
                        .addComponent(jLabel2))
                    .addGroup(PanelCreationDeCompteLayout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addGroup(PanelCreationDeCompteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(PanelCreationDeCompteLayout.createSequentialGroup()
                                .addComponent(CreerCompteBtn)
                                .addGap(34, 34, 34)
                                .addComponent(AnnulerBtn)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelCreationDeCompteLayout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addGroup(PanelCreationDeCompteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelCreationDeCompteLayout.createSequentialGroup()
                                        .addComponent(ConnecterBtn)
                                        .addGap(49, 49, 49))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelCreationDeCompteLayout.createSequentialGroup()
                                        .addComponent(jLabel4)
                                        .addGap(31, 31, 31)))))))
                .addGap(93, 93, 93))
            .addGroup(PanelCreationDeCompteLayout.createSequentialGroup()
                .addGroup(PanelCreationDeCompteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelCreationDeCompteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(PanelCreationDeCompteLayout.createSequentialGroup()
                            .addGap(12, 12, 12)
                            .addComponent(Fleur1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelCreationDeCompteLayout.createSequentialGroup()
                            .addContainerGap()
                            .addGroup(PanelCreationDeCompteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(Fleur2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(Fleur3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(Fleur4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(Fleur6, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(PanelCreationDeCompteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelCreationDeCompteLayout.createSequentialGroup()
                        .addGroup(PanelCreationDeCompteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(PanelCreationDeCompteLayout.createSequentialGroup()
                                .addComponent(NumRueField, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(RueField, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(PanelCreationDeCompteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(PrenomTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(MDPField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel1)
                        .addGap(139, 139, 139))
                    .addGroup(PanelCreationDeCompteLayout.createSequentialGroup()
                        .addGroup(PanelCreationDeCompteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(FleuristeCheckBox)
                            .addComponent(CPField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(ClientCheckBox))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(PanelCreationDeCompteLayout.createSequentialGroup()
                        .addGroup(PanelCreationDeCompteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(EmailTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(NomTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(Pots, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18))))
        );
        PanelCreationDeCompteLayout.setVerticalGroup(
            PanelCreationDeCompteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelCreationDeCompteLayout.createSequentialGroup()
                .addGroup(PanelCreationDeCompteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelCreationDeCompteLayout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addGroup(PanelCreationDeCompteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(PanelCreationDeCompteLayout.createSequentialGroup()
                                .addComponent(EmailTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(NomTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(PanelCreationDeCompteLayout.createSequentialGroup()
                                .addComponent(Fleur1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(Fleur2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18, 18, 18)
                        .addGroup(PanelCreationDeCompteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Fleur3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(PrenomTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(PanelCreationDeCompteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(MDPField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Fleur4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(PanelCreationDeCompteLayout.createSequentialGroup()
                        .addGap(169, 169, 169)
                        .addComponent(jLabel1))
                    .addComponent(Pots, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(PanelCreationDeCompteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelCreationDeCompteLayout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addComponent(jLabel2))
                    .addGroup(PanelCreationDeCompteLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(PanelCreationDeCompteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(NumRueField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(RueField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Fleur5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 18, 18)
                .addGroup(PanelCreationDeCompteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(CPField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Fleur6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50, Short.MAX_VALUE)
                .addGroup(PanelCreationDeCompteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(FleuristeCheckBox)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(PanelCreationDeCompteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ClientCheckBox)
                    .addComponent(ConnecterBtn))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 17, Short.MAX_VALUE)
                .addGroup(PanelCreationDeCompteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(AnnulerBtn)
                    .addComponent(CreerCompteBtn))
                .addGap(59, 59, 59))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PanelCreationDeCompte, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PanelCreationDeCompte, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void CreerCompteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CreerCompteBtnActionPerformed
        // Un seul message, qui nomme tout ce qui reste à corriger
        List<String> manques = new ArrayList<>();
        if(!CheckFleuriste() && !CheckClient()){
            manques.add("votre rôle");
        }
        if(!PrenomValide()){
            manques.add("le prénom");
        }
        if(!NomValide()){
            manques.add("le nom");
        }
        if(!EmailValide()){
            manques.add("un e-mail valide");
        }
        if(!MDPValide()){
            manques.add("un mot de passe");
        }
        if(!AdresseValide()){
            manques.add("l'adresse (numéro, rue, code postal à 5 chiffres)");
        }
        if(!manques.isEmpty()){
            Theme.dire(MessageLabel, "À compléter : " + String.join(", ", manques) + ".", true);
            return;
        }

        boolean fleuriste = CheckFleuriste();
        Utilisateur nouveau = fleuriste
                ? new Fleuriste(2, this.getNom(), this.getPrenom(), this.getEmail(), this.getMDP(), this.getAdresse(), "La Belle Fleur")
                : new Client(1, this.getNom(), this.getPrenom(), this.getEmail(), this.getMDP(), this.getAdresse(), "Roses");

        try(Connection connection = DriverManager.getConnection(url)){
            UtilisateurDAO utilisateurDAO = new UtilisateurDAO(connection);
            // La base n'est pas versionnée : créer la table au premier lancement
            utilisateurDAO.creerTableUtilisateurs();
            new GestionUtilisateurs(utilisateurDAO).ajouterUtilisateur(nouveau);
        }catch (SQLException ex) {
            // Sans compte enregistré, on reste sur cet écran, saisie conservée
            System.err.println("Inscription impossible : " + ex.getMessage());
            Theme.dire(MessageLabel, UtilisateurDAO.estEmailDejaPris(ex)
                    ? "Un compte existe déjà avec cet e-mail. Connectez-vous ou utilisez un autre e-mail."
                    : "La base des comptes est inaccessible. Fermez l'application et relancez-la.", true);
            return;
        }

        this.setVisible(false);
        JFrame vue = fleuriste ? new VueDetailsBoutiqueFleuriste() : new VueAccueilClient();
        vue.setVisible(true);
    }//GEN-LAST:event_CreerCompteBtnActionPerformed

    private void AnnulerBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AnnulerBtnActionPerformed
        resetAll();
    }//GEN-LAST:event_AnnulerBtnActionPerformed

    private void ConnecterBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ConnecterBtnActionPerformed
        resetAll();
        this.setVisible(false);
        VueConnexion vue = new VueConnexion();
        vue.setVisible(true);
    }//GEN-LAST:event_ConnecterBtnActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AnnulerBtn;
    private javax.swing.JTextField CPField;
    private javax.swing.JCheckBox ClientCheckBox;
    private javax.swing.JButton ConnecterBtn;
    private javax.swing.JButton CreerCompteBtn;
    private javax.swing.JTextField EmailTextField;
    private javax.swing.JLabel Fleur1;
    private javax.swing.JLabel Fleur2;
    private javax.swing.JLabel Fleur3;
    private javax.swing.JLabel Fleur4;
    private javax.swing.JLabel Fleur5;
    private javax.swing.JLabel Fleur6;
    private javax.swing.JCheckBox FleuristeCheckBox;
    private javax.swing.JPasswordField MDPField;
    private javax.swing.JTextField NomTextField;
    private javax.swing.JTextField NumRueField;
    private javax.swing.JPanel PanelCreationDeCompte;
    private javax.swing.JLabel Pots;
    private javax.swing.JTextField PrenomTextField;
    private javax.swing.JTextField RueField;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    // End of variables declaration//GEN-END:variables
}
