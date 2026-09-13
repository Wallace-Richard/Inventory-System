package inventory.system.util;

import java.util.Scanner;
import java.util.function.Function;
import java.util.function.Predicate;

public class Console
{
    private static final Scanner scanner = new Scanner(System.in);

    private Console()
    {
        throw new UnsupportedOperationException("Utility class - cannot be instantiated");
    }

    public static <T> T read(String label, Function<String, T> parser, Predicate<T> validator, String errorMsg)
    {
        while (true) {
            System.out.print(label);
            System.out.print(" -> ");
            String input = scanner.nextLine();

            if (input.isBlank()) {
                System.out.println("ERROR: " + label + "cannot be empty. Try again.\n");
                continue;
            }
            try {
                T value = parser.apply(input);

                if (validator.test(value)) {
                    return value;
                }
                System.out.println("ERROR: " + errorMsg + "\n");
            }
            catch (Exception e) {
                System.out.println("ERROR: Invalid format. Try again.\n");
            }
        }
    }
}
