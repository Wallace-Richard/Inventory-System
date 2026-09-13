package inventory.system.view;

import inventory.system.service.ProductService;

import java.util.HashMap;
import java.util.Scanner;

public class ProductMenu implements Menu
{
    private final Scanner input = new Scanner(System.in);
    private final HashMap<String, Runnable> optionsMap = new HashMap<>();

    {
        optionsMap.put("1", ProductService::registerProduct);
        optionsMap.put("2", ProductService::searchProduct);
        optionsMap.put("3", ProductService::updateProduct);
        optionsMap.put("4", ProductService::deleteProduct);
        optionsMap.put("5", ProductService::showAllProducts);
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
}
