package inventory.system.view;

import java.util.HashMap;
import java.util.Scanner;

public class MainMenu implements Menu
{
    private final ProductMenu productMenu = new ProductMenu();
    private final StockMenu stockMenu = new StockMenu();
    private final CategoryMenu categoryMenu = new CategoryMenu();

    private final Scanner input = new Scanner(System.in);
    private final HashMap<String, Runnable> menuMap = new HashMap<>();

    {
        menuMap.put("1", productMenu::runMenu);
        menuMap.put("2", stockMenu::runMenu);
        menuMap.put("3", categoryMenu::runMenu);
        menuMap.put("0", () -> System.out.println("\nLeaving the system..."));
    }

    private void showHeader()
    {
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║               INVENTORY MANAGEMENT - v1.0.0              ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝\n");
    }

    private void showOptions()
    {
        System.out.println("[1] Product management");
        System.out.println("[2] Stock operations");
        System.out.println("[3] Category management");
        System.out.println("[0] Exit");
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
            Runnable action = menuMap.get(option);

            if (action != null) {
                action.run();
            }
            else System.out.println("ERROR: Invalid option!");
        }
        while (!option.equals("0"));
        input.close();
    }
}
