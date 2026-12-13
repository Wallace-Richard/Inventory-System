package inventory.system.view;

import inventory.system.service.ProductService;
import inventory.system.util.Console;

import java.util.HashMap;
import java.util.Scanner;

public class StockMenu implements Menu
{
    private final Scanner input = new Scanner(System.in);
    private final HashMap<String, Runnable> optionsMap = new HashMap<>();

    {
        optionsMap.put("1", this::handleAddStock);
        optionsMap.put("2", this::handleRemoveStock);
        optionsMap.put("0", () -> System.out.println("\nLeaving the stock menu..."));
    }

    private void showHeader()
    {
        System.out.println("\n╔════════════════════════╗");
        System.out.println("║     Stock Operation    ║");
        System.out.println("╚════════════════════════╝\n");
    }

    private void showOptions()
    {
        System.out.println("[1] Add stock");
        System.out.println("[2] Remove stock");
        System.out.println("[0] Back");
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

    private void handleAddStock()
    {
        try {
            String productName = Console.read("Product name", str -> str, str -> !str.isBlank(), "Product name cannot be empty");
            int quantity = Console.read("Quantity to add", Integer::parseInt, quant -> quant > 0, "The quantity to add must be greater than 0");

            ProductService.addStock(productName, quantity);
            System.out.println("Stock added successfully!");
        }
        catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private void handleRemoveStock()
    {
        try {
            String productName = Console.read("Product name", str -> str, str -> !str.isBlank(), "Product name cannot be empty");
            int quantityToRemove = Console.read("Quantity to remove", Integer::parseInt, quant -> quant > 0, "The quantity to remove must be greater than 0");

            ProductService.removeStock(productName, quantityToRemove);
            System.out.println("Stock removed successfully!");
        }
        catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
