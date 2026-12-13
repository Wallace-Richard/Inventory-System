package inventory.system.repository;

import inventory.system.model.Category;
import inventory.system.model.Product;
import inventory.system.util.connection.ConnectionFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductRepository
{
    public static void save(Product product)
    {
        String sqlQuery = "INSERT INTO Products (name, price, category_id, quantity) VALUES (?, ?, ?, ?)";
        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(sqlQuery)) {

            statement.setString(1, product.getName());
            statement.setBigDecimal(2, product.getPrice());
            statement.setInt(3, product.getCategory().getId());
            statement.setInt(4, product.getQuantity());
            statement.executeUpdate();
        }
        catch (SQLException e) {
            throw new RuntimeException("Error to save the product", e);
        }
    }

    public static void update(Product product)
    {
        String sqlQuery = "UPDATE Products SET name = ?, price = ?, quantity = ? WHERE id = ?";

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(sqlQuery)) {

            statement.setString(1, product.getName());
            statement.setBigDecimal(2, product.getPrice());
            statement.setInt(3, product.getQuantity());
            statement.setInt(4, product.getId());
            statement.executeUpdate();
        }
        catch (SQLException e) {
            throw new RuntimeException("Error to update the product", e);
        }
    }

    public static void delete(Product product)
    {
        String sqlQuery = "DELETE FROM Products WHERE id = ?";

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(sqlQuery)) {

            statement.setInt(1, product.getId());
            statement.executeUpdate();
        }
        catch (SQLException e) {
            throw new RuntimeException("Error to delete the product", e);
        }
    }

    public static Optional<Product> findByName(String productName)
    {
        String sqlQuery = """
        SELECT p.id AS product_id,
               p.name AS product_name,
               p.price AS product_price,
               p.quantity AS product_quantity,
               c.id AS category_id,
               c.name AS category_name
        FROM Products p
        INNER JOIN Categories c ON p.category_id = c.id
        WHERE p.name = ? COLLATE NOCASE""";

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(sqlQuery)) {

            statement.setString(1, productName.trim());

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToProduct(rs));
                }
            }
        }
        catch (SQLException e) {
            throw new RuntimeException("Error to find the product by name", e);
        }
        return Optional.empty();
    }

    public static List<Product> findAllByCategory(Category category)
    {
        List<Product> allProductsByCategories = new ArrayList<>();

        String sqlQuery = "SELECT * FROM Products WHERE category_id = ?";

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(sqlQuery)) {

            statement.setInt(1, category.getId());

            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) {
                    Product product = new Product(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getBigDecimal("price"),
                            category,
                            rs.getInt("quantity")
                    );
                    allProductsByCategories.add(product);
                }
            }
            return allProductsByCategories;
        }
        catch (SQLException e) {
            throw new RuntimeException("Error to list all products by category", e);
        }
    }

    public static List<Product> findAll()
    {
        List<Product> allProducts = new ArrayList<>();
        String sqlQuery = """
            SELECT p.id AS product_id,
                   p.name AS product_name,
                   p.price AS product_price,
                   p.quantity AS product_quantity,
                   c.id AS category_id,
                   c.name AS category_name
            FROM Products p
            INNER JOIN Categories c ON p.category_id = c.id
        """;

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(sqlQuery);
             ResultSet rs = statement.executeQuery()) {

            while (rs.next()) {
                allProducts.add(mapResultSetToProduct(rs));
            }
            return allProducts;
        }
        catch (SQLException e) {
            throw new RuntimeException("Error to list all products", e);
        }
    }

    private static Product mapResultSetToProduct(ResultSet rs) throws SQLException
    {
        Category category = new Category(
                rs.getInt("category_id"),
                rs.getString("category_name")
        );

        return new Product(
                rs.getInt("product_id"),
                rs.getString("product_name"),
                rs.getBigDecimal("product_price"),
                category,
                rs.getInt("product_quantity")
        );
    }
}
