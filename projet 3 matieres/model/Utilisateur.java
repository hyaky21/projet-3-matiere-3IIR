package model;

public class Utilisateur {
    private int id;
    private String nom;
    private String email;
    private String motDePasse;
    private String role;

    public Utilisateur() {}

    public Utilisateur(String nom, String email, String pass, String role) {
        this.nom = nom;
        this.email = email;
        this.motDePasse = pass;
        this.role = role;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public String getEmail() { return email; }
    public String getMotDePasse() { return motDePasse; }
    public String getRole() { return role; }
}