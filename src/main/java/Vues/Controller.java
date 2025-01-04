public class Controller extends Observable {

    private final Panier m_panier;

    /**
     * Constructeur
     *
     * @param p le panier que ce controleur modifiera
     */
    public Controller(Panier p) {
        m_panier = p;
    }

    /**
     * Ajoute un fruit par defaut au panier
     */
    public void ajouter() {
        try {
            m_panier.ajoute();
            this.notifie(m_panier);
        } catch (PanierPleinException ex) {
            System.out.println(ex);
        }
    }

    /**
     * Enleve du panier le dernier fruit ajoute
     */
    public void enlever() {
        try {
            m_panier.retrait();
            this.notifie(m_panier);
        } catch (PanierVideException ex) {
            System.out.println(ex);
        }
    }

    /**
     * Ajoute le fruit donne au panier
     *
     * @param f le fruit a ajouter
     */
    public void ajouter(Fruit f) {
        try {
            m_panier.ajoute(f);
            this.notifie(m_panier);
        } catch (PanierPleinException ex) {
            System.out.println(ex);
        }
    }
}
