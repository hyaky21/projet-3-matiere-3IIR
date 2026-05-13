package ui;

import dao.PackVoyageDAO;
import model.PackVoyage;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.util.List;

public class ModifierPackFrame extends JFrame {
    private JTable table;
    private DefaultTableModel model;
    private PackVoyageDAO packDAO = new PackVoyageDAO();
    private JTextField txtTitre = new JTextField();
    private JTextField txtDest = new JTextField();
    private JTextField txtPrix = new JTextField();

    public ModifierPackFrame() {
        setTitle("Agence - Modifier un Voyage");
        setSize(600, 500);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Tableau
        String[] cols = {"ID", "Titre", "Destination", "Prix"};
        model = new DefaultTableModel(cols, 0);
        table = new JTable(model);
        
        // Listener pour remplir les champs quand on clique sur une ligne
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                txtTitre.setText(table.getValueAt(row, 1).toString());
                txtDest.setText(table.getValueAt(row, 2).toString());
                txtPrix.setText(table.getValueAt(row, 3).toString());
            }
        });

        root.add(new JScrollPane(table), BorderLayout.CENTER);

        // Formulaire
        JPanel form = new JPanel(new GridLayout(3, 2, 5, 5));
        form.add(new JLabel("Titre :")); form.add(txtTitre);
        form.add(new JLabel("Destination :")); form.add(txtDest);
        form.add(new JLabel("Prix :")); form.add(txtPrix);

        JButton btnEnregistrer = new JButton("Sauvegarder les modifications");
        btnEnregistrer.setBackground(new Color(52, 152, 219));
        btnEnregistrer.setForeground(Color.WHITE);

        btnEnregistrer.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                try {
                    PackVoyage p = new PackVoyage();
                    p.setId((int) table.getValueAt(row, 0));
                    p.setTitre(txtTitre.getText());
                    p.setDestination(txtDest.getText());
                    p.setPrix(new BigDecimal(txtPrix.getText()));

                    if (packDAO.modifier(p)) {
                        JOptionPane.showMessageDialog(this, "Modifications enregistrées !");
                        chargerDonnees();
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Erreur de saisie.");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Veuillez sélectionner un pack dans le tableau.");
            }
        });

        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));
        bottomPanel.add(form, BorderLayout.CENTER);
        bottomPanel.add(btnEnregistrer, BorderLayout.SOUTH);

        root.add(bottomPanel, BorderLayout.SOUTH);
        add(root);
        chargerDonnees();
    }

    private void chargerDonnees() {
        model.setRowCount(0);
        List<PackVoyage> liste = packDAO.getTousLesPacks();
        for (PackVoyage p : liste) {
            model.addRow(new Object[]{p.getId(), p.getTitre(), p.getDestination(), p.getPrix()});
        }
    }
}