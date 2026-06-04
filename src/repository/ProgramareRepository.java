package repository;

import config.DatabaseConnection;
import model.Adoptator;
import model.Animal;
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

        String sql = "SELECT p.id, p.data_programare, p.tip_programare, " +
                "a.id AS animal_id, a.nume AS animal_nume, a.specie, a.rasa, a.varsta, a.sex, a.disponibil, a.stare_sanatate, " +
                "ad.id AS adoptator_id, ad.nume AS adoptator_nume " +
                "FROM programari p " +
                "JOIN animale a ON p.animal_id = a.id " +
                "JOIN adoptatori ad ON p.adoptator_id = ad.id";

        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                Animal animal = new Animal(
                        resultSet.getInt("animal_id"),
                        resultSet.getString("animal_nume"),
                        resultSet.getString("specie"),
                        resultSet.getString("rasa"),
                        resultSet.getInt("varsta"),
                        resultSet.getString("sex"),
                        resultSet.getBoolean("disponibil"),
                        resultSet.getString("stare_sanatate")
                );

                Adoptator adoptator = new Adoptator();
                adoptator.setId(resultSet.getInt("adoptator_id"));
                adoptator.setNume(resultSet.getString("adoptator_nume"));

                Programare programare = new Programare(
                        resultSet.getInt("id"),
                        animal,
                        adoptator,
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

    public List<Programare> readByAdoptatorId(int adoptatorId) {
        List<Programare> programari = new ArrayList<>();

        String sql = "SELECT p.id, p.data_programare, p.tip_programare, " +
                "a.id AS animal_id, a.nume AS animal_nume, a.specie, a.rasa, a.varsta, a.sex, a.disponibil, a.stare_sanatate, " +
                "ad.id AS adoptator_id, ad.nume AS adoptator_nume " +
                "FROM programari p " +
                "JOIN animale a ON p.animal_id = a.id " +
                "JOIN adoptatori ad ON p.adoptator_id = ad.id " +
                "WHERE p.adoptator_id = ? " +
                "ORDER BY p.data_programare ASC, p.tip_programare ASC";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, adoptatorId);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                Animal animal = new Animal(
                        resultSet.getInt("animal_id"),
                        resultSet.getString("animal_nume"),
                        resultSet.getString("specie"),
                        resultSet.getString("rasa"),
                        resultSet.getInt("varsta"),
                        resultSet.getString("sex"),
                        resultSet.getBoolean("disponibil"),
                        resultSet.getString("stare_sanatate")
                );

                Adoptator adoptator = new Adoptator();
                adoptator.setId(resultSet.getInt("adoptator_id"));
                adoptator.setNume(resultSet.getString("adoptator_nume"));

                Programare programare = new Programare(
                        resultSet.getInt("id"),
                        animal,
                        adoptator,
                        resultSet.getString("data_programare"),
                        resultSet.getString("tip_programare")
                );

                programari.add(programare);
            }

        } catch (SQLException e) {
            System.out.println("Eroare la citirea programarilor adoptatorului: " + e.getMessage());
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

    public boolean existaProgramare(int animalId, String dataProgramare, String tipProgramare) {
        String sql = "SELECT COUNT(*) FROM programari " +
                "WHERE animal_id = ? AND data_programare = ? AND tip_programare = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, animalId);
            statement.setString(2, dataProgramare);
            statement.setString(3, tipProgramare);

            ResultSet rs = statement.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            System.out.println("Eroare la verificarea programarii: " + e.getMessage());
        }

        return false;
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