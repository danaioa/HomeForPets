package repository;

import config.DatabaseConnection;
import model.Programare;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProgramareRepository {

    private final Connection connection;

    public ProgramareRepository() {
        connection = DatabaseConnection.getInstance().getConnection();
    }

    public void create(Programare programare) {

        String sql = "INSERT INTO programari(animal_id, adoptator_id, data_programare, tip_programare) VALUES (?, ?, ?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, programare.getAnimal().getId());
            statement.setInt(2, programare.getAdoptator().getId());
            statement.setString(3, programare.getDataProgramare());
            statement.setString(4, programare.getTipProgramare());

            statement.executeUpdate();

            System.out.println("Programare salvata in baza de date.");

        } catch (SQLException e) {

            System.out.println("Eroare la salvarea programarii: " + e.getMessage());
        }
    }

    public List<Programare> readAll() {

        List<Programare> programari = new ArrayList<>();

        String sql = "SELECT * FROM programari";

        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {

                Programare programare = new Programare(
                        resultSet.getInt("id"),
                        null,
                        null,
                        resultSet.getString("data_programare"),
                        resultSet.getString("tip_programare")
                );

                programari.add(programare);
            }

        } catch (SQLException e) {

            System.out.println("Eroare la citirea programarilor: " + e.getMessage());
        }

        return programari;
    }

    public void update(Programare programare) {

        String sql = "UPDATE programari SET data_programare = ?, tip_programare = ? WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, programare.getDataProgramare());
            statement.setString(2, programare.getTipProgramare());
            statement.setInt(3, programare.getId());

            statement.executeUpdate();

            System.out.println("Programare actualizata in baza de date.");

        } catch (SQLException e) {

            System.out.println("Eroare la actualizarea programarii: " + e.getMessage());
        }
    }

    public void delete(int id) {

        String sql = "DELETE FROM programari WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            statement.executeUpdate();

            System.out.println("Programare stearsa din baza de date.");

        } catch (SQLException e) {

            System.out.println("Eroare la stergerea programarii: " + e.getMessage());
        }
    }
}