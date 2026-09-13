package inventory.system.view;

import inventory.system.service.ProductService;

import java.util.HashMap;
import java.util.Scanner;

public class StockMenu implements Menu
{
    private final Scanner input = new Scanner(System.in);
    private final HashMap<String, Runnable> optionsMap = new HashMap<>();

    {
        optionsMap.put("1", ProductService::addStock);
        optionsMap.put("2", ProductService::removeStock);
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
}
