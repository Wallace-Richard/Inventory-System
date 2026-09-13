package inventory.system.view;

import inventory.system.service.CategoryService;

import java.util.HashMap;
import java.util.Scanner;

public class CategoryMenu implements Menu
{
    private final Scanner input = new Scanner(System.in);
    private final HashMap<String, Runnable> optionsMap = new HashMap<>();

    {
        optionsMap.put("1", CategoryService::registerCategory);
        optionsMap.put("2", CategoryService::showAllCategories);
        optionsMap.put("0", () -> System.out.println("\nLeaving the category menu..."));
    }

    private void showHeader()
    {
       System.out.println("\n╔═════════════════════════╗");
        System.out.println("║   Category Management   ║");
        System.out.println("╚═════════════════════════╝\n");
    }

    private void showOptions()
    {
        System.out.println("[1] Register category");
        System.out.println("[2] List category");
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
