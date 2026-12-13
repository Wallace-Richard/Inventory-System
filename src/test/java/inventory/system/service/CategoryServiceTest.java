package inventory.system.service;

import inventory.system.model.Category;
import inventory.system.repository.CategoryRepository;
import inventory.system.util.connection.ConnectionFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class CategoryServiceTest
{
    @AfterEach
    void deleteAllCategories() {
        String sql = "DELETE FROM categories";

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error clearing the table after testing", e);
        }
    }

    @Test
    void shouldRegisterCategorySuccessfully()
    {
        CategoryService.registerCategory("Test");

        Optional<Category> savedCategory = CategoryRepository.findByName("Test");

        assertTrue(savedCategory.isPresent(), "Optional should contain a category");
        assertEquals("Test", savedCategory.get().getName(), "The category name should match");
    }
}