package ui;

import javax.swing.*;
import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;
import model.Reservation;
import static ui.LoginFrame.*; 

public class PaiementFrame extends JFrame {
    private Reservation reservation;

    public PaiementFrame(Reservation res) {
        this.reservation = res;
        setTitle("Paiement de la réservation");
        setSize(500, 450); // Légèrement plus grand pour le nouveau bouton
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        initUI();
    }

    private void initUI() {
        JPanel root = new JPanel(new BorderLayout(15, 15));
        root.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        root.setBackground(Color.WHITE);

        // En-tête
        JLabel title = new JLabel("Finaliser votre Paiement", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(new Color(41, 128, 185));
        root.add(title, BorderLayout.NORTH);

        // Corps
        JPanel center = new JPanel(new GridLayout(4, 1, 10, 10));
        center.setBackground(Color.WHITE);

        center.add(new JLabel("Référence Pack : #" + reservation.getPackId()));
        center.add(new JLabel("Mode de paiement :"));
        
        JComboBox<String> methodes = new JComboBox<>(new String[]{"Carte Bancaire", "PayPal", "Virement"});
        center.add(methodes);

        root.add(center, BorderLayout.CENTER);

        // --- ZONE DES BOUTONS ---
        JPanel south = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        south.setBackground(Color.WHITE);

        JButton btnPayer = new JButton("Confirmer le Paiement");
        btnPayer.setPreferredSize(new Dimension(180, 40));
        btnPayer.setBackground(new Color(46, 204, 113));
        btnPayer.setForeground(Color.WHITE);
        btnPayer.setFont(new Font("Segoe UI", Font.BOLD, 13));

        JButton btnBillet = new JButton("Télécharger mon E-Billet");
        btnBillet.setPreferredSize(new Dimension(180, 40));
        btnBillet.setBackground(new Color(52, 152, 219));
        btnBillet.setForeground(Color.WHITE);
        btnBillet.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnBillet.setEnabled(false); // Désactivé par défaut

        // Action : Payer
        btnPayer.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Paiement réussi ! Vous pouvez maintenant télécharger votre billet.");
            btnPayer.setEnabled(false); // On ne peut plus payer deux fois
            btnBillet.setEnabled(true);  // On active le bouton de téléchargement
        });

        // Action : Télécharger
        btnBillet.addActionListener(e -> {
            genererFichierBillet();
        });

        south.add(btnPayer);
        south.add(btnBillet);
        root.add(south, BorderLayout.SOUTH);

        setContentPane(root);
    }

    // Méthode pour créer le fichier sur le bureau
    private void genererFichierBillet() {
        // Chemin vers le bureau de l'utilisateur
        String bureauPath = System.getProperty("user.home") + "/Desktop/E-Billet_Pack_" + reservation.getPackId() + ".txt";
        
        String contenu = "==========================================\n" +
                         "          AGENCE DE VOYAGE - BILLET       \n" +
                         "==========================================\n" +
                         " Référence Pack : " + reservation.getPackId() + "\n" +
                         " Statut : PAYÉ\n" +
                         " Date de paiement : " + new java.util.Date() + "\n" +
                         "==========================================\n" +
                         " Présentez ce document lors de votre départ.\n" +
                         " Bon voyage !";

        try (FileWriter writer = new FileWriter(bureauPath)) {
            writer.write(contenu);
            JOptionPane.showMessageDialog(this, "Billet généré avec succès sur votre Bureau !");
            dispose(); // Ferme la fenêtre après le téléchargement
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Erreur lors de la génération : " + ex.getMessage());
        }
    }
}