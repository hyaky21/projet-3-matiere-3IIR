package ui;

import java.awt.*;
import javax.swing.*;
import model.Utilisateur;

public class AgenceFrame extends JFrame {

    private Utilisateur utilisateur;

    public AgenceFrame(Utilisateur u) {
        this.utilisateur = u;
        setTitle("Espace Agence - " + u.getNom());
        setSize(800, 700); 
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        initUI();
    }

    private void initUI() {
        JPanel root = new JPanel(new BorderLayout(20, 20));
        root.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // --- TITRE ---
        JLabel title = new JLabel("Tableau de Bord Agence de Voyage", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(new Color(44, 62, 80));
        root.add(title, BorderLayout.NORTH);

        // --- PANNEAU CENTRAL (3 lignes, 2 colonnes = 6 places) ---
        JPanel gridPanel = new JPanel(new GridLayout(3, 2, 20, 20));

        // 1. Bouton Ajouter
        JButton btnAjouter = new JButton("➕ Ajouter un Pack");
        styleButton(btnAjouter, new Color(46, 204, 113));
        btnAjouter.addActionListener(e -> new AjouterPackFrame().setVisible(true));

        // 2. Bouton Supprimer
        JButton btnSupprimer = new JButton("❌ Supprimer un Pack");
        styleButton(btnSupprimer, new Color(231, 76, 60));
        btnSupprimer.addActionListener(e -> new SupprimerPackFrame().setVisible(true));

        // 3. Bouton Modifier
        JButton btnModifier = new JButton("✏️ Modifier un Pack");
        styleButton(btnModifier, new Color(52, 152, 219)); 
        btnModifier.addActionListener(e -> new ModifierPackFrame().setVisible(true));

        // 4. CORRIGÉ : Bouton Consulter Réservations pointe maintenant vers GestionReservationsFrame
        JButton btnConsulter = new JButton("📋 Liste des Réservations");
        styleButton(btnConsulter, new Color(52, 73, 94)); // Bleu nuit
        btnConsulter.addActionListener(e -> new GestionReservationsFrame().setVisible(true));

        // 5. Bouton Gestion des Annulations
        JButton btnAnnulations = new JButton("🔔 Demandes d'Annulation");
        styleButton(btnAnnulations, new Color(241, 196, 15));
        btnAnnulations.addActionListener(e -> new GestionAnnulationsFrame().setVisible(true));

        // 6. Bouton Déconnexion
        JButton btnLogout = new JButton("🚪 Déconnexion");
        styleButton(btnLogout, new Color(149, 165, 166));
        btnLogout.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });

        // Ajout des 6 boutons au panel (Grille complète)
        gridPanel.add(btnAjouter);
        gridPanel.add(btnSupprimer);
        gridPanel.add(btnModifier);
        gridPanel.add(btnConsulter);      // On remplit la 4ème case
        gridPanel.add(btnAnnulations);
        gridPanel.add(btnLogout);

        root.add(gridPanel, BorderLayout.CENTER);
        setContentPane(root);
    }

    private void styleButton(JButton btn, Color color) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createLineBorder(color.darker(), 2));
    }
}