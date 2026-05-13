package ui;

import dao.*;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.*;

public class TouristeFrame extends JFrame {
    private Utilisateur utilisateur;
    private JTable packsTable;
    private DefaultTableModel packsModel;
    private ReservationDAO reservationDAO = new ReservationDAO();
    private PackVoyageDAO packDAO = new PackVoyageDAO();

    public TouristeFrame(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
        setTitle("Touriste - " + utilisateur.getNom());
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        initUI();
    }

    private void initUI() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(new Color(245, 245, 245));

        // --- NORD : TITRE ---
        JLabel title = new JLabel("Bienvenue " + utilisateur.getNom(), JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        root.add(title, BorderLayout.NORTH);

        // --- CENTRE : TABLEAU ---
        String[] cols = {"ID", "Titre", "Destination", "Prix", "Places Libres"};
        packsModel = new DefaultTableModel(cols, 0);
        packsTable = new JTable(packsModel);
        root.add(new JScrollPane(packsTable), BorderLayout.CENTER);

        // --- SUD : ZONE DES BOUTONS (Tous tes boutons sont de retour !) ---
        JPanel south = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));

        // 1. Mon Profil
        JButton btnProfil = new JButton("👤 Mon Profil");
        btnProfil.setBackground(new Color(155, 89, 182)); // Violet
        btnProfil.setForeground(Color.WHITE);
        btnProfil.addActionListener(e -> new ProfilFrame(utilisateur).setVisible(true));

        // 2. Mes Réservations
        JButton btnMesRes = new JButton("📅 Mes Réservations / Annuler");
        btnMesRes.setBackground(new Color(241, 196, 15)); // Jaune
        btnMesRes.addActionListener(e -> new MesReservationsFrame(utilisateur).setVisible(true));

        // 3. Détails & Avis
        JButton btnDetails = new JButton("ℹ️ Détails & Avis");
        btnDetails.setBackground(new Color(52, 152, 219)); // Bleu
        btnDetails.setForeground(Color.WHITE);
        btnDetails.addActionListener(e -> {
            int row = packsTable.getSelectedRow();
            if (row != -1) {
                int idPack = (int) packsTable.getValueAt(row, 0);
                String titre = (String) packsTable.getValueAt(row, 1);
                new DetailsPackFrame(idPack, titre, utilisateur).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Sélectionnez un voyage !");
            }
        });

        // 4. Réserver (Correction de l'erreur void appliquée ici)
        JButton btnReserver = new JButton("💳 Réserver et Payer");
        btnReserver.setBackground(new Color(46, 204, 113)); // Vert
        btnReserver.setForeground(Color.WHITE);
        btnReserver.addActionListener(e -> {
            int row = packsTable.getSelectedRow();
            if (row != -1) {
                int idPack = (int) packsTable.getValueAt(row, 0);
                Reservation res = new Reservation(utilisateur.getId(), idPack);
                
                reservationDAO.ajouter(res); // Appel direct sans IF (car void)
                
                new PaiementFrame(res).setVisible(true);
                chargerPacks(); 
            } else {
                JOptionPane.showMessageDialog(this, "Sélectionnez un voyage !");
            }
        });

        // 5. Déconnexion
        JButton logout = new JButton("🚪 Déconnexion");
        logout.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });

        // Ajout au panneau
        south.add(btnProfil);
        south.add(btnMesRes);
        south.add(btnDetails);
        south.add(btnReserver);
        south.add(logout);
        
        root.add(south, BorderLayout.SOUTH);
        setContentPane(root);
        chargerPacks();
    }

    private void chargerPacks() {
        packsModel.setRowCount(0);
        List<PackVoyage> liste = packDAO.getTousLesPacks();
        for (PackVoyage p : liste) {
            packsModel.addRow(new Object[]{
                p.getId(), 
                p.getTitre(), 
                p.getDestination(), 
                p.getPrix() + " DH",
                p.getPlacesDisponibles() 
            });
        }
    }
}