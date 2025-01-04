public abstract class Observable {

    //la liste d'observateurs
    private ArrayList<Observer> m_observers;

    /**
     * Constructor
     */
    public Observable() {
        m_observers = new ArrayList<>();
    }

    /**
     * Ajoute un observateur à la liste
     *
     * @param o l'observateur a ajouter
     */
    public void abonne(Observer o) {
        m_observers.add(o);
    }

    /**
     * Notifie les observateurs que le panier a change
     *
     * @param p le panier qui vient d'etre change
     */
    protected final void notifie(Panier p) {
        for (Observer o : m_observers) {
            o.miseAJour(p);
        }
    }
}
