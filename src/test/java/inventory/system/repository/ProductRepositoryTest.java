package inventory.system.repository;

import inventory.system.model.Category;
import inventory.system.model.Product;
import inventory.system.util.connection.ConnectionFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SuppressWarnings("SqlWithoutWhere")
class ProductRepositoryTest
{
    @AfterEach
    void clearDatabase()
    {
        String deleteProducts = "DELETE FROM products";
        String deleteCategories = "DELETE FROM categories";

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement stmtProducts = connection.prepareStatement(deleteProducts);
             PreparedStatement stmtCategories = connection.prepareStatement(deleteCategories)) {

            stmtProducts.executeUpdate();
            stmtCategories.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error clearing the database after testing", e);
        }
    }

    @Test
    void shouldSaveProductSuccessfully()
    {
        Category category = new Category("CategoryTest");
        CategoryRepository.save(category);
        Category savedCategory = CategoryRepository.findByName(category.getName())
                .orElseThrow(() -> new AssertionError("Category should have been saved for this test"));

        Product product = new Product("ProductTest", BigDecimal.valueOf(100.00), savedCategory, 10);

        ProductRepository.save(product);

        Optional<Product> savedProduct = ProductRepository.findByName(product.getName());

        assertTrue(savedProduct.isPresent(), "Optional should contain a product");
        assertEquals("ProductTest", savedProduct.get().getName());
    }

    @Test
    void shouldUpdateProductSuccessfully()
    {
        Category category = new Category("CategoryTest");
        CategoryRepository.save(category);
        Category savedCategory = CategoryRepository.findByName(category.getName())
                .orElseThrow(() -> new AssertionError("Category should have been saved for this test"));

        Product product = new Product("ProductTest", BigDecimal.valueOf(100.00), savedCategory, 10);

        ProductRepository.save(product);

        Product savedProduct = ProductRepository.findByName(product.getName())
                .orElseThrow(() -> new AssertionError("Product should have been saved for this test"));

        assertEquals("ProductTest", savedProduct.getName());

        savedProduct.setName("UpdatedName");
        savedProduct.setPrice(BigDecimal.valueOf(250.50));
        savedProduct.setQuantity(25);

        ProductRepository.update(savedProduct);

        Product updatedProduct = ProductRepository.findByName("UpdatedName")
                .orElseThrow(() -> new AssertionError("Product should have been saved for this test"));

        assertEquals("UpdatedName", updatedProduct.getName());
        assertEquals(0, BigDecimal.valueOf(250.50).compareTo(updatedProduct.getPrice()));
        assertEquals(25, updatedProduct.getQuantity());
    }

    @Test
    void shouldDeleteProductSuccessfully()
    {
        Category category = new Category("CategoryTest");
        CategoryRepository.save(category);
        Category savedCategory = CategoryRepository.findByName(category.getName())
                .orElseThrow(() -> new AssertionError("Category should have been saved for this test"));

        Product product = new Product("ProductTest", BigDecimal.valueOf(100.00), savedCategory, 10);

        ProductRepository.save(product);

        Optional<Product> savedProduct = ProductRepository.findByName(product.getName());

        assertTrue(savedProduct.isPresent(), "Optional should contain a product");

        ProductRepository.delete(savedProduct.get());

        Optional<Product> deletedProduct = ProductRepository.findByName(product.getName());

        assertFalse(deletedProduct.isPresent(), "Optional not should contain a product");
    }

    @Test
    void shouldThrowExceptionWhenSavingProductWithNullCategoryId()
    {
        Category category = new Category("CategoryTest");

        Product product = new Product("ProductTest", BigDecimal.valueOf(100.00), category, 10);

        assertThrows(RuntimeException.class, () ->
                ProductRepository.save(product));
    }
    @Test
    void shouldNotUpdateAnyProductWhenIdDoesNotExist()
    {
        Category category = new Category("CategoryTest");
        CategoryRepository.save(category);
        Category savedCategory = CategoryRepository.findByName("CategoryTest")
                .orElseThrow(() -> new AssertionError("Category should have been saved"));

        Product existingProduct = new Product("RealProduct", BigDecimal.valueOf(100.00), savedCategory, 10);
        ProductRepository.save(existingProduct);

        Product nonExistentProduct = new Product(999, "GhostProduct", BigDecimal.valueOf(500.00), savedCategory, 50);

        assertDoesNotThrow(() -> ProductRepository.update(nonExistentProduct));

        assertTrue(ProductRepository.findByName("GhostProduct").isEmpty(), "Non-existent product should not be in database");

        Product unchangedProduct = ProductRepository.findByName("RealProduct")
                .orElseThrow(() -> new AssertionError("RealProduct should still exist"));
        assertEquals(0, BigDecimal.valueOf(100.00).compareTo(unchangedProduct.getPrice()));
        assertEquals(10, unchangedProduct.getQuantity());
    }

    @Test
    void shouldNotDeleteAnyProductWhenIdDoesNotExist()
    {
        Category category = new Category("CategoryTest");
        CategoryRepository.save(category);
        Category savedCategory = CategoryRepository.findByName("CategoryTest")
                .orElseThrow(() -> new AssertionError("Category should have been saved"));

        Product existingProduct = new Product("RealProduct", BigDecimal.valueOf(100.00), savedCategory, 10);
        ProductRepository.save(existingProduct);

        Product nonExistentProduct = new Product(999, "GhostProduct", BigDecimal.valueOf(500.00), savedCategory, 50);

        assertDoesNotThrow(() -> ProductRepository.delete(nonExistentProduct));

        assertTrue(ProductRepository.findByName("GhostProduct").isEmpty(), "Non-existent product should not be in database");

        Product unchangedProduct = ProductRepository.findByName("RealProduct")
                .orElseThrow(() -> new AssertionError("RealProduct should still exist"));
        assertEquals(0, BigDecimal.valueOf(100.00).compareTo(unchangedProduct.getPrice()));
        assertEquals(10, unchangedProduct.getQuantity());
    }


    @Test
    void shouldThrowExceptionWhenSavingProductWithNonExistentCategory()
    {
        Category category = new Category(999, "CategoryTest");

        Product product = new Product("ProductTest", BigDecimal.valueOf(100.00), category, 10);

        assertThrows(RuntimeException.class, () ->
                ProductRepository.save(product));
    }

    @Test
    void shouldReturnAllProductsSuccessfully()
    {
        Category category1 = new Category("CategoryTest1");
        Category category2 = new Category("CategoryTest2");

        CategoryRepository.save(category1);
        CategoryRepository.save(category2);

        Category savedCategory1 = CategoryRepository.findByName(category1.getName())
                .orElseThrow(() -> new AssertionError("Category should have been saved for this test"));

        Category savedCategory2 = CategoryRepository.findByName(category2.getName())
                .orElseThrow(() -> new AssertionError("Category should have been saved for this test"));

        Product product1 = new Product("ProductTest1", BigDecimal.valueOf(100.00), savedCategory1, 10);
        Product product2 = new Product("ProductTest2", BigDecimal.valueOf(100.00), savedCategory2, 10);

        ProductRepository.save(product1);
        ProductRepository.save(product2);

        List<Product> allProducts = ProductRepository.findAll();

        assertFalse(allProducts.isEmpty(), "The list shouldn't be empty");
        assertEquals(2, allProducts.size());
    }

    @Test
    void shouldReturnEmptyListWhenNoProductsExist()
    {
        List<Product> allProducts = ProductRepository.findAll();

        assertTrue(allProducts.isEmpty(), "The list should be empty");
    }

    @Test
    void shouldFindProductByNameIgnoringCaseAndSpaces()
    {
        Category category = new Category("CategoryTest");
        CategoryRepository.save(category);
        Category savedCategory = CategoryRepository.findByName(category.getName())
                .orElseThrow(() -> new AssertionError("Category should have been saved for this test"));

        Product product = new Product("ProductTest", BigDecimal.valueOf(100.00), savedCategory, 10);

        ProductRepository.save(product);

        Optional<Product> savedProduct = ProductRepository.findByName(" PRODUCTTEST ");

        assertTrue(savedProduct.isPresent(), "Optional should contain a product");
        assertEquals("ProductTest", savedProduct.get().getName());
    }

    @Test
    void shouldReturnEmptyWhenProductNotFound()
    {
        Optional<Product> optionalProduct = ProductRepository.findByName("NotExist");
        assertTrue(optionalProduct.isEmpty(), "Optional product should be empty");
    }

    @Test
    void shouldReturnAllProductsByCategorySuccessfully()
    {
        Category category = new Category("CategoryTest");
        CategoryRepository.save(category);
        Category savedCategory = CategoryRepository.findByName(category.getName())
                .orElseThrow(() -> new AssertionError("Category should have been saved for this test"));

        Product product1 = new Product("ProductTest1", BigDecimal.valueOf(100.00), savedCategory, 10);
        Product product2 = new Product("ProductTest2", BigDecimal.valueOf(150.00), savedCategory, 15);

        ProductRepository.save(product1);
        ProductRepository.save(product2);

        List<Product> allProductsByCategory = ProductRepository.findAllByCategory(savedCategory);

        assertFalse(allProductsByCategory.isEmpty(), "The list shouldn't be empty");
        assertEquals(2, allProductsByCategory.size());
    }

    @Test
    void shouldReturnEmptyListWhenNoProductsExistInCategory()
    {
        Category category = new Category("CategoryTest");
        CategoryRepository.save(category);

        Category savedCategory = CategoryRepository.findByName(category.getName()).orElseThrow(() -> new AssertionError("Category should have been saved for this test"));

        List<Product> allProductsByCategory = ProductRepository.findAllByCategory(savedCategory);

        assertTrue(allProductsByCategory.isEmpty(), "The list should be empty");
    }

    @Test
    void shouldThrowExceptionWhenCategoryIsNull()
    {
        Category category = new Category(null, null);
        assertThrows(RuntimeException.class, () ->
                ProductRepository.findAllByCategory(category));
    }

    @Test
    void shouldReturnEmptyListWhenCategoryDoesNotExist()
    {
        Category category = new Category(999, "Test");

        List<Product> products = ProductRepository.findAllByCategory(category);

        assertTrue(products.isEmpty(), "Should return an empty list when category ID does not exist");
    }
}