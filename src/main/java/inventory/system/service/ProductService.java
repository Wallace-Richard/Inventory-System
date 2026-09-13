package inventory.system.service;

import inventory.system.model.Category;
import inventory.system.model.Product;
import inventory.system.repository.CategoryRepository;
import inventory.system.repository.ProductRepository;
import inventory.system.util.Console;
import inventory.system.util.IdGenerator;

import java.math.BigDecimal;
import java.util.List;

public class ProductService
{
    public static void registerProduct()
    {
        String productName = Console.read("Name", str -> str, str -> ProductRepository.findFileName(str).isEmpty(), "Product already exist!");
        BigDecimal price = Console.read("Price", BigDecimal::new, prc -> prc.compareTo(BigDecimal.ZERO) > 0, "Price must be greater than 0");
        Integer quantity = Console.read("Quantity", Integer::parseInt, quant -> quant >= 0, "Quantity must be greater than 0");
        String categoryName = Console.read("Category", String::toString, str -> CategoryRepository.findFileName(str).isPresent(), "Category does not exist");

        Category category = CategoryRepository.loadCategory(categoryName);
        Product product = new Product(IdGenerator.generateId("product"), productName, price, category, quantity);

        ProductRepository.saveProduct(product);
        System.out.println("Product registered successfully!");
    }

    public static void searchProduct()
    {
        String label = Console.read("Search by name or category?", str -> str, str -> str.equalsIgnoreCase("Name") || str.equalsIgnoreCase("Category"), "Invalid label search");

        if (label.equalsIgnoreCase("Name")) {
            String productName = Console.read("Product name", str -> str, str -> ProductRepository.findFileName(str).isPresent(), "Product does not exist!");
            System.out.println(ProductRepository.loadProduct(productName));
            System.out.println("Product search completed successfully!");
        }
        else {
            String categoryName = Console.read("Category", String::toString, str -> CategoryRepository.findFileName(str).isPresent(), "Category does not exist");

            List<Product> productsByCategory = ProductRepository.findProductByCategory(categoryName);

            productsByCategory.forEach(System.out::println);
            System.out.println("Products search by category completed successfully!");
        }
    }

    public static void updateProduct()
    {
        String label = Console.read("Update name or price?", str -> str, str -> str.equalsIgnoreCase("Name") || str.equalsIgnoreCase("Price"), "Invalid label update");
        String productName = Console.read("Product name", str -> str, str -> ProductRepository.findFileName(str).isPresent(), "Product does not exist!");
        Product product = ProductRepository.loadProduct(productName);

        if (label.equalsIgnoreCase("Name")) {
            String newProductName = Console.read("New name", str -> str, str -> ProductRepository.findFileName(str).isEmpty(), "Product already exist!");

            product.setName(newProductName);

            ProductRepository.updateProduct(product, productName);
            System.out.println("Product name updated successfully!");
        }
        else {
            BigDecimal price = Console.read("New price", BigDecimal::new, prc -> prc.compareTo(BigDecimal.ZERO) > 0, "Price must be greater than 0");

            product.setPrice(price);

            ProductRepository.updateProduct(product, productName);
            System.out.println("Product price updated successfully!");
        }
    }

    public static void deleteProduct()
    {
        String productName = Console.read("Product name", str -> str, str -> ProductRepository.findFileName(str).isPresent(), "Product does not exist!");

        ProductRepository.deleteProduct(productName);
        System.out.println("Product deleted successfully!");
    }

    public static void addStock()
    {
        String productName = Console.read("Product name", str -> str, str -> ProductRepository.findFileName(str).isPresent(), "Product does not exist!");
        Product product = ProductRepository.loadProduct(productName);

        Integer quantity = Console.read("Quantity to add", Integer::parseInt, quant -> quant > 0, "The quantity to add must be greater than 0");

        product.setQuantity(product.getQuantity() + quantity);

        ProductRepository.updateProduct(product, productName);
        System.out.println("Stock added successfully!");

    }

    public static void removeStock()
    {
        String productName = Console.read("Product name", str -> str, str -> ProductRepository.findFileName(str).isPresent(), "Product does not exist!");
        Product product = ProductRepository.loadProduct(productName);
        while (true) {
            Integer quantityToRemove = Console.read("Quantity to remove", Integer::parseInt, quant -> quant > 0, "The quantity to remove must be greater than 0");
            int quantityAfterRemove = product.getQuantity() - quantityToRemove;

            if (quantityAfterRemove >= 0){
                product.setQuantity(quantityAfterRemove);
                ProductRepository.updateProduct(product, productName);
                System.out.println("Stock removed successfully!");
                return;
            } else System.out.println("The quantity of the product cannot be less than 0");

        }
    }

    public static void showAllProducts()
    {
        List<Product> allProducts = ProductRepository.listAllProducts();

        allProducts.forEach(System.out::println);
        System.out.println("Product list displayed successfully!");
    }
}
