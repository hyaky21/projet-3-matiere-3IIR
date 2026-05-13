package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import model.*;
import dao.ReservationDAO;

public class MesReservationsFrame extends JFrame {
    private Utilisateur utilisateur;
    private JTable table;
    private DefaultTableModel model;
    private ReservationDAO resDAO = new ReservationDAO();

    public MesReservationsFrame(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
        setTitle("Mes Réservations - Historique");
        setSize(700, 400);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] cols = {"ID Res", "Pack ID", "Statut"};
        model = new DefaultTableModel(cols, 0);
        table = new JTable(model);
        root.add(new JScrollPane(table), BorderLayout.CENTER);

        JButton btnAnnuler = new JButton("Demander l'annulation de la réservation");
        btnAnnuler.setBackground(new Color(231, 76, 60)); // Rouge
        btnAnnuler.setForeground(Color.WHITE);

        btnAnnuler.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                int idRes = (int) table.getValueAt(row, 0);
                String statutActuel = (String) table.getValueAt(row, 2);

                if (statutActuel.equals("Demande Annulation")) {
                    JOptionPane.showMessageDialog(this, "Une demande est déjà en cours pour ce voyage.");
                    return;
                }

                if (resDAO.demanderAnnulation(idRes)) {
                    JOptionPane.showMessageDialog(this, "Demande envoyée à l'agence !");
                    chargerDonnees();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Veuillez sélectionner une réservation.");
            }
        });

        root.add(btnAnnuler, BorderLayout.SOUTH);
        add(root);
        chargerDonnees();
    }

    private void chargerDonnees() {
        model.setRowCount(0);
        List<Reservation> liste = resDAO.getParUtilisateur(utilisateur.getId());
        for (Reservation r : liste) {
            model.addRow(new Object[]{r.getId(), r.getPackId(), r.getStatut()});
        }
    }
}