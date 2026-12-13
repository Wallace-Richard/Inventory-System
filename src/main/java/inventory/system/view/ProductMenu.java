package inventory.system.view;

import inventory.system.model.Product;
import inventory.system.repository.CategoryRepository;
import inventory.system.repository.ProductRepository;
import inventory.system.service.ProductService;
import inventory.system.util.Console;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class ProductMenu implements Menu
{
    private final Scanner input = new Scanner(System.in);
    private final HashMap<String, Runnable> optionsMap = new HashMap<>();

    {
        optionsMap.put("1", this::handleRegisterProduct);
        optionsMap.put("2", this::handleSearchProduct);
        optionsMap.put("3", this::handleUpdateProduct);
        optionsMap.put("4", this::handleDeleteProduct);
        optionsMap.put("5", this::handleShowAllProducts);
        optionsMap.put("0", () -> System.out.println("\nLeaving the product menu..."));
    }

    private void showHeader()
    {
        System.out.println("\n╔════════════════════════╗");
        System.out.println("║   Product Management   ║");
        System.out.println("╚════════════════════════╝\n");
    }

    private void showOptions()
    {
        System.out.println("[1] Register product");
        System.out.println("[2] Search product");
        System.out.println("[3] Update product");
        System.out.println("[4] Delete product");
        System.out.println("[5] All products");
        System.out.println("[0] Back");;
    }

    public void showMenu()
    {
        showHeader();
        showOptions();
    }

    public void runMenu()
    {
        String option;
        do {
            showMenu();

            option = input.nextLine();
            Runnable action = optionsMap.get(option);

            if (action != null) {
                action.run();
            }
            else System.out.println("ERROR: Invalid option!");
        }
        while (!option.equals("0"));
    }

    private void handleRegisterProduct()
    {
        try {
            String productName = Console.read("Name", str -> str, str -> !str.isBlank(), "Name cannot be empty");
            BigDecimal price = Console.read("Price", BigDecimal::new, prc -> prc.compareTo(BigDecimal.ZERO) > 0, "Price must be greater than 0");
            int quantity = Console.read("Quantity", Integer::parseInt, quant -> quant >= 0, "Quantity must be 0 or greater");
            String categoryName = Console.read("Category", str -> str, str -> !str.isBlank(), "Category cannot be empty");

            ProductService.registerProduct(productName, price, quantity, categoryName);
            System.out.println("Product registered successfully!");
        }
        catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private void handleSearchProduct()
    {
        try {
            String label = Console.read("Search by name or category?", str -> str, str -> str.equalsIgnoreCase("Name") || str.equalsIgnoreCase("Category"), "Invalid label search");

            if (label.equalsIgnoreCase("Name")) {
                String productName = Console.read("Product name", str -> str, str -> !str.isBlank(), "Product name cannot be empty");
                Product product = ProductService.searchByName(productName);
                System.out.println(product);
                System.out.println("Product search completed successfully!");
            }
            else {
                String categoryName = Console.read("Category", str -> str, str -> !str.isBlank(), "Category cannot be empty");
                List<Product> productsByCategory = ProductService.searchByCategory(categoryName);

                if (!productsByCategory.isEmpty()) {
                    productsByCategory.forEach(System.out::println);
                    System.out.println("Products search by category completed successfully!");
                }
                else {
                    System.out.println("No products found in this category");
                }
            }
        }
        catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private void handleUpdateProduct()
    {
        try {
            String productName = Console.read("Product name", str -> str, str -> !str.isBlank(), "Product name cannot be empty");
            String label = Console.read("Update name or price?", str -> str, str -> str.equalsIgnoreCase("Name") || str.equalsIgnoreCase("Price"), "Invalid label update");

            if (label.equalsIgnoreCase("Name")) {
                String newProductName = Console.read("New name", str -> str, str -> !str.isBlank(), "New name cannot be empty");
                ProductService.updateProductName(productName, newProductName);
                System.out.println("Product name updated successfully!");
            }
            else {
                BigDecimal price = Console.read("New price", BigDecimal::new, prc -> prc.compareTo(BigDecimal.ZERO) > 0, "Price must be greater than 0");
                ProductService.updateProductPrice(productName, price);
                System.out.println("Product price updated successfully!");
            }
        }
        catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private void handleDeleteProduct()
    {
        try {
            String productName = Console.read("Product name", str -> str, str -> !str.isBlank(), "Product name cannot be empty");
            ProductService.deleteProduct(productName);
            System.out.println("Product deleted successfully!");
        }
        catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private void handleShowAllProducts()
    {
        List<Product> allProducts = ProductService.getAllProducts();

        if (!allProducts.isEmpty()) {
            allProducts.forEach(System.out::println);
        }
        else {
            System.out.println("There are no products");
        }
    }
}
