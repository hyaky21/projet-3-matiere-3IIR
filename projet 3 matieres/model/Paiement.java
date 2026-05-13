package model;

public class Paiement {

    private int idReservation;
    private double montant;
    private String methode;
    private String statut;

    public Paiement(int idReservation, double montant, String methode, String statut) {
        this.idReservation = idReservation;
        this.montant = montant;
        this.methode = methode;
        this.statut = statut;
    }
}