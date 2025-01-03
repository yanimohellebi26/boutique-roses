package model;

// Classe Client qui hérite de Utilisateur
public class Client extends Utilisateur {
    private String preferences; // Les préférences du client
    private Panier p;

    // Constructeur par défaut
    public Client() {
        super();
    }

    // Constructeur avec paramètres
    public Client(int id, String nom, String prenom, String email, String motDePasse, String adresse, String preferences) {
        super(id, nom, prenom, email, motDePasse, adresse);
        this.preferences = preferences;
        this.p = new Panier();
    }

    // Getter et Setter pour les préférences
    public String getPreferences() {
        return preferences;
    }

    public void setPreferences(String preferences) {
        this.preferences = preferences;
    }

    // Affichage des détails du client
    @Override
    public String toString() {
        return super.toString() + ", preferences='" + preferences + '\'';
    }
}

