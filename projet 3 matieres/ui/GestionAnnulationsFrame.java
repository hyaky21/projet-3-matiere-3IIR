package ui;

import dao.ReservationDAO;
import model.Reservation;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class GestionAnnulationsFrame extends JFrame {
    private JTable table;
    private DefaultTableModel model;
    private ReservationDAO resDAO = new ReservationDAO();

    public GestionAnnulationsFrame() {
        setTitle("Agence - Gestion des Annulations");
        setSize(600, 400);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] cols = {"ID Res", "Client ID", "Statut"};
        model = new DefaultTableModel(cols, 0);
        table = new JTable(model);
        root.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel south = new JPanel();
        JButton btnAccepter = new JButton("Accepter l'annulation");
        btnAccepter.setBackground(new Color(46, 204, 113));
        btnAccepter.setForeground(Color.WHITE);

        btnAccepter.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                int idRes = (int) table.getValueAt(row, 0);
                resDAO.traiterDemandeAnnulation(idRes, true);
                JOptionPane.showMessageDialog(this, "Annulation acceptée !");
                chargerDonnees();
            }
        });

        south.add(btnAccepter);
        root.add(south, BorderLayout.SOUTH);
        add(root);
        chargerDonnees();
    }

    private void chargerDonnees() {
        model.setRowCount(0);
        // On récupère toutes les réserves (ou filtre sur 'Demande Annulation' dans SQL)
        List<Reservation> liste = resDAO.getToutesLesReservations();
        for (Reservation r : liste) {
            if ("Demande Annulation".equals(r.getStatut())) {
                model.addRow(new Object[]{r.getId(), r.getUtilisateurId(), r.getStatut()});
            }
        }
    }
}