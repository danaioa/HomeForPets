package repository;

import config.DatabaseConnection;
import model.Adoptator;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdoptatorRepository {

    private final Connection connection;

    public AdoptatorRepository() {
        connection = DatabaseConnection.getInstance().getConnection();
    }

    public void create(Adoptator adoptator) {
        String sql = "INSERT INTO adoptatori(nume, telefon, email, adresa, experienta, varsta, ocupatie, cnp, timp_liber) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, adoptator.getNume());
            statement.setString(2, adoptator.getTelefon());
            statement.setString(3, adoptator.getEmail());
            statement.setString(4, adoptator.getAdresa());
            statement.setBoolean(5, adoptator.isExperientaCuAnimale());
            statement.setInt(6, adoptator.getVarsta());
            statement.setString(7, adoptator.getOcupatie());
            statement.setString(8, adoptator.getCnp());
            statement.setString(9, adoptator.getTimpLiber());

            statement.executeUpdate();
            System.out.println("Adoptator salvat in baza de date.");
        } catch (SQLException e) {
            System.out.println("Eroare la salvarea adoptatorului: " + e.getMessage());
        }
    }

    public List<Adoptator> readAll() {
        List<Adoptator> adoptatori = new ArrayList<>();
        String sql = "SELECT * FROM adoptatori";

        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                Adoptator adoptator = new Adoptator(
                        resultSet.getInt("id"),
                        resultSet.getString("nume"),
                        resultSet.getString("telefon"),
                        resultSet.getString("email"),
                        resultSet.getString("adresa"),
                        resultSet.getBoolean("experienta"),
                        resultSet.getInt("varsta"),
                        resultSet.getString("ocupatie"),
                        resultSet.getString("cnp"),
                        resultSet.getString("timp_liber")
                );

                adoptatori.add(adoptator);
            }

        } catch (SQLException e) {
            System.out.println("Eroare la citirea adoptatorilor: " + e.getMessage());
        }

        return adoptatori;
    }

    public void update(Adoptator adoptator) {
        String sql = "UPDATE adoptatori SET nume = ?, telefon = ?, email = ?, adresa = ?, experienta = ?, " +
                "varsta = ?, ocupatie = ?, cnp = ?, timp_liber = ? WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, adoptator.getNume());
            statement.setString(2, adoptator.getTelefon());
            statement.setString(3, adoptator.getEmail());
            statement.setString(4, adoptator.getAdresa());
            statement.setBoolean(5, adoptator.isExperientaCuAnimale());
            statement.setInt(6, adoptator.getVarsta());
            statement.setString(7, adoptator.getOcupatie());
            statement.setString(8, adoptator.getCnp());
            statement.setString(9, adoptator.getTimpLiber());
            statement.setInt(10, adoptator.getId());

            statement.executeUpdate();
            System.out.println("Adoptator actualizat in baza de date.");
        } catch (SQLException e) {
            System.out.println("Eroare la actualizarea adoptatorului: " + e.getMessage());
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM adoptatori WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);

            statement.executeUpdate();
            System.out.println("Adoptator sters din baza de date.");
        } catch (SQLException e) {
            System.out.println("Eroare la stergerea adoptatorului: " + e.getMessage());
        }
    }

    public Adoptator findById(int id) {
        String sql = "SELECT * FROM adoptatori WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                return new Adoptator(
                        resultSet.getInt("id"),
                        resultSet.getString("nume"),
                        resultSet.getString("telefon"),
                        resultSet.getString("email"),
                        resultSet.getString("adresa"),
                        resultSet.getBoolean("experienta"),
                        resultSet.getInt("varsta"),
                        resultSet.getString("ocupatie"),
                        resultSet.getString("cnp"),
                        resultSet.getString("timp_liber")
                );
            }

        } catch (SQLException e) {
            System.out.println("Eroare la cautarea adoptatorului: " + e.getMessage());
        }

        return null;
    }
}