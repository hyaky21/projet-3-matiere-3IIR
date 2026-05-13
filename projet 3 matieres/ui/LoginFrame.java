package ui;

import dao.UtilisateurDAO;
import model.Utilisateur;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;

public class LoginFrame extends JFrame {

    private JTabbedPane tabbedPane;

    // Login
    private JTextField loginEmailField;
    private JPasswordField loginPassField;
    private JButton loginBtn;

    // Inscription
    private JTextField regNomField;
    private JTextField regEmailField;
    private JPasswordField regPassField;
    private JPasswordField regPassConfirmField;
    private JComboBox<String> regRoleCombo;
    private JButton regBtn;

    private final UtilisateurDAO utilisateurDAO = new UtilisateurDAO();

    // Palette de couleurs
    static final Color BLEU_FONCE   = new Color(13, 27, 62);
    static final Color BLEU_MED     = new Color(25, 55, 109);
    static final Color OR           = new Color(212, 160, 23);
    static final Color OR_CLAIR     = new Color(255, 200, 60);
    static final Color BLANC        = Color.WHITE;
    static final Color GRIS_CLAIR   = new Color(240, 244, 255);

    public LoginFrame() {
        setTitle("Agence de Voyage — Connexion");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 580);
        setLocationRelativeTo(null);
        setResizable(false);
        initUI();
    }

    private void initUI() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(BLEU_FONCE);

        // ---- HEADER ----
        JPanel header = new JPanel();
        header.setBackground(BLEU_FONCE);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBorder(BorderFactory.createEmptyBorder(30, 20, 20, 20));

        JLabel logo = new JLabel("✈  AgenceVoyage");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        logo.setForeground(OR);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel tagline = new JLabel("Votre portail de gestion touristique");
        tagline.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tagline.setForeground(new Color(180, 200, 255));
        tagline.setAlignmentX(Component.CENTER_ALIGNMENT);

        header.add(logo);
        header.add(Box.createVerticalStrut(6));
        header.add(tagline);

        // ---- TABS ----
        tabbedPane = new JTabbedPane();
        tabbedPane.setBackground(BLEU_MED);
        tabbedPane.setForeground(BLANC);
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabbedPane.addTab("  Connexion  ", buildLoginPanel());
        tabbedPane.addTab("  Inscription  ", buildRegisterPanel());

        // Style tabs
        UIManager.put("TabbedPane.selected", OR);

        root.add(header, BorderLayout.NORTH);
        root.add(tabbedPane, BorderLayout.CENTER);
        setContentPane(root);
    }

    private JPanel buildLoginPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(GRIS_CLAIR);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 4, 8, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        JLabel title = new JLabel("Bienvenue !");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(BLEU_FONCE);
        panel.add(title, gbc);

        gbc.gridy++;
        panel.add(makeLabel("Adresse email"), gbc);

        gbc.gridy++;
        loginEmailField = makeTextField("exemple@email.com");
        panel.add(loginEmailField, gbc);

        gbc.gridy++;
        panel.add(makeLabel("Mot de passe"), gbc);

        gbc.gridy++;
        loginPassField = new JPasswordField();
        styleField(loginPassField);
        panel.add(loginPassField, gbc);

        gbc.gridy++;
        gbc.insets = new Insets(20, 4, 8, 4);
        loginBtn = makeButton("Se connecter");
        panel.add(loginBtn, gbc);

        loginBtn.addActionListener(e -> doLogin());
        loginPassField.addActionListener(e -> doLogin());

        return panel;
    }

    private JPanel buildRegisterPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(GRIS_CLAIR);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 4, 6, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        JLabel title = new JLabel("Créer un compte");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(BLEU_FONCE);
        panel.add(title, gbc);

        gbc.gridy++;
        panel.add(makeLabel("Nom complet"), gbc);
        gbc.gridy++;
        regNomField = makeTextField("Votre nom");
        panel.add(regNomField, gbc);

        gbc.gridy++;
        panel.add(makeLabel("Email"), gbc);
        gbc.gridy++;
        regEmailField = makeTextField("email@domaine.com");
        panel.add(regEmailField, gbc);

        gbc.gridy++;
        panel.add(makeLabel("Rôle"), gbc);
        gbc.gridy++;
        regRoleCombo = new JComboBox<>(new String[]{"touriste", "agence"});
        regRoleCombo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        regRoleCombo.setBackground(BLANC);
        panel.add(regRoleCombo, gbc);

        gbc.gridy++;
        panel.add(makeLabel("Mot de passe"), gbc);
        gbc.gridy++;
        regPassField = new JPasswordField();
        styleField(regPassField);
        panel.add(regPassField, gbc);

        gbc.gridy++;
        panel.add(makeLabel("Confirmer le mot de passe"), gbc);
        gbc.gridy++;
        regPassConfirmField = new JPasswordField();
        styleField(regPassConfirmField);
        panel.add(regPassConfirmField, gbc);

        gbc.gridy++;
        gbc.insets = new Insets(16, 4, 8, 4);
        regBtn = makeButton("Créer mon compte");
        panel.add(regBtn, gbc);

        regBtn.addActionListener(e -> doRegister());

        return panel;
    }

    private void doLogin() {
        String email = loginEmailField.getText().trim();
        String pass = new String(loginPassField.getPassword());

        if (email.isEmpty() || pass.isEmpty()) {
            showError("Veuillez remplir tous les champs.");
            return;
        }
        try {
            Utilisateur u = utilisateurDAO.login(email, pass);
            if (u == null) {
                showError("Email ou mot de passe incorrect.");
                return;
            }
            dispose();
            ouvrirInterface(u);
        } catch (SQLException ex) {
            showError("Erreur de connexion à la base de données:\n" + ex.getMessage());
        }
    }

    private void doRegister() {
        String nom = regNomField.getText().trim();
        String email = regEmailField.getText().trim();
        String role = (String) regRoleCombo.getSelectedItem();
        String pass = new String(regPassField.getPassword());
        String passConfirm = new String(regPassConfirmField.getPassword());

        if (nom.isEmpty() || email.isEmpty() || pass.isEmpty()) {
            showError("Veuillez remplir tous les champs.");
            return;
        }
        if (!pass.equals(passConfirm)) {
            showError("Les mots de passe ne correspondent pas.");
            return;
        }
        if (!email.contains("@")) {
            showError("Adresse email invalide.");
            return;
        }
        try {
            if (utilisateurDAO.emailExiste(email)) {
                showError("Cet email est déjà utilisé.");
                return;
            }
            Utilisateur u = new Utilisateur(nom, email, pass, role);
            if (utilisateurDAO.inscrire(u)) {
                JOptionPane.showMessageDialog(this,
                    "Compte créé avec succès ! Vous pouvez maintenant vous connecter.",
                    "Succès", JOptionPane.INFORMATION_MESSAGE);
                tabbedPane.setSelectedIndex(0);
                loginEmailField.setText(email);
            }
        } catch (SQLException ex) {
            showError("Erreur lors de l'inscription:\n" + ex.getMessage());
        }
    }

    private void ouvrirInterface(Utilisateur u) {
        switch (u.getRole()) {
            case "touriste" -> new TouristeFrame(u).setVisible(true);
            case "agence"   -> new AgenceFrame(u).setVisible(true);
            case "admin"    -> new AdminFrame(u).setVisible(true);
            default         -> showError("Rôle inconnu: " + u.getRole());
        }
    }

    // ---- Helpers UI ----
    private JLabel makeLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.BOLD, 12));
        l.setForeground(BLEU_FONCE);
        return l;
    }

    private JTextField makeTextField(String placeholder) {
        JTextField f = new JTextField();
        styleField(f);
        // placeholder simulation
        f.setForeground(Color.GRAY);
        f.setText(placeholder);
        f.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (f.getText().equals(placeholder)) {
                    f.setText(""); f.setForeground(Color.BLACK);
                }
            }
            public void focusLost(FocusEvent e) {
                if (f.getText().isEmpty()) {
                    f.setText(placeholder); f.setForeground(Color.GRAY);
                }
            }
        });
        return f;
    }

    private void styleField(JTextField f) {
        f.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        f.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(180, 190, 220), 1, true),
            BorderFactory.createEmptyBorder(7, 10, 7, 10)
        ));
        f.setBackground(BLANC);
    }

    static JButton makeButton(String text) {
        JButton btn = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (getModel().isPressed()) g2.setColor(OR);
                else if (getModel().isRollover()) g2.setColor(new Color(230, 175, 30));
                else g2.setColor(OR);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.setColor(BLEU_FONCE);
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(getText(), x, y);
                g2.dispose();
            }
        };
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setPreferredSize(new Dimension(200, 40));
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Erreur", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}