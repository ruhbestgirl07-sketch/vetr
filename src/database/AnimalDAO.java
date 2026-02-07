package database;

import vetclinic.Animal;
import vetclinic.Dog;
import vetclinic.Cat;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AnimalDAO {

    public Animal getAnimalById(int animalId) {
        String sql = "SELECT * FROM animal WHERE animal_id = ?";
        Connection connection = DatabaseConnection.getConnection();
        if (connection == null) return null;
        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, animalId);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                Animal animal = extractAnimalFromResultSet(resultSet);
                resultSet.close();
                statement.close();
                return animal;
            }
            resultSet.close();
            statement.close();
            System.out.println("No animal found with ID: " + animalId);
        } catch (SQLException e) {
            System.out.println("SELECT by ID failed: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
        return null;
    }


    public boolean updateDog(Dog dog) {
        String sql = "UPDATE animal SET name = ?, age = ?, owner_name = ?, breed = ?, is_trained = ? WHERE animal_id = ? AND species = 'Dog'";

        Connection connection = DatabaseConnection.getConnection();
        if (connection == null) return false;

        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, dog.getAnimalName());
            statement.setInt(2, dog.getAnimalAge());
            statement.setString(3, dog.getOwnerName());
            statement.setString(4, dog.getBreed());
            statement.setBoolean(5, dog.getIsTrained());
            statement.setInt(6, dog.getAnimalId());

            int rowsUpdated = statement.executeUpdate();
            statement.close();

            if (rowsUpdated > 0) {
                System.out.println("Dog updated: " + dog.getAnimalName());
                return true;
            } else {
                System.out.println("No dog found with ID: " + dog.getAnimalId());
            }

        } catch (SQLException e) {
            System.out.println("Update Dog failed: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
        return false;
    }

    public boolean updateCat(Cat cat) {
        String sql = "UPDATE animal SET name = ?, age = ?, owner_name = ?, fur_color = ?, is_indoor_cat = ? WHERE animal_id = ? AND species = 'Cat'";

        Connection connection = DatabaseConnection.getConnection();
        if (connection == null) return false;

        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, cat.getAnimalName());
            statement.setInt(2, cat.getAnimalAge());
            statement.setString(3, cat.getOwnerName());
            statement.setString(4, cat.getFurColor());
            statement.setBoolean(5, cat.getIsIndoorCat());
            statement.setInt(6, cat.getAnimalId());

            int rowsUpdated = statement.executeUpdate();
            statement.close();

            if (rowsUpdated > 0) {
                System.out.println("Cat updated: " + cat.getAnimalName());
                return true;
            } else {
                System.out.println("No cat found with ID: " + cat.getAnimalId());
            }

        } catch (SQLException e) {
            System.out.println("Update Cat failed: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
        return false;
    }

    public boolean deleteAnimal(int animalId) {
        String sql = "DELETE FROM animal WHERE animal_id = ?";

        Connection connection = DatabaseConnection.getConnection();
        if (connection == null) return false;

        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, animalId);

            int rowsDeleted = statement.executeUpdate();
            statement.close();

            if (rowsDeleted > 0) {
                System.out.println("Animal deleted (ID: " + animalId + ")");
                return true;
            } else {
                System.out.println("No animal found with ID: " + animalId);
            }

        } catch (SQLException e) {
            System.out.println("Delete failed: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
        return false;
    }

    public List<Animal> searchByName(String name) {
        List<Animal> animals = new ArrayList<>();
        String sql = "SELECT * FROM animal WHERE name ILIKE ? ORDER BY name";

        Connection connection = DatabaseConnection.getConnection();
        if (connection == null) return animals;

        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, "%" + name + "%");

            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                Animal animal = extractAnimalFromResultSet(resultSet);
                if (animal != null) animals.add(animal);
            }

            resultSet.close();
            statement.close();

            System.out.println("Found " + animals.size() + " animals matching '" + name + "'");

        } catch (SQLException e) {
            System.out.println("Search by name failed: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
        return animals;
    }

    public List<Animal> searchByAgeRange(int minAge, int maxAge) {
        List<Animal> animals = new ArrayList<>();
        String sql = "SELECT * FROM animal WHERE age BETWEEN ? AND ? ORDER BY age";

        Connection connection = DatabaseConnection.getConnection();
        if (connection == null) return animals;

        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, minAge);
            statement.setInt(2, maxAge);

            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                Animal animal = extractAnimalFromResultSet(resultSet);
                if (animal != null) animals.add(animal);
            }

            resultSet.close();
            statement.close();

            System.out.println("Found " + animals.size() + " animals aged " + minAge + "-" + maxAge);

        } catch (SQLException e) {
            System.out.println("Search by age range failed: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
        return animals;
    }

    private Animal extractAnimalFromResultSet(ResultSet resultSet) throws SQLException {
        int animalId = resultSet.getInt("animal_id");
        String name = resultSet.getString("name");
        int age = resultSet.getInt("age");
        String owner = resultSet.getString("owner_name");
        String species = resultSet.getString("species");

        if ("Dog".equalsIgnoreCase(species)) {
            String breed = resultSet.getString("breed");
            boolean isTrained = resultSet.getBoolean("is_trained");
            return new Dog(animalId, name, age, owner, breed, isTrained);

        } else if ("Cat".equalsIgnoreCase(species)) {
            String furColor = resultSet.getString("fur_color");
            boolean isIndoorCat = resultSet.getBoolean("is_indoor_cat");
            return new Cat(animalId, name, age, owner, furColor, isIndoorCat);
        }

        return null;
    }

    public void displayAllAnimals() {
        List<Animal> animals = getAllAnimals();

        System.out.println("\n========================================");
        System.out.println("   ALL ANIMALS FROM DATABASE");
        System.out.println("========================================");

        if (animals.isEmpty()) {
            System.out.println("No animals in database.");
        } else {
            for (int i = 0; i < animals.size(); i++) {
                Animal a = animals.get(i);
                System.out.println((i + 1) + ". " + a);
            }
        }
        System.out.println("========================================\n");
    }

    public boolean updateAnimal(Animal animal) {
        String sql = "UPDATE animal SET name = ?, age = ?, owner_name = ?, species = ? " +
                "WHERE animal_id = ?";

        Connection connection = DatabaseConnection.getConnection();
        if (connection == null) return false;

        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, animal.getAnimalName());
            statement.setInt(2, animal.getAnimalAge());
            statement.setString(3, animal.getOwnerName());
            statement.setString(4, animal.getAnimalType());
            statement.setInt(5, animal.getAnimalId());

            int rowsUpdated = statement.executeUpdate();
            statement.close();

            if (rowsUpdated > 0) {
                System.out.println("Animal updated: " + animal.getAnimalName());
                return true;
            } else {
                System.out.println("No animal found with ID: " + animal.getAnimalId());
            }

        } catch (SQLException e) {
            System.out.println("Update failed!");
            e.printStackTrace();
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
        return false;
    }

    public boolean insertAnimal(Animal animal) {
        String sql = "INSERT INTO animal (name, age, owner_name, species) VALUES (?, ?, ?, ?)";

        Connection connection = DatabaseConnection.getConnection();
        if (connection == null) return false;

        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, animal.getAnimalName());
            statement.setInt(2, animal.getAnimalAge());
            statement.setString(3, animal.getOwnerName());
            statement.setString(4, animal.getAnimalType());

            int rowsInserted = statement.executeUpdate();
            statement.close();

            if (rowsInserted > 0) {
                System.out.println("Animal inserted successfully!");
                return true;
            }

        } catch (SQLException e) {
            System.out.println("Insert failed: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
        return false;
    }

    public boolean insertDog(String name, int age, String owner, String breed, boolean isTrained) {
        String sql = "INSERT INTO animal (name, age, owner_name, species, breed, is_trained) VALUES (?, ?, ?, 'Dog', ?, ?)";

        Connection connection = DatabaseConnection.getConnection();
        if (connection == null) return false;

        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, name);
            statement.setInt(2, age);
            statement.setString(3, owner);
            statement.setString(4, breed);
            statement.setBoolean(5, isTrained);

            int rowsInserted = statement.executeUpdate();
            statement.close();

            if (rowsInserted > 0) {
                System.out.println("Dog inserted successfully!");
                return true;
            }

        } catch (SQLException e) {
            System.out.println("Insert Dog failed: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
        return false;
    }

    public boolean insertCat(String name, int age, String owner, String furColor, boolean isIndoorCat) {
        String sql = "INSERT INTO animal (name, age, owner_name, species, fur_color, is_indoor_cat) VALUES (?, ?, ?, 'Cat', ?, ?)";

        Connection connection = DatabaseConnection.getConnection();
        if (connection == null) return false;

        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, name);
            statement.setInt(2, age);
            statement.setString(3, owner);
            statement.setString(4, furColor);
            statement.setBoolean(5, isIndoorCat);

            int rowsInserted = statement.executeUpdate();
            statement.close();

            if (rowsInserted > 0) {
                System.out.println("Cat inserted successfully!");
                return true;
            }

        } catch (SQLException e) {
            System.out.println("Insert Cat failed: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
        return false;
    }

    public List<Animal> searchByMinAge(int minAge) {
        List<Animal> animals = new ArrayList<>();
        String sql = "SELECT * FROM animal WHERE age >= ? ORDER BY age";

        Connection connection = DatabaseConnection.getConnection();
        if (connection == null) return animals;

        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, minAge);

            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                Animal animal = extractAnimalFromResultSet(resultSet);
                if (animal != null) animals.add(animal);
            }

            resultSet.close();
            statement.close();

            System.out.println("Found " + animals.size() + " animals aged " + minAge + "+");

        } catch (SQLException e) {
            System.out.println("Search by minimum age failed: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
        return animals;
    }

    public List<Animal> getAllAnimals() {
        List<Animal> animals = new ArrayList<>();
        String sql = "SELECT * FROM animal ORDER BY animal_id";
        Connection connection = DatabaseConnection.getConnection();
        if (connection == null) return animals;
        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                Animal animal = extractAnimalFromResultSet(resultSet);
                if (animal != null) {
                    animals.add(animal);
                }
            }
            resultSet.close();
            statement.close();
            System.out.println("Retrieved " + animals.size() + " animals from database");
        } catch (SQLException e) {
            System.out.println("SELECT all failed: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
        return animals;
    }
}