package ui;

import dao.UtilisateurDAO;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Utilisateur;

public class AdminFrame extends JFrame {

    private Utilisateur admin;
    private JTable userTable;
    private DefaultTableModel tableModel;
    private UtilisateurDAO userDAO = new UtilisateurDAO();

    public AdminFrame(Utilisateur u) {
        this.admin = u;
        setTitle("Panel Admin — " + u.getNom());
        setSize(1000, 600); 
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        initUI();
    }

    private void initUI() {
        JPanel root = new JPanel(new BorderLayout(15, 15));
        root.setBackground(LoginFrame.GRIS_CLAIR);
        root.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // --- NORD : HEADER (TITRE + LOGOUT) ---
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);

        JLabel title = new JLabel("Administration des Comptes", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(LoginFrame.BLEU_FONCE);

        // Bouton Logout placé à droite
        JButton btnLogout = LoginFrame.makeButton("🚪 Déconnexion");
        btnLogout.setBackground(new Color(220, 53, 69)); // Couleur rouge pour le distinguer
        btnLogout.setForeground(Color.WHITE);
        
        btnLogout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Voulez-vous vraiment vous déconnecter ?", 
                "Déconnexion", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                dispose();
                new LoginFrame().setVisible(true);
            }
        });

        headerPanel.add(title, BorderLayout.CENTER);
        headerPanel.add(btnLogout, BorderLayout.EAST);
        
        root.add(headerPanel, BorderLayout.NORTH);

        // --- CENTRE : TABLEAU ---
        String[] columns = {"ID", "Nom", "Email", "Rôle"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };
        
        userTable = new JTable(tableModel);
        userTable.setRowHeight(35); // Légèrement plus haut pour la lisibilité
        userTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        userTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        root.add(new JScrollPane(userTable), BorderLayout.CENTER);

        // --- SUD : ZONE DE BOUTONS DE GESTION ---
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        btnPanel.setOpaque(false);

        JButton btnActualiser = LoginFrame.makeButton("🔄 Actualiser");
        JButton btnConfig = LoginFrame.makeButton("⚙ Config Système");
        JButton btnRapport = LoginFrame.makeButton("📊 Rapport Éco");
        JButton btnSupprimer = LoginFrame.makeButton("❌ Supprimer");

        // ACTIONS
        btnConfig.addActionListener(e -> new ConfigFrame().setVisible(true));
        btnRapport.addActionListener(e -> new RapportFrame().setVisible(true));
        btnActualiser.addActionListener(e -> chargerUtilisateurs());

        btnSupprimer.addActionListener(e -> {
            int row = userTable.getSelectedRow();
            if (row != -1) {
                int id = (int) userTable.getValueAt(row, 0);
                String email = (String) userTable.getValueAt(row, 2);
                
                if (email.equals(admin.getEmail())) {
                    JOptionPane.showMessageDialog(this, "Action impossible : Vous ne pouvez pas supprimer votre propre compte admin !");
                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(this, 
                    "Êtes-vous sûr de vouloir supprimer l'utilisateur " + email + " ?", 
                    "Confirmation de suppression", JOptionPane.YES_NO_OPTION);
                
                if (confirm == JOptionPane.YES_OPTION) {
                    supprimerUtilisateur(id);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Veuillez sélectionner un utilisateur dans la liste.");
            }
        });

        btnPanel.add(btnActualiser);
        btnPanel.add(btnConfig);
        btnPanel.add(btnRapport);
        btnPanel.add(btnSupprimer);

        root.add(btnPanel, BorderLayout.SOUTH);
        setContentPane(root);
        
        chargerUtilisateurs();
    }

    private void chargerUtilisateurs() {
        try {
            tableModel.setRowCount(0); 
            List<Utilisateur> liste = userDAO.getAllUsers(); 
            for (Utilisateur u : liste) {
                tableModel.addRow(new Object[]{
                    u.getId(),
                    u.getNom(),
                    u.getEmail(),
                    u.getRole()
                });
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erreur lors de la récupération des utilisateurs :\n" + ex.getMessage());
        }
    }

    private void supprimerUtilisateur(int id) {
        try {
            if (userDAO.supprimer(id)) {
                JOptionPane.showMessageDialog(this, "Utilisateur supprimé avec succès !");
                chargerUtilisateurs(); 
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erreur SQL lors de la suppression :\n" + ex.getMessage());
        }
    }
}