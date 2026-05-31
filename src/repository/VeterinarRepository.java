package repository;

import config.DatabaseConnection;
import model.Veterinar;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VeterinarRepository {

    private final Connection connection;

    public VeterinarRepository() {
        connection = DatabaseConnection.getInstance().getConnection();
    }

    public void create(Veterinar veterinar) {
        String sql = "INSERT INTO veterinari(nume, telefon, email, specializare, ani_experienta) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, veterinar.getNume());
            statement.setString(2, veterinar.getTelefon());
            statement.setString(3, veterinar.getEmail());
            statement.setString(4, veterinar.getSpecializare());
            statement.setInt(5, veterinar.getAniExperienta());

            statement.executeUpdate();
            System.out.println("Veterinar salvat in baza de date.");
        } catch (SQLException e) {
            System.out.println("Eroare la salvarea veterinarului: " + e.getMessage());
        }
    }

    public List<Veterinar> readAll() {
        List<Veterinar> veterinari = new ArrayList<>();
        String sql = "SELECT * FROM veterinari";

        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                Veterinar veterinar = new Veterinar(
                        resultSet.getInt("id"),
                        resultSet.getString("nume"),
                        resultSet.getString("telefon"),
                        resultSet.getString("email"),
                        resultSet.getString("specializare"),
                        resultSet.getInt("ani_experienta")
                );

                veterinari.add(veterinar);
            }

        } catch (SQLException e) {
            System.out.println("Eroare la citirea veterinarilor: " + e.getMessage());
        }

        return veterinari;
    }

    public void update(Veterinar veterinar) {
        String sql = "UPDATE veterinari SET nume = ?, telefon = ?, email = ?, specializare = ?, ani_experienta = ? WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, veterinar.getNume());
            statement.setString(2, veterinar.getTelefon());
            statement.setString(3, veterinar.getEmail());
            statement.setString(4, veterinar.getSpecializare());
            statement.setInt(5, veterinar.getAniExperienta());
            statement.setInt(6, veterinar.getId());

            statement.executeUpdate();
            System.out.println("Veterinar actualizat in baza de date.");
        } catch (SQLException e) {
            System.out.println("Eroare la actualizarea veterinarului: " + e.getMessage());
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM veterinari WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();

            System.out.println("Veterinar sters din baza de date.");
        } catch (SQLException e) {
            System.out.println("Eroare la stergerea veterinarului: " + e.getMessage());
        }
    }

    public Veterinar findById(int id) {
        String sql = "SELECT * FROM veterinari WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                return new Veterinar(
                        resultSet.getInt("id"),
                        resultSet.getString("nume"),
                        resultSet.getString("telefon"),
                        resultSet.getString("email"),
                        resultSet.getString("specializare"),
                        resultSet.getInt("ani_experienta")
                );
            }

        } catch (SQLException e) {
            System.out.println("Eroare la cautarea veterinarului: " + e.getMessage());
        }

        return null;
    }
}