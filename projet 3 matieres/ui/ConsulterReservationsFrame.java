package ui;

import dao.ReservationDAO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ConsulterReservationsFrame extends JFrame {
    
    private JTable table;
    private DefaultTableModel model;
    private ReservationDAO resDAO = new ReservationDAO();

    public ConsulterReservationsFrame() {
        // Configuration de base de la fenêtre
        setTitle("Agence - Gestion et Consultation des Réservations");
        setSize(900, 500);
        setLocationRelativeTo(null); // Centrer l'écran
        
        initUI();
    }

    private void initUI() {
        // Panneau principal avec des marges
        JPanel root = new JPanel(new BorderLayout(15, 15));
        root.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        root.setBackground(new Color(240, 240, 240));

        // --- TITRE ---
        JLabel title = new JLabel("Tableau de bord des Réservations Clients", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(new Color(44, 62, 80)); // Bleu foncé professionnel
        root.add(title, BorderLayout.NORTH);

        // --- TABLEAU (JTable) ---
        // Les noms des colonnes correspondent à ta Vue SQL
        String[] colonnes = {"ID Résa", "Nom du Client", "Pack Voyage", "Date Réservation", "Statut Actuel"};
        
        // On rend le tableau non-modifiable par l'utilisateur directement
        model = new DefaultTableModel(colonnes, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };

        table = new JTable(model);
        table.setRowHeight(30); // Lignes plus larges pour le confort
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        
        JScrollPane scrollPane = new JScrollPane(table);
        root.add(scrollPane, BorderLayout.CENTER);

        // --- BAS DE PAGE (Boutons) ---
        JPanel southPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        southPanel.setOpaque(false);

        JButton btnActualiser = new JButton("🔄 Actualiser les données");
        btnActualiser.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnActualiser.setPreferredSize(new Dimension(200, 40));
        btnActualiser.addActionListener(e -> chargerDonnees());

        JButton btnFermer = new JButton("Fermer");
        btnFermer.setPreferredSize(new Dimension(100, 40));
        btnFermer.addActionListener(e -> dispose());

        southPanel.add(btnActualiser);
        southPanel.add(btnFermer);
        root.add(southPanel, BorderLayout.SOUTH);

        add(root);
        
        // Charger les données dès l'ouverture
        chargerDonnees();
    }

    /**
     * Cette méthode appelle le DAO pour récupérer les données de Microsoft SQL Server
     * et remplit le tableau dynamiquement.
     */
    private void chargerDonnees() {
        // 1. On vide le tableau actuel
        model.setRowCount(0);

        // 2. On appelle la méthode du DAO qui utilise la VUE SQL
        List<Object[]> reservations = resDAO.obtenirToutesLesReservationsPourAgence();

        // 3. On ajoute chaque ligne dans le modèle du tableau
        if (reservations.isEmpty()) {
            System.out.println("Aucune réservation trouvée dans SQL Server.");
        } else {
            for (Object[] row : reservations) {
                model.addRow(row);
            }
        }
    }
}