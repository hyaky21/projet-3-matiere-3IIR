package dao;

import java.sql.*;
import java.util.*;
import model.Reservation;

public class ReservationDAO {

    // --- PARTIE ADMIN : RAPPORT ÉCONOMIQUE ---
    public List<Object[]> obtenirRapportEconomique() {
        List<Object[]> rapport = new ArrayList<>();
        String sql = "SELECT * FROM Vue_Rapport_Economique";
        
        try (Connection conn = ConnexionDB.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                rapport.add(new Object[]{
                    rs.getString("Destination"),
                    rs.getInt("Nombre_Reservations"),
                    rs.getDouble("Total_Revenus")
                });
            }
        } catch (SQLException e) {
            System.out.println("Erreur Rapport SQL : " + e.getMessage());
        }
        return rapport;
    }

    // --- PARTIE AGENCE : CONSULTATION (VUE DÉTAILLÉE) ---
    public List<Object[]> obtenirToutesLesReservationsPourAgence() {
        List<Object[]> liste = new ArrayList<>();
        String sql = "SELECT * FROM Vue_Liste_Reservations";
        
        try (Connection conn = ConnexionDB.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                liste.add(new Object[]{
                    rs.getInt("ID_Reservation"),
                    rs.getString("Nom_Client"),
                    rs.getString("Voyage"),
                    rs.getTimestamp("Date_Achat"),
                    rs.getString("Statut")
                });
            }
        } catch (SQLException e) {
            System.out.println("Erreur consultation Vue SQL : " + e.getMessage());
        }
        return liste;
    }

    // --- MÉTHODE CRUCIALE POUR DÉBLOQUER LA COMPILATION ---
    // Cette méthode est appelée par GestionAnnulationsFrame.java
    public List<Reservation> getToutesLesReservations() {
        List<Reservation> liste = new ArrayList<>();
        String sql = "SELECT * FROM Reservation";
        try (Connection conn = ConnexionDB.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Reservation r = new Reservation();
                r.setId(rs.getInt("id"));
                r.setUtilisateurId(rs.getInt("id_utilisateur"));
                r.setPackId(rs.getInt("id_pack"));
                r.setStatut(rs.getString("statut"));
                liste.add(r);
            }
        } catch (SQLException e) {
            System.out.println("Erreur getToutesLesReservations : " + e.getMessage());
        }
        return liste;
    }

    // --- PARTIE AGENCE : ACTION (VALIDER PAIEMENT / CHANGER STATUT) ---
    public boolean modifierStatut(int idReservation, String nouveauStatut) {
        String sql = "UPDATE Reservation SET statut = ? WHERE id = ?";
        try (Connection conn = ConnexionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, nouveauStatut);
            pstmt.setInt(2, idReservation);
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erreur Update Statut : " + e.getMessage());
            return false;
        }
    }

    // --- PARTIE TOURISTE : AJOUTER ET VOIR SES RÉSERVATIONS ---
    public void ajouter(Reservation r) {
        String sql = "INSERT INTO Reservation (id_utilisateur, id_pack, statut) VALUES (?, ?, 'en attente')";
        try (Connection conn = ConnexionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, r.getUtilisateurId()); 
            pstmt.setInt(2, r.getPackId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Reservation> getParUtilisateur(int idUtilisateur) {
        List<Reservation> liste = new ArrayList<>();
        String sql = "SELECT * FROM Reservation WHERE id_utilisateur = ?";
        try (Connection conn = ConnexionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idUtilisateur);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Reservation r = new Reservation();
                r.setId(rs.getInt("id"));
                r.setUtilisateurId(rs.getInt("id_utilisateur")); 
                r.setPackId(rs.getInt("id_pack"));
                r.setStatut(rs.getString("statut"));
                liste.add(r);
            }
        } catch (SQLException e) { 
            e.printStackTrace(); 
        }
        return liste;
    }

    // --- PARTIE TOURISTE : ANNULATION ---
    public boolean demanderAnnulation(int idReservation) {
        String sql = "UPDATE Reservation SET statut = 'Demande Annulation' WHERE id = ?";
        try (Connection conn = ConnexionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idReservation);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Utilisé par l'agence pour accepter/refuser une annulation
    public boolean traiterDemandeAnnulation(int idReservation, boolean accepter) {
        String nouveauStatut = accepter ? "Annulée" : "Payé";
        return modifierStatut(idReservation, nouveauStatut);
    }
}