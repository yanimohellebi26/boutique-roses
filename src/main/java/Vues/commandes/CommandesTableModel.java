package Vues.commandes;

import model.Commande;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class CommandesTableModel extends AbstractTableModel {
    private final List<Commande> commandes;
    private final String[] columnNames = {"ID", "Client", "Adresse", "Date", "Statut", "Prix Total"};

    public CommandesTableModel(List<Commande> commandes) {
        this.commandes = commandes;
    }

    @Override
    public int getRowCount() {
        return commandes.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Commande commande = commandes.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return commande.getId();
            case 1:
                return commande.getClientNom();
            case 2:
                return commande.getClientAdresse();
            case 3:
                return commande.getDateCommande();
            case 4:
                return commande.getStatut();
            case 5:
                return commande.calculerPrixTotal();
            default:
                return null;
        }
    }
}
