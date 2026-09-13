package inventory.system.util;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class IdGenerator
{
    private static final String FILE_PATH = "data/id/sequencials_id.properties";

    public static String generateId(String key)
    {
        Properties props = new Properties();

        try (FileInputStream in = new FileInputStream(FILE_PATH)) {
            props.load(in);

            int id = Integer.parseInt(props.getProperty(key)) + 1;

            saveId(key, id);

            return String.valueOf(id);

        }catch (IOException _) {}

        return null;
    }

    private static void saveId(String key, int id)
    {
        Properties props = new Properties();

        try (FileInputStream in = new FileInputStream(FILE_PATH)){
            props.load(in);
        }catch (IOException _){}

        props.setProperty(key, String.valueOf(id));

        try (FileOutputStream out = new FileOutputStream(FILE_PATH)){
            props.store(out, "SAVE ID!");
        }
        catch (IOException _){}
    }
}
