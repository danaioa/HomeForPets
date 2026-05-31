package service;

import config.DatabaseConnection;
import model.Rol;
import model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AuthService {

    private final Connection connection;

    public AuthService() {
        connection = DatabaseConnection.getInstance().getConnection();
    }

    public User login(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, username);
            statement.setString(2, password);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                return new User(
                        resultSet.getInt("id"),
                        resultSet.getString("username"),
                        resultSet.getString("password"),
                        Rol.valueOf(resultSet.getString("rol"))
                );
            }

        } catch (SQLException e) {
            System.out.println("Eroare la autentificare: " + e.getMessage());
        }

        return null;
    }

    public boolean usernameExists(String username) {
        String sql = "SELECT id FROM users WHERE username = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, username);

            ResultSet resultSet = statement.executeQuery();
            return resultSet.next();

        } catch (SQLException e) {
            System.out.println("Eroare la verificarea username-ului: " + e.getMessage());
        }

        return false;
    }

    public boolean registerAdoptator(String username, String password) {
        if (usernameExists(username)) {
            System.out.println("Username deja existent. Alege altul.");
            return false;
        }

        String sql = "INSERT INTO users(username, password, rol) VALUES (?, ?, 'ADOPTATOR')";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, username);
            statement.setString(2, password);

            statement.executeUpdate();
            System.out.println("Cont de adoptator creat cu succes.");
            return true;

        } catch (SQLException e) {
            System.out.println("Eroare la creare cont: " + e.getMessage());
        }

        return false;
    }
}