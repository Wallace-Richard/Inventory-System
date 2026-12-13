package inventory.system.service;

import inventory.system.model.Category;
import inventory.system.model.Product;
import inventory.system.repository.CategoryRepository;
import inventory.system.repository.ProductRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;

public class ProductService
{
    public static void registerProduct(String name, BigDecimal price, int quantity, String categoryName)
    {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be empty");
        }
        if (ProductRepository.findByName(name).isPresent()) {
            throw new IllegalArgumentException("Product already exists!");
        }
        if (price == null || price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Price must be greater than 0");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }

        Category category = CategoryRepository.findByName(categoryName)
                .orElseThrow(() -> new NoSuchElementException("Category does not exist"));

        Product product = new Product(name, price, category, quantity);
        ProductRepository.save(product);
    }

    public static Product searchByName(String productName)
    {
        return ProductRepository.findByName(productName)
                .orElseThrow(() -> new NoSuchElementException("Product does not exist!"));
    }

    public static List<Product> searchByCategory(String categoryName)
    {
        Category category = CategoryRepository.findByName(categoryName)
                .orElseThrow(() -> new NoSuchElementException("Category does not exist"));

        return ProductRepository.findAllByCategory(category);
    }

    public static void updateProductName(String currentName, String newName)
    {
        Product product = searchByName(currentName);

        if (newName == null || newName.isBlank()) {
            throw new IllegalArgumentException("New product name cannot be empty");
        }
        if (ProductRepository.findByName(newName).isPresent()) {
            throw new IllegalArgumentException("Product already exists!");
        }

        product.setName(newName);
        ProductRepository.update(product);
    }

    public static void updateProductPrice(String productName, BigDecimal newPrice)
    {
        Product product = searchByName(productName);

        if (newPrice == null || newPrice.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Price must be greater than 0");
        }

        product.setPrice(newPrice);
        ProductRepository.update(product);
    }

    public static void deleteProduct(String productName)
    {
        Product product = searchByName(productName);
        ProductRepository.delete(product);
    }

    public static void addStock(String productName, int quantityToAdd)
    {
        if (quantityToAdd <= 0) {
            throw new IllegalArgumentException("The quantity to add must be greater than 0");
        }

        Product product = searchByName(productName);
        product.setQuantity(product.getQuantity() + quantityToAdd);
        ProductRepository.update(product);
    }

    public static void removeStock(String productName, int quantityToRemove)
    {
        if (quantityToRemove <= 0) {
            throw new IllegalArgumentException("The quantity to remove must be greater than 0");
        }

        Product product = searchByName(productName);
        int quantityAfterRemove = product.getQuantity() - quantityToRemove;

        if (quantityAfterRemove < 0) {
            throw new IllegalStateException("The quantity of the product cannot be less than 0");
        }

        product.setQuantity(quantityAfterRemove);
        ProductRepository.update(product);
    }

    public static List<Product> getAllProducts()
    {
        return ProductRepository.findAll();
    }
}
