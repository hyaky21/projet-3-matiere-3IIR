package ui;

import dao.ReservationDAO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class GestionReservationsFrame extends JFrame {
    private JTable table;
    private DefaultTableModel model;
    private ReservationDAO resDAO = new ReservationDAO();

    public GestionReservationsFrame() {
        setTitle("Espace Agence - Gestion des Réservations");
        setSize(950, 550); 
        setLocationRelativeTo(null);
        // Utilisation de DISPOSE pour ne pas fermer toute l'application
        setDefaultCloseOperation(DISPOSE_ON_CLOSE); 

        initUI();
    }

    private void initUI() {
        // Layout principal avec espacement
        JPanel root = new JPanel(new BorderLayout(15, 15));
        root.setBackground(LoginFrame.GRIS_CLAIR);
        root.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // --- TITRE (NORTH) ---
        JLabel title = new JLabel("Tableau de bord des Réservations Clients", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(LoginFrame.BLEU_FONCE);
        root.add(title, BorderLayout.NORTH);

        // --- TABLEAU (CENTER) ---
        String[] columns = {"ID Res", "Client", "Voyage", "Date Achat", "Statut"};
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Désactiver l'édition directe dans les cellules
            }
        };

        table = new JTable(model);
        table.setRowHeight(35); 
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scrollPane = new JScrollPane(table);
        root.add(scrollPane, BorderLayout.CENTER);

        // --- PANNEAU DE BOUTONS (SOUTH) ---
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        btnPanel.setOpaque(false);

        // Initialisation des boutons via la méthode utilitaire de LoginFrame
        JButton btnValider = LoginFrame.makeButton("✅ Valider Paiement");
        JButton btnRefuser = LoginFrame.makeButton("❌ Annuler / Refuser");
        JButton btnActualiser = LoginFrame.makeButton("🔄 Actualiser");
        JButton btnFermer = LoginFrame.makeButton("Fermer");

        // Style spécifique pour le bouton valider (Vert)
        btnValider.setBackground(new Color(46, 204, 113));
        btnValider.setForeground(Color.WHITE);

        // --- ACTIONS DES BOUTONS ---

        // Actualiser les données depuis la base
        btnActualiser.addActionListener(e -> chargerDonnees());

        // Fermer uniquement cette fenêtre
        btnFermer.addActionListener(e -> dispose());

        // Action : Valider le paiement (Passer au statut 'Payé')
        btnValider.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                int idRes = (int) table.getValueAt(row, 0);
                String statut = (String) table.getValueAt(row, 4);

                if (statut.equalsIgnoreCase("Payé")) {
                    JOptionPane.showMessageDialog(this, "Cette réservation est déjà enregistrée comme payée.");
                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(this, 
                    "Confirmer le paiement pour la réservation #" + idRes + " ?", 
                    "Validation", JOptionPane.YES_NO_OPTION);
                
                if (confirm == JOptionPane.YES_OPTION) {
                    if (resDAO.modifierStatut(idRes, "Payé")) {
                        JOptionPane.showMessageDialog(this, "Statut mis à jour ! Le rapport éco est actualisé.");
                        chargerDonnees();
                    } else {
                        JOptionPane.showMessageDialog(this, "Erreur lors de la mise à jour en base de données.");
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Veuillez sélectionner une réservation dans le tableau.");
            }
        });

        // Action : Refuser ou Annuler
        btnRefuser.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                int idRes = (int) table.getValueAt(row, 0);
                int confirm = JOptionPane.showConfirmDialog(this, 
                    "Voulez-vous vraiment annuler la réservation #" + idRes + " ?", 
                    "Annulation", JOptionPane.YES_NO_OPTION);
                
                if (confirm == JOptionPane.YES_OPTION) {
                    if (resDAO.modifierStatut(idRes, "Annulée")) {
                        chargerDonnees();
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Sélectionnez une réservation à annuler.");
            }
        });

        // --- ASSEMBLAGE DES BOUTONS (Crucial pour l'affichage) ---
        btnPanel.add(btnActualiser);
        btnPanel.add(btnValider);
        btnPanel.add(btnRefuser);
        btnPanel.add(btnFermer);

        // Ajout du panneau au bas de la fenêtre
        root.add(btnPanel, BorderLayout.SOUTH);

        setContentPane(root);
        chargerDonnees();
    }

    /**
     * Charge les données depuis la vue SQL via le DAO
     */
    private void chargerDonnees() {
        model.setRowCount(0);
        // Utilise la méthode du DAO qui appelle "SELECT * FROM Vue_Liste_Reservations"
        List<Object[]> reservations = resDAO.obtenirToutesLesReservationsPourAgence();
        for (Object[] row : reservations) {
            model.addRow(row);
        }
    }
}