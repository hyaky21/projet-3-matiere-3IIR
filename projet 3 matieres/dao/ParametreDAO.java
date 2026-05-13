package dao;

import java.sql.*;
import java.util.HashMap;
import java.util.Map;

public class ParametreDAO {
    
    public Map<String, String> getTousLesParametres() {
        Map<String, String> params = new HashMap<>();
        String sql = "SELECT * FROM Parametres";
        try (Connection c = ConnexionDB.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                params.put(rs.getString("cle"), rs.getString("valeur"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return params;
    }

    public void updateParametre(String cle, String valeur) {
        String sql = "UPDATE Parametres SET valeur = ? WHERE cle = ?";
        try (Connection c = ConnexionDB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, valeur);
            ps.setString(2, cle);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}