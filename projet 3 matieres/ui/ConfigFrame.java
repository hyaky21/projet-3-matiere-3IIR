package ui;

import dao.ParametreDAO;
import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class ConfigFrame extends JFrame {
    private ParametreDAO paramDAO = new ParametreDAO();
    private JTextField txtNom, txtDevise, txtContact;
    private JComboBox<String> comboStatut;

    public ConfigFrame() {
        setTitle("Paramètres Système");
        setSize(450, 400);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel p = new JPanel(new GridLayout(6, 1, 10, 10));
        p.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        p.setBackground(LoginFrame.GRIS_CLAIR);

        Map<String, String> current = paramDAO.getTousLesParametres();

        p.add(new JLabel("Nom de l'Agence :"));
        txtNom = new JTextField(current.get("NomAgence"));
        p.add(txtNom);

        p.add(new JLabel("Devise (ex: MAD, EUR) :"));
        txtDevise = new JTextField(current.get("Devise"));
        p.add(txtDevise);

        p.add(new JLabel("Statut du système :"));
        comboStatut = new JComboBox<>(new String[]{"Ouvert", "Maintenance"});
        comboStatut.setSelectedItem(current.get("StatutSysteme"));
        p.add(comboStatut);

        JButton btnSauver = LoginFrame.makeButton("Sauvegarder les réglages");
        btnSauver.addActionListener(e -> {
            paramDAO.updateParametre("NomAgence", txtNom.getText());
            paramDAO.updateParametre("Devise", txtDevise.getText());
            paramDAO.updateParametre("StatutSysteme", (String) comboStatut.getSelectedItem());
            JOptionPane.showMessageDialog(this, "Réglages enregistrés dans SQL Server !");
            dispose();
        });

        add(p, BorderLayout.CENTER);
        add(btnSauver, BorderLayout.SOUTH);
    }
}