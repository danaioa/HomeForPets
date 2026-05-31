package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static DatabaseConnection instance;
    private static final Object mutex = new Object();

    private Connection connection;

    private static final String URL = "jdbc:mysql://localhost:3306/homeforpets";
    private static final String USER = "root";
    private static final String PASSWORD = "root1234";

    private DatabaseConnection() {
        try {
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conectare reusita la baza de date!");
        } catch (SQLException e) {
            System.out.println("Eroare conectare: " + e.getMessage());
        }
    }

    public static DatabaseConnection getInstance() {
        if (instance == null) {
            synchronized (mutex) {
                if (instance == null) {
                    instance = new DatabaseConnection();
                }
            }
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }

    
}