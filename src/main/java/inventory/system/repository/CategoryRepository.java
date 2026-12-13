package inventory.system.repository;

import inventory.system.model.Category;
import inventory.system.util.connection.ConnectionFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CategoryRepository
{
    public static void save(Category category)
    {
        String sqlQuery = "INSERT INTO Categories (name) VALUES (?) ";
        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(sqlQuery)) {

            statement.setString(1, category.getName());
            statement.executeUpdate();
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static Optional<Category> findByName(String categoryName)
    {
        String sqlQuery = "SELECT * FROM Categories WHERE name = ? COLLATE NOCASE";
        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(sqlQuery)) {

            statement.setString(1, categoryName.trim());

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new Category(rs.getInt("id"), rs.getString("name")));
                }
            }
        }
        catch (SQLException e) {
            throw new RuntimeException("Error to find the category by name", e);
        }
        return Optional.empty();
    }

    public static Optional<Category> findById(Integer id)
    {
        String sqlQuery = "SELECT * FROM Categories WHERE id = ?";
        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(sqlQuery)) {

            statement.setInt(1, id);

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new Category(rs.getInt("id"), rs.getString("name")));
                }
            }
        }
        catch (SQLException e) {
            throw new RuntimeException("Error to find the category by id", e);
        }
        return Optional.empty();
    }

    public static List<Category> findAll()
    {
        List<Category> allCategories = new ArrayList<>();
        String sqlQuery = "SELECT * FROM Categories";
        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(sqlQuery)) {

            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) {
                    allCategories.add(new Category(rs.getInt("id"), rs.getString("name")));
                }
            }
            return allCategories;
        }
        catch (SQLException e) {
            throw new RuntimeException("Error to list all categories", e);
        }
    }
}
