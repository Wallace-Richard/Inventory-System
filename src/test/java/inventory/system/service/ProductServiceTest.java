package inventory.system.service;

import inventory.system.model.Category;
import inventory.system.model.Product;
import inventory.system.repository.CategoryRepository;
import inventory.system.repository.ProductRepository;
import inventory.system.util.connection.ConnectionFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

@SuppressWarnings("SqlWithoutWhere")
class ProductServiceTest
{
    @BeforeEach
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
            throw new RuntimeException("Error clearing the database", e);
        }
    }

    @Test
    void shouldRegisterProductSuccessfully()
    {
        CategoryRepository.save(new Category("Electronics"));

        ProductService.registerProduct("Keyboard", BigDecimal.valueOf(150.00), 10, "Electronics");

        Product saved = ProductService.searchByName("Keyboard");
        assertEquals("Keyboard", saved.getName());
        assertEquals(0, BigDecimal.valueOf(150.00).compareTo(saved.getPrice()));
        assertEquals(10, saved.getQuantity());
        assertEquals("Electronics", saved.getCategory().getName());
    }

    @Test
    void shouldThrowExceptionWhenRegisteringProductWithEmptyOrNullName()
    {
        CategoryRepository.save(new Category("Electronics"));

        assertThrows(IllegalArgumentException.class, () ->
                ProductService.registerProduct("", BigDecimal.valueOf(150.00), 10, "Electronics"));

        assertThrows(IllegalArgumentException.class, () ->
                ProductService.registerProduct(null, BigDecimal.valueOf(150.00), 10, "Electronics"));
    }

    @Test
    void shouldThrowExceptionWhenRegisteringDuplicateProduct()
    {
        CategoryRepository.save(new Category("Electronics"));
        ProductService.registerProduct("Keyboard", BigDecimal.valueOf(150.00), 10, "Electronics");

        assertThrows(IllegalArgumentException.class, () ->
                ProductService.registerProduct("Keyboard", BigDecimal.valueOf(200.00), 5, "Electronics"));
    }

    @Test
    void shouldThrowExceptionWhenRegisteringProductWithInvalidPrice()
    {
        CategoryRepository.save(new Category("Electronics"));

        assertThrows(IllegalArgumentException.class, () ->
                ProductService.registerProduct("Keyboard", BigDecimal.ZERO, 10, "Electronics"));

        assertThrows(IllegalArgumentException.class, () ->
                ProductService.registerProduct("Mouse", BigDecimal.valueOf(-10.00), 10, "Electronics"));

        assertThrows(IllegalArgumentException.class, () ->
                ProductService.registerProduct("Monitor", null, 10, "Electronics"));
    }

    @Test
    void shouldThrowExceptionWhenRegisteringProductWithNegativeQuantity()
    {
        CategoryRepository.save(new Category("Electronics"));

        assertThrows(IllegalArgumentException.class, () ->
                ProductService.registerProduct("Mouse", BigDecimal.valueOf(50.00), -1, "Electronics"));
    }

    @Test
    void shouldThrowExceptionWhenRegisteringProductWithNonExistentCategory()
    {
        assertThrows(NoSuchElementException.class, () ->
                ProductService.registerProduct("Keyboard", BigDecimal.valueOf(150.00), 10, "NonExistent"));
    }

    // ==================== SEARCH PRODUCT ====================

    @Test
    void shouldSearchProductByNameSuccessfully()
    {
        CategoryRepository.save(new Category("Electronics"));
        ProductService.registerProduct("Keyboard", BigDecimal.valueOf(150.00), 10, "Electronics");

        Product found = ProductService.searchByName("Keyboard");

        assertNotNull(found);
        assertEquals("Keyboard", found.getName());
    }

    @Test
    void shouldThrowExceptionWhenSearchingNonExistentProductByName()
    {
        assertThrows(NoSuchElementException.class, () ->
                ProductService.searchByName("GhostProduct"));
    }

    @Test
    void shouldSearchProductsByCategorySuccessfully()
    {
        CategoryRepository.save(new Category("Electronics"));
        ProductService.registerProduct("Keyboard", BigDecimal.valueOf(150.00), 10, "Electronics");
        ProductService.registerProduct("Mouse", BigDecimal.valueOf(80.00), 15, "Electronics");

        List<Product> products = ProductService.searchByCategory("Electronics");

        assertEquals(2, products.size());
    }

    @Test
    void shouldReturnEmptyListWhenCategoryHasNoProducts()
    {
        CategoryRepository.save(new Category("EmptyCategory"));

        List<Product> products = ProductService.searchByCategory("EmptyCategory");

        assertTrue(products.isEmpty());
    }

    @Test
    void shouldThrowExceptionWhenSearchingByNonExistentCategory()
    {
        assertThrows(NoSuchElementException.class, () ->
                ProductService.searchByCategory("NonExistentCategory"));
    }

    // ==================== UPDATE PRODUCT ====================

    @Test
    void shouldUpdateProductNameSuccessfully()
    {
        CategoryRepository.save(new Category("Electronics"));
        ProductService.registerProduct("Keyboard", BigDecimal.valueOf(150.00), 10, "Electronics");

        ProductService.updateProductName("Keyboard", "Mechanical Keyboard");

        assertTrue(ProductRepository.findByName("Keyboard").isEmpty());
        assertTrue(ProductRepository.findByName("Mechanical Keyboard").isPresent());
    }

    @Test
    void shouldThrowExceptionWhenUpdatingNameOfNonExistentProduct()
    {
        assertThrows(NoSuchElementException.class, () ->
                ProductService.updateProductName("Ghost", "NewName"));
    }

    @Test
    void shouldThrowExceptionWhenUpdatingToEmptyOrDuplicateName()
    {
        CategoryRepository.save(new Category("Electronics"));
        ProductService.registerProduct("Keyboard", BigDecimal.valueOf(150.00), 10, "Electronics");
        ProductService.registerProduct("Mouse", BigDecimal.valueOf(80.00), 15, "Electronics");

        assertThrows(IllegalArgumentException.class, () ->
                ProductService.updateProductName("Keyboard", ""));

        assertThrows(IllegalArgumentException.class, () ->
                ProductService.updateProductName("Keyboard", "Mouse"));
    }

    @Test
    void shouldUpdateProductPriceSuccessfully()
    {
        CategoryRepository.save(new Category("Electronics"));
        ProductService.registerProduct("Keyboard", BigDecimal.valueOf(150.00), 10, "Electronics");

        ProductService.updateProductPrice("Keyboard", BigDecimal.valueOf(199.90));

        Product updated = ProductService.searchByName("Keyboard");
        assertEquals(0, BigDecimal.valueOf(199.90).compareTo(updated.getPrice()));
    }

    @Test
    void shouldThrowExceptionWhenUpdatingPriceOfNonExistentProduct()
    {
        assertThrows(NoSuchElementException.class, () ->
                ProductService.updateProductPrice("Ghost", BigDecimal.valueOf(100.00)));
    }

    @Test
    void shouldThrowExceptionWhenUpdatingToInvalidPrice()
    {
        CategoryRepository.save(new Category("Electronics"));
        ProductService.registerProduct("Keyboard", BigDecimal.valueOf(150.00), 10, "Electronics");

        assertThrows(IllegalArgumentException.class, () ->
                ProductService.updateProductPrice("Keyboard", BigDecimal.ZERO));

        assertThrows(IllegalArgumentException.class, () ->
                ProductService.updateProductPrice("Keyboard", BigDecimal.valueOf(-50.00)));
    }

    // ==================== DELETE PRODUCT ====================

    @Test
    void shouldDeleteProductSuccessfully()
    {
        CategoryRepository.save(new Category("Electronics"));
        ProductService.registerProduct("Keyboard", BigDecimal.valueOf(150.00), 10, "Electronics");

        ProductService.deleteProduct("Keyboard");

        assertTrue(ProductRepository.findByName("Keyboard").isEmpty());
    }

    @Test
    void shouldThrowExceptionWhenDeletingNonExistentProduct()
    {
        assertThrows(NoSuchElementException.class, () ->
                ProductService.deleteProduct("Ghost"));
    }

    // ==================== STOCK MANAGEMENT ====================

    @Test
    void shouldAddStockSuccessfully()
    {
        CategoryRepository.save(new Category("Electronics"));
        ProductService.registerProduct("Keyboard", BigDecimal.valueOf(150.00), 10, "Electronics");

        ProductService.addStock("Keyboard", 5);

        Product updated = ProductService.searchByName("Keyboard");
        assertEquals(15, updated.getQuantity());
    }

    @Test
    void shouldThrowExceptionWhenAddingStockToNonExistentProduct()
    {
        assertThrows(NoSuchElementException.class, () ->
                ProductService.addStock("Ghost", 5));
    }

    @Test
    void shouldThrowExceptionWhenAddingZeroOrNegativeStock()
    {
        CategoryRepository.save(new Category("Electronics"));
        ProductService.registerProduct("Keyboard", BigDecimal.valueOf(150.00), 10, "Electronics");

        assertThrows(IllegalArgumentException.class, () ->
                ProductService.addStock("Keyboard", 0));

        assertThrows(IllegalArgumentException.class, () ->
                ProductService.addStock("Keyboard", -3));
    }

    @Test
    void shouldRemoveStockSuccessfully()
    {
        CategoryRepository.save(new Category("Electronics"));
        ProductService.registerProduct("Keyboard", BigDecimal.valueOf(150.00), 10, "Electronics");

        ProductService.removeStock("Keyboard", 4);

        Product updated = ProductService.searchByName("Keyboard");
        assertEquals(6, updated.getQuantity());
    }

    @Test
    void shouldThrowExceptionWhenRemovingStockFromNonExistentProduct()
    {
        assertThrows(NoSuchElementException.class, () ->
                ProductService.removeStock("Ghost", 5));
    }

    @Test
    void shouldThrowExceptionWhenRemovingZeroOrNegativeStock()
    {
        CategoryRepository.save(new Category("Electronics"));
        ProductService.registerProduct("Keyboard", BigDecimal.valueOf(150.00), 10, "Electronics");

        assertThrows(IllegalArgumentException.class, () ->
                ProductService.removeStock("Keyboard", 0));

        assertThrows(IllegalArgumentException.class, () ->
                ProductService.removeStock("Keyboard", -2));
    }

    @Test
    void shouldThrowExceptionWhenRemovingMoreStockThanAvailable()
    {
        CategoryRepository.save(new Category("Electronics"));
        ProductService.registerProduct("Keyboard", BigDecimal.valueOf(150.00), 10, "Electronics");

        assertThrows(IllegalStateException.class, () ->
                ProductService.removeStock("Keyboard", 15));
    }

    // ==================== GET ALL PRODUCTS ====================

    @Test
    void shouldReturnAllProductsSuccessfully()
    {
        CategoryRepository.save(new Category("Electronics"));
        ProductService.registerProduct("Keyboard", BigDecimal.valueOf(150.00), 10, "Electronics");
        ProductService.registerProduct("Mouse", BigDecimal.valueOf(80.00), 15, "Electronics");

        List<Product> all = ProductService.getAllProducts();

        assertEquals(2, all.size());
    }

    @Test
    void shouldReturnEmptyListWhenNoProductsAreRegistered()
    {
        List<Product> all = ProductService.getAllProducts();

        assertTrue(all.isEmpty());
    }
}