package inventory.system.repository;

import inventory.system.model.Category;
import inventory.system.util.connection.ConnectionFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class CategoryRepositoryTest
{
    @SuppressWarnings("SqlWithoutWhere")
    @AfterEach
    void deleteAllCategories() {
        String sql = "DELETE FROM Categories";

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error clearing the table after testing", e);
        }
    }

    @Test
    void shouldSaveCategorySuccessfully()
    {
        Category category = new Category("CategoryTest");
        CategoryRepository.save(category);

        Category savedCategory = CategoryRepository.findByName("CategoryTest")
                .orElseThrow(() -> new AssertionError("Category should have been saved for this test"));

        assertEquals("CategoryTest",savedCategory.getName());
    }

    @Test
    void shouldReturnEmptyWhenCategoryNotFound()
    {
        Optional<Category> optionalCategory = CategoryRepository.findByName("NotExist");
        assertTrue(optionalCategory.isEmpty(), "Optional category should be empty");
    }

    @Test
    void shouldReturnListAllCategoriesSuccessfully()
    {
        Category category1 = new Category("CategoryTest1");
        Category category2 = new Category("CategoryTest2");
        CategoryRepository.save(category1);
        CategoryRepository.save(category2);

        List<Category> categories = CategoryRepository.findAll();

        assertFalse(categories.isEmpty(), "The list shouldn't be empty");
        assertEquals(2, categories.size());
    }

    @Test
    void shouldReturnEmptyListWhenNoCategoriesExist() {
        List<Category> categories = CategoryRepository.findAll();

        assertTrue(categories.isEmpty(), "The list should be empty");
    }
}