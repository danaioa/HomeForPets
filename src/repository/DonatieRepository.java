package repository;

import config.DatabaseConnection;
import model.Donatie;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DonatieRepository {

    private final Connection connection;

    public DonatieRepository() {
        connection = DatabaseConnection.getInstance().getConnection();
    }

    public void create(Donatie donatie) {
        String sql = "INSERT INTO donatii(nume_donator, suma, data_donatie, tip_donatie, user_id) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, donatie.getNumeDonator());
            statement.setDouble(2, donatie.getSuma());
            statement.setString(3, donatie.getDataDonatie());
            statement.setString(4, donatie.getTipDonatie());
            statement.setInt(5, donatie.getUserId());

            statement.executeUpdate();
            System.out.println("Donatie salvata in baza de date.");
        } catch (SQLException e) {
            System.out.println("Eroare la salvarea donatiei: " + e.getMessage());
        }
    }

    public List<Donatie> readAll() {
        List<Donatie> donatii = new ArrayList<>();
        String sql = "SELECT * FROM donatii";

        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                Donatie donatie = new Donatie(
                        resultSet.getInt("id"),
                        resultSet.getString("nume_donator"),
                        resultSet.getDouble("suma"),
                        resultSet.getString("data_donatie"),
                        resultSet.getString("tip_donatie"),
                        resultSet.getInt("user_id")
                );

                donatii.add(donatie);
            }

        } catch (SQLException e) {
            System.out.println("Eroare la citirea donatiilor: " + e.getMessage());
        }

        return donatii;
    }

    public void update(Donatie donatie) {
        String sql = "UPDATE donatii SET nume_donator = ?, suma = ?, data_donatie = ?, tip_donatie = ?, user_id = ? WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, donatie.getNumeDonator());
            statement.setDouble(2, donatie.getSuma());
            statement.setString(3, donatie.getDataDonatie());
            statement.setString(4, donatie.getTipDonatie());
            statement.setInt(5, donatie.getUserId());
            statement.setInt(6, donatie.getId());

            statement.executeUpdate();
            System.out.println("Donatie actualizata in baza de date.");
        } catch (SQLException e) {
            System.out.println("Eroare la actualizarea donatiei: " + e.getMessage());
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM donatii WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();

            System.out.println("Donatie stearsa din baza de date.");
        } catch (SQLException e) {
            System.out.println("Eroare la stergerea donatiei: " + e.getMessage());
        }
    }
}