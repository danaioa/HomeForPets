package repository;

import config.DatabaseConnection;
import model.Animal;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AnimalRepository {

    private final Connection connection;

    public AnimalRepository() {
        connection = DatabaseConnection.getInstance().getConnection();
    }

    public void create(Animal animal) {
        String sql = "INSERT INTO animale(nume, specie, rasa, varsta, sex, disponibil, stare_sanatate) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, animal.getNume());
            statement.setString(2, animal.getSpecie());
            statement.setString(3, animal.getRasa());
            statement.setInt(4, animal.getVarsta());
            statement.setString(5, animal.getSex());
            statement.setBoolean(6, animal.isDisponibilPentruAdoptie());
            statement.setString(7, animal.getStareSanatate());

            statement.executeUpdate();
            System.out.println("Animal salvat in baza de date.");
        } catch (SQLException e) {
            System.out.println("Eroare la salvarea animalului: " + e.getMessage());
        }
    }

    public List<Animal> readAll() {
        List<Animal> animale = new ArrayList<>();
        String sql = "SELECT * FROM animale";

        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                Animal animal = new Animal(
                        resultSet.getInt("id"),
                        resultSet.getString("nume"),
                        resultSet.getString("specie"),
                        resultSet.getString("rasa"),
                        resultSet.getInt("varsta"),
                        resultSet.getString("sex"),
                        resultSet.getBoolean("disponibil"),
                        resultSet.getString("stare_sanatate")
                );

                animale.add(animal);
            }

        } catch (SQLException e) {
            System.out.println("Eroare la citirea animalelor: " + e.getMessage());
        }

        return animale;
    }

    public void update(Animal animal) {
        String sql = "UPDATE animale SET nume = ?, specie = ?, rasa = ?, varsta = ?, sex = ?, disponibil = ?, stare_sanatate = ? WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, animal.getNume());
            statement.setString(2, animal.getSpecie());
            statement.setString(3, animal.getRasa());
            statement.setInt(4, animal.getVarsta());
            statement.setString(5, animal.getSex());
            statement.setBoolean(6, animal.isDisponibilPentruAdoptie());
            statement.setString(7, animal.getStareSanatate());
            statement.setInt(8, animal.getId());

            statement.executeUpdate();
            System.out.println("Animal actualizat in baza de date.");
        } catch (SQLException e) {
            System.out.println("Eroare la actualizarea animalului: " + e.getMessage());
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM animale WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);

            statement.executeUpdate();
            System.out.println("Animal sters din baza de date.");
        } catch (SQLException e) {
            System.out.println("Eroare la stergerea animalului: " + e.getMessage());
        }
    }

    public Animal findById(int id) {
        String sql = "SELECT * FROM animale WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                return new Animal(
                        resultSet.getInt("id"),
                        resultSet.getString("nume"),
                        resultSet.getString("specie"),
                        resultSet.getString("rasa"),
                        resultSet.getInt("varsta"),
                        resultSet.getString("sex"),
                        resultSet.getBoolean("disponibil"),
                        resultSet.getString("stare_sanatate")
                );
            }

        } catch (SQLException e) {
            System.out.println("Eroare la cautarea animalului: " + e.getMessage());
        }

        return null;
    }
}