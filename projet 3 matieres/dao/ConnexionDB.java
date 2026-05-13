package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnexionDB {

    // L'URL pointe bien vers AgenceVoyage comme sur tes captures d'écran
    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=AgenceVoyage;encrypt=true;trustServerCertificate=true";
    private static final String USER = "sa"; 
    private static final String PASSWORD = "1234";

    public static Connection getConnection() {
        try {
            // Optionnel mais recommandé pour charger le driver
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.err.println("Erreur : Driver JDBC non trouvé !");
            return null;
        } catch (SQLException e) {
            System.err.println("Erreur de connexion SQL : " + e.getMessage());
            return null;
        }
    }
}