package model;

import java.util.Locale;

// Écriture des prix : toujours deux décimales et une virgule, quel que soit le poste
public final class Prix {

    private Prix() {
    }

    public static String format(double montant) {
        return String.format(Locale.FRANCE, "%.2f €", montant);
    }
}
