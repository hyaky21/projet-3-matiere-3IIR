package model;

import java.math.BigDecimal;
import java.sql.Date;

public class PackVoyage {
    private int id;
    private String titre;
    private String destination;
    private BigDecimal prix;
    private Date dateDepart;
    private Date dateRetour;
    private String nomAgence;
    private int placesDisponibles; // Nouveau

    // --- GETTERS ---
    public int getId() { return id; }
    public String getTitre() { return titre; }
    public String getDestination() { return destination; }
    public BigDecimal getPrix() { return prix; }
    public Date getDateDepart() { return dateDepart; }
    public Date getDateRetour() { return dateRetour; }
    public String getNomAgence() { return nomAgence; }
    public int getPlacesDisponibles() { return placesDisponibles; }

    // --- SETTERS ---
    public void setId(int id) { this.id = id; }
    public void setTitre(String titre) { this.titre = titre; }
    public void setDestination(String destination) { this.destination = destination; }
    public void setPrix(BigDecimal prix) { this.prix = prix; }
    public void setDateDepart(Date dateDepart) { this.dateDepart = dateDepart; }
    public void setDateRetour(Date dateRetour) { this.dateRetour = dateRetour; }
    public void setNomAgence(String nomAgence) { this.nomAgence = nomAgence; }
    public void setPlacesDisponibles(int placesDisponibles) { this.placesDisponibles = placesDisponibles; }
}