package ui;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import dao.PackVoyageDAO;
import model.PackVoyage;

public class AjouterPackFrame extends JFrame {
    private PackVoyageDAO packDAO = new PackVoyageDAO();

    public AjouterPackFrame() {
        setTitle("Agence - Ajouter un nouveau Pack");
        setSize(450, 450); // Taille adaptée pour le nouveau champ
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        // Changement de la grille : 5 lignes, 2 colonnes (Titre, Destination, Prix, Places, +1 vide)
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10)); 
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextField txtTitre = new JTextField();
        JTextField txtDest = new JTextField();
        JTextField txtPrix = new JTextField();
        // Nouveau champ pour la disponibilité
        JTextField txtPlaces = new JTextField("20"); 

        JButton btnValider = new JButton("Enregistrer le voyage");
        btnValider.setBackground(new Color(46, 204, 113)); // Vert
        btnValider.setForeground(Color.WHITE);
        btnValider.setFont(new Font("Segoe UI", Font.BOLD, 14));

        btnValider.addActionListener(e -> {
            try {
                // 1. Récupération des données
                String titre = txtTitre.getText().trim();
                String dest = txtDest.getText().trim();
                String prixStr = txtPrix.getText().trim();
                String placesStr = txtPlaces.getText().trim();

                // Validation simple
                if (titre.isEmpty() || dest.isEmpty() || prixStr.isEmpty() || placesStr.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Tous les champs sont obligatoires !");
                    return;
                }

                // 2. Création et remplissage de l'objet PackVoyage
                PackVoyage pack = new PackVoyage();
                pack.setTitre(titre);
                pack.setDestination(dest);
                pack.setPrix(new BigDecimal(prixStr));
                
                // Conversion et ajout de la disponibilité
                int places = Integer.parseInt(placesStr);
                pack.setPlacesDisponibles(places);

                // 3. Appel au DAO pour l'insertion SQL
                if (packDAO.ajouter(pack)) {
                    JOptionPane.showMessageDialog(this, "Nouveau pack publié avec succès !");
                    dispose(); // Fermer après succès
                } else {
                    JOptionPane.showMessageDialog(this, "Erreur lors de l'enregistrement en base de données.");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Erreur : Le prix et les places doivent être des nombres valides.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Une erreur est survenue : " + ex.getMessage());
            }
        });

        // Ajout des composants au panneau
        panel.add(new JLabel("Titre du voyage :"));
        panel.add(txtTitre);
        
        panel.add(new JLabel("Destination :"));
        panel.add(txtDest);
        
        panel.add(new JLabel("Prix (DH) :"));
        panel.add(txtPrix);
        
        // Ajout du label et du champ pour les places
        panel.add(new JLabel("Places disponibles :"));
        panel.add(txtPlaces);

        // Montage final
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.add(panel, BorderLayout.CENTER);
        mainPanel.add(btnValider, BorderLayout.SOUTH);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(mainPanel);
    }
}