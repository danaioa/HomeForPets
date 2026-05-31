package repository;

import config.DatabaseConnection;
import model.Consultatie;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ConsultatieRepository {

    private final Connection connection;

    public ConsultatieRepository() {
        connection = DatabaseConnection.getInstance().getConnection();
    }

    public void create(Consultatie consultatie) {
        String sql = "INSERT INTO consultatii(animal_id, veterinar_id, data_consultatie, diagnostic) VALUES (?, ?, ?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, consultatie.getAnimal().getId());
            statement.setInt(2, consultatie.getVeterinar().getId());
            statement.setString(3, consultatie.getDataConsultatie());
            statement.setString(4, consultatie.getDiagnostic());

            statement.executeUpdate();
            System.out.println("Consultatie salvata in baza de date.");
        } catch (SQLException e) {
            System.out.println("Eroare la salvarea consultatiei: " + e.getMessage());
        }
    }

    public List<Consultatie> readAll() {
        List<Consultatie> consultatii = new ArrayList<>();
        String sql = "SELECT * FROM consultatii";

        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                Consultatie consultatie = new Consultatie(
                        resultSet.getInt("id"),
                        null,
                        null,
                        resultSet.getString("data_consultatie"),
                        resultSet.getString("diagnostic")
                );

                consultatii.add(consultatie);
            }

        } catch (SQLException e) {
            System.out.println("Eroare la citirea consultatiilor: " + e.getMessage());
        }

        return consultatii;
    }

    public void update(Consultatie consultatie) {
        String sql = "UPDATE consultatii SET data_consultatie = ?, diagnostic = ? WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, consultatie.getDataConsultatie());
            statement.setString(2, consultatie.getDiagnostic());
            statement.setInt(3, consultatie.getId());

            statement.executeUpdate();
            System.out.println("Consultatie actualizata in baza de date.");
        } catch (SQLException e) {
            System.out.println("Eroare la actualizarea consultatiei: " + e.getMessage());
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM consultatii WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);

            statement.executeUpdate();
            System.out.println("Consultatie stearsa din baza de date.");
        } catch (SQLException e) {
            System.out.println("Eroare la stergerea consultatiei: " + e.getMessage());
        }
    }
}