package ui;

import dao.PackVoyageDAO;
import model.PackVoyage; // Import du modèle
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List; // Import pour la liste

public class SupprimerPackFrame extends JFrame {
    private JTable table;
    private DefaultTableModel model;
    private PackVoyageDAO packDAO = new PackVoyageDAO();

    public SupprimerPackFrame() {
        setTitle("Agence - Supprimer un Pack");
        setSize(500, 400);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Tableau simplifié
        String[] cols = {"ID", "Titre", "Destination"};
        model = new DefaultTableModel(cols, 0);
        table = new JTable(model);
        root.add(new JScrollPane(table), BorderLayout.CENTER);

        JButton btnSupprimer = new JButton("Supprimer définitivement");
        btnSupprimer.setBackground(new Color(231, 76, 60)); // Rouge
        btnSupprimer.setForeground(Color.WHITE);

        btnSupprimer.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                int id = (int) table.getValueAt(row, 0);
                int confirm = JOptionPane.showConfirmDialog(this, "Voulez-vous supprimer ce pack ?");
                if (confirm == JOptionPane.YES_OPTION) {
                    if (packDAO.supprimer(id)) {
                        JOptionPane.showMessageDialog(this, "Pack supprimé !");
                        chargerDonnees(); // On rafraîchit la liste au lieu de fermer, c'est plus pratique
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Sélectionnez un pack dans la liste !");
            }
        });

        root.add(btnSupprimer, BorderLayout.SOUTH);
        add(root);
        
        // --- ÉTAPE CRUCIALE : Charger les données au démarrage ---
        chargerDonnees(); 
    }

    private void chargerDonnees() {
        // 1. On vide le tableau actuel
        model.setRowCount(0);
        
        // 2. On récupère la liste des packs depuis le DAO
        List<PackVoyage> liste = packDAO.getTousLesPacks();
        
        // 3. On remplit le tableau ligne par ligne
        for (PackVoyage p : liste) {
            model.addRow(new Object[]{
                p.getId(), 
                p.getTitre(), 
                p.getDestination()
            });
        }
    }
}