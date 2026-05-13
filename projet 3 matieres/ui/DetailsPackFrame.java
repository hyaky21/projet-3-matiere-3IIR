package ui;

import javax.swing.*;
import java.awt.*;
import model.Reservation;
import model.Utilisateur;

public class DetailsPackFrame extends JFrame {
    private int packId;
    private String titre;
    private Utilisateur utilisateur;

    public DetailsPackFrame(int packId, String titre, Utilisateur utilisateur) {
        this.packId = packId;
        this.titre = titre;
        this.utilisateur = utilisateur;
        
        setTitle("Détails : " + titre);
        setSize(500, 600);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // --- PARTIE DÉTAILS ---
        JPanel panelDetails = new JPanel(new GridLayout(0, 1, 5, 5));
        panelDetails.add(new JLabel("<html><h2>" + titre + "</h2></html>"));
        panelDetails.add(new JLabel("Description : Un voyage incroyable vers " + titre + "."));
        panelDetails.add(new JLabel("Inclus : Vol, Hôtel 4*, Guide touristique."));
        
        root.add(panelDetails, BorderLayout.NORTH);

        // --- PARTIE AVIS ---
        JPanel panelAvis = new JPanel(new BorderLayout());
        panelAvis.setBorder(BorderFactory.createTitledBorder("Avis des voyageurs"));

        DefaultListModel<String> modelAvis = new DefaultListModel<>();
        modelAvis.addElement("⭐ ⭐ ⭐ ⭐ ⭐ - Ali : Super voyage, je recommande !");
        modelAvis.addElement("⭐ ⭐ ⭐ ⭐ - Sara : Très belle destination, guide au top.");
        modelAvis.addElement("⭐ ⭐ ⭐ - Jean : Bien, mais l'hôtel était un peu loin.");

        JList<String> listeAvis = new JList<>(modelAvis);
        panelAvis.add(new JScrollPane(listeAvis), BorderLayout.CENTER);

        root.add(panelAvis, BorderLayout.CENTER);

        // --- BOUTON RÉSERVER ---
        JButton btnReserver = new JButton("Réserver ce pack maintenant");
        btnReserver.setBackground(new Color(46, 204, 113));
        btnReserver.setForeground(Color.WHITE);
        btnReserver.addActionListener(e -> {
            new PaiementFrame(new Reservation(utilisateur.getId(), packId)).setVisible(true);
            dispose();
        });

        root.add(btnReserver, BorderLayout.SOUTH);

        setContentPane(root);
    }
}