package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Utilisateur;

public class UtilisateurDAO {

    // 1. CONNEXION
    public Utilisateur login(String email, String pass) throws SQLException {
        String sql = "SELECT * FROM Utilisateur WHERE email=? AND mot_de_passe=?";
        try (Connection c = ConnexionDB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            
            ps.setString(1, email);
            ps.setString(2, pass);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Utilisateur u = new Utilisateur(
                        rs.getString("nom"),
                        rs.getString("email"),
                        rs.getString("mot_de_passe"),
                        rs.getString("role")
                    );
                    u.setId(rs.getInt("id"));
                    return u;
                }
            }
        }
        return null;
    }

    // 2. INSCRIPTION
    public boolean inscrire(Utilisateur u) throws SQLException {
        String sql = "INSERT INTO Utilisateur(nom,email,mot_de_passe,role) VALUES (?,?,?,?)";
        try (Connection c = ConnexionDB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, u.getNom());
            ps.setString(2, u.getEmail());
            ps.setString(3, u.getMotDePasse());
            ps.setString(4, u.getRole());
            return ps.executeUpdate() > 0;
        }
    }

    // 3. VÉRIFIER EMAIL
    public boolean emailExiste(String email) throws SQLException {
        String sql = "SELECT COUNT(*) FROM Utilisateur WHERE email=?";
        try (Connection c = ConnexionDB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
        }
        return false;
    }

    // 4. RÉCUPÉRER TOUS LES UTILISATEURS
    public List<Utilisateur> getAllUsers() throws SQLException {
        List<Utilisateur> users = new ArrayList<>();
        String sql = "SELECT * FROM Utilisateur";
        
        try (Connection c = ConnexionDB.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            while (rs.next()) {
                Utilisateur u = new Utilisateur(
                    rs.getString("nom"),
                    rs.getString("email"),
                    rs.getString("mot_de_passe"),
                    rs.getString("role")
                );
                u.setId(rs.getInt("id"));
                users.add(u);
            }
        }
        return users;
    }

    // 5. SUPPRIMER UN UTILISATEUR (CORRIGÉ AVEC LE NOM DE COLONNE SQL CORRECT)
    public boolean supprimer(int id) throws SQLException {
        Connection c = null;
        try {
            c = ConnexionDB.getConnection();
            c.setAutoCommit(false); // Début de la transaction

            // Étape A : Supprimer les réservations liées aux packs créés par cet agent
            String sqlResPacks = "DELETE FROM Reservation WHERE id_pack IN (SELECT id FROM PackVoyage WHERE id_agence = ?)";
            try (PreparedStatement psResPacks = c.prepareStatement(sqlResPacks)) {
                psResPacks.setInt(1, id);
                psResPacks.executeUpdate();
            }

            // Étape B : Supprimer les packs créés par cet agent
            String sqlPacks = "DELETE FROM PackVoyage WHERE id_agence = ?";
            try (PreparedStatement psPacks = c.prepareStatement(sqlPacks)) {
                psPacks.setInt(1, id);
                psPacks.executeUpdate();
            }

            // Étape C : Supprimer les réservations faites par cet utilisateur (touriste)
            // CORRECTION ICI : Remplacement de id_client par id_utilisateur (erreur image_8d763b.png)
            String sqlResUser = "DELETE FROM Reservation WHERE id_utilisateur = ?";
            try (PreparedStatement psResUser = c.prepareStatement(sqlResUser)) {
                psResUser.setInt(1, id);
                psResUser.executeUpdate();
            }

            // Étape D : Supprimer l'utilisateur lui-même
            String sqlUser = "DELETE FROM Utilisateur WHERE id = ?";
            try (PreparedStatement psUser = c.prepareStatement(sqlUser)) {
                psUser.setInt(1, id);
                int result = psUser.executeUpdate();
                
                if (result > 0) {
                    c.commit(); // Tout est OK
                    return true;
                }
            }
            
            c.rollback();
            return false;

        } catch (SQLException e) {
            if (c != null) c.rollback();
            throw e;
        } finally {
            if (c != null) {
                c.setAutoCommit(true);
                c.close();
            }
        }
    }

    // 6. CHANGER MOT DE PASSE
    public boolean changerMotDePasse(int idUtilisateur, String nouveauPass) throws SQLException {
        String sql = "UPDATE Utilisateur SET mot_de_passe = ? WHERE id = ?";
        try (Connection c = ConnexionDB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, nouveauPass);
            ps.setInt(2, idUtilisateur);
            return ps.executeUpdate() > 0;
        }
    }
}