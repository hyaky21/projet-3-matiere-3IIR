package ui;

import javax.swing.*;
import java.awt.*;
import model.Utilisateur;
import dao.UtilisateurDAO;
import java.sql.SQLException;

public class ProfilFrame extends JFrame {
    private Utilisateur utilisateur;
    private UtilisateurDAO utilisateurDAO = new UtilisateurDAO();

    public ProfilFrame(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
        setTitle("Mon Profil - " + utilisateur.getNom());
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        initUI();
    }

    private void initUI() {
        JPanel root = new JPanel(new GridLayout(6, 1, 10, 10));
        root.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        root.add(new JLabel("Nom : " + utilisateur.getNom()));
        root.add(new JLabel("Email : " + utilisateur.getEmail()));
        
        root.add(new JLabel("Nouveau mot de passe :"));
        JPasswordField txtPass = new JPasswordField();
        root.add(txtPass);

        JButton btnEnregistrer = new JButton("Mettre à jour le mot de passe");
        btnEnregistrer.setBackground(new Color(155, 89, 182));
        btnEnregistrer.setForeground(Color.WHITE);

        btnEnregistrer.addActionListener(e -> {
            String newPass = new String(txtPass.getPassword());
            if (newPass.length() < 4) {
                JOptionPane.showMessageDialog(this, "Le mot de passe doit faire au moins 4 caractères.");
                return;
            }

            try {
                if (utilisateurDAO.changerMotDePasse(utilisateur.getId(), newPass)) {
                    JOptionPane.showMessageDialog(this, "Mot de passe modifié avec succès !");
                    dispose();
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Erreur : " + ex.getMessage());
            }
        });

        root.add(new JLabel("")); // Espace vide
        root.add(btnEnregistrer);

        add(root);
    }
}