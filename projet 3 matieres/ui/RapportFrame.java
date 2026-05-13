package ui;

import dao.ReservationDAO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class RapportFrame extends JFrame {
    private JTable rapportTable;
    private DefaultTableModel model;
    private ReservationDAO resDAO = new ReservationDAO();

    public RapportFrame() {
        setTitle("Rapport Économique des Ventes");
        setSize(700, 450);
        setLocationRelativeTo(null);
        
        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBackground(LoginFrame.GRIS_CLAIR);
        root.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("Statistiques par Destination", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(LoginFrame.BLEU_FONCE);
        root.add(title, BorderLayout.NORTH);

        String[] cols = {"Destination", "Nombre de Réservations", "Total Revenus (DH)"};
        model = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        
        rapportTable = new JTable(model);
        rapportTable.setRowHeight(30);
        root.add(new JScrollPane(rapportTable), BorderLayout.CENTER);

        chargerDonnees();
        setContentPane(root);
    }

    private void chargerDonnees() {
        List<Object[]> stats = resDAO.obtenirRapportEconomique();
        for (Object[] ligne : stats) {
            model.addRow(ligne);
        }
    }
}