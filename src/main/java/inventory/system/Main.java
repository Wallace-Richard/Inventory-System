package inventory.system;

import inventory.system.util.connection.ConnectionFactory;
import inventory.system.view.MainMenu;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class Main
{
    static void main()
    {
        MainMenu mainMenu = new MainMenu();
        mainMenu.runMenu();

        try (Connection connection = ConnectionFactory.getConnection();
             Statement statement = connection.createStatement();){

        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
