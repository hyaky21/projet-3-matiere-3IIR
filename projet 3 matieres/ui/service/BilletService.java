package service;

import java.io.FileWriter;
import java.io.IOException;
import model.Reservation;
import model.Utilisateur;

public class BilletService {

    public static void genererBillet(Utilisateur u, Reservation res, String destination) {
        String fileName = "E-Billet_" + res.getId() + ".txt";
        String content = "-------------------------------------------\n" +
                         "          VOTRE E-BILLET VOYAGE            \n" +
                         "-------------------------------------------\n" +
                         "Passager : " + u.getNom() + "\n" +
                         "Email : " + u.getEmail() + "\n" +
                         "Destination : " + destination + "\n" +
                         "N° Réservation : #" + res.getId() + "\n" +
                         "Statut : PAYÉ\n" +
                         "-------------------------------------------\n" +
                         "Bon voyage avec notre agence !";

        try (FileWriter writer = new FileWriter(System.getProperty("user.home") + "/Desktop/" + fileName)) {
            writer.write(content);
            System.out.println("Billet généré sur le bureau.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}