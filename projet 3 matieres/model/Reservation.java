package model;

public class Reservation {
    private int id;
    private int utilisateurId;
    private int packId;
    private String statut; // Indispensable pour ton DAO

    public Reservation() {} // Constructeur vide obligatoire

    public Reservation(int utilisateurId, int packId) {
        this.utilisateurId = utilisateurId;
        this.packId = packId;
    }

    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUtilisateurId() { return utilisateurId; }
    public void setUtilisateurId(int utilisateurId) { this.utilisateurId = utilisateurId; }
    public int getPackId() { return packId; }
    public void setPackId(int packId) { this.packId = packId; }
    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
}