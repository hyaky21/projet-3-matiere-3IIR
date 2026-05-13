package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.PackVoyage;

public class PackVoyageDAO {

    // --- CETTE MÉTHODE MANQUAIT (Error 3, 4, 5) ---
    public List<PackVoyage> getTousLesPacks() {
        List<PackVoyage> liste = new ArrayList<>();
        String sql = "SELECT * FROM PackVoyage";
        try (Connection conn = ConnexionDB.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                PackVoyage p = new PackVoyage();
                p.setId(rs.getInt("id"));
                p.setTitre(rs.getString("titre"));
                p.setDestination(rs.getString("destination"));
                p.setPrix(rs.getBigDecimal("prix")); 
                p.setPlacesDisponibles(rs.getInt("places_disponibles")); 
                liste.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }

    // --- CETTE MÉTHODE MANQUAIT (Error 1) ---
    public boolean ajouter(PackVoyage p) {
        String sql = "INSERT INTO PackVoyage (titre, destination, prix, places_disponibles) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConnexionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, p.getTitre());
            pstmt.setString(2, p.getDestination());
            pstmt.setBigDecimal(3, p.getPrix()); 
            pstmt.setInt(4, p.getPlacesDisponibles());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // --- CETTE MÉTHODE MANQUAIT (Error 2) ---
    public boolean modifier(PackVoyage p) {
        String sql = "UPDATE PackVoyage SET titre = ?, destination = ?, prix = ?, places_disponibles = ? WHERE id = ?";
        try (Connection conn = ConnexionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, p.getTitre());
            pstmt.setString(2, p.getDestination());
            pstmt.setBigDecimal(3, p.getPrix());
            pstmt.setInt(4, p.getPlacesDisponibles());
            pstmt.setInt(5, p.getId());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // --- TA NOUVELLE MÉTHODE DE SUPPRESSION SÉCURISÉE ---
    public boolean supprimer(int idPack) {
        Connection conn = null;
        try {
            conn = ConnexionDB.getConnection();
            conn.setAutoCommit(false);

            // 1. Supprimer les réservations d'abord
            String sqlRes = "DELETE FROM Reservation WHERE id_pack = ?";
            try (PreparedStatement psRes = conn.prepareStatement(sqlRes)) {
                psRes.setInt(1, idPack);
                psRes.executeUpdate();
            }

            // 2. Supprimer le pack
            String sqlPack = "DELETE FROM PackVoyage WHERE id = ?";
            try (PreparedStatement psPack = conn.prepareStatement(sqlPack)) {
                psPack.setInt(1, idPack);
                int rows = psPack.executeUpdate();
                if (rows > 0) {
                    conn.commit();
                    return true;
                }
            }
            conn.rollback();
            return false;
        } catch (SQLException e) {
            if (conn != null) try { conn.rollback(); } catch (SQLException ex) {}
            e.printStackTrace();
            return false;
        }
    }
}