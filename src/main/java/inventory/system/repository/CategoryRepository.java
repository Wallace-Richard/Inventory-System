package inventory.system.repository;

import inventory.system.model.Category;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Properties;
import java.util.stream.Stream;

public class CategoryRepository
{
    public static void saveCategory(Category category)
    {
        Properties props = new Properties();

        try (FileOutputStream out = new FileOutputStream("data/category/" + category.id() + " - " + category.name() + ".properties")) {
            props.setProperty("id", category.id());
            props.setProperty("name", category.name());

            props.store(out, "CREATED IN:");
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static Category loadCategory(String categoryName)
    {
        Properties props = new Properties();

        Optional<String> fileName = findFileName(categoryName.replaceAll("^\\d+\\s*-\\s*", "").replaceFirst("\\.properties$", ""));

        try (FileInputStream in = new FileInputStream("data/category/" + fileName.get())) {
            props.load(in);

            String id = props.getProperty("id");
            String name = props.getProperty("name");

            return new Category(id, name);
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static Optional<String> findFileName(String categoryName)
    {
        try (Stream<Path> fileNameStream = Files.list(Paths.get("data/category"))) {
            return fileNameStream
                    .map(file -> file.getFileName().toString())
                    .filter(file -> {
                        String onlyNameCategory = file.replaceAll("^\\d+\\s*-\\s*", "").replaceFirst("\\.properties$", "");
                        return onlyNameCategory.trim().equalsIgnoreCase(categoryName.trim());
                    })
                    .findFirst();
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public static List<Category> listAllCategories()
    {
        List<Category> allCategories= new ArrayList<>();

        try (Stream<Path> fileNameStream = Files.list(Paths.get("data/category"))) {
            List<String> allFileCategory = fileNameStream.map(file -> file.getFileName().toString()).toList();

            for (String fileName : allFileCategory) {
                Category category = loadCategory(fileName);
                allCategories.add(category);
            }

            return allCategories;
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
