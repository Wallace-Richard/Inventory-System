package inventory.system.repository;

import inventory.system.model.Category;
import inventory.system.model.Product;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Properties;
import java.util.stream.Stream;

public class ProductRepository
{
    public static void saveProduct(Product product)
    {
        Properties props = new Properties();

        try (FileOutputStream out = new FileOutputStream("data/products/" + product.getId() + " - " + product.getName() + ".properties")) {
            props.setProperty("id", product.getId());
            props.setProperty("name", product.getName());
            props.setProperty("price", String.valueOf(product.getPrice()));
            props.setProperty("quantity", String.valueOf(product.getQuantity()));
            props.setProperty("category", product.getCategory().name());

            props.store(out, "CREATED IN:");
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static Product loadProduct(String productName)
    {
        Properties props = new Properties();

        Optional<String> fileName = findFileName(productName.replaceAll("^\\d+\\s*-\\s*", "").replaceFirst("\\.properties$", ""));

        try (FileInputStream in = new FileInputStream("data/products/" + fileName.get())) {
            props.load(in);

            String id = props.getProperty("id");
            String name = props.getProperty("name");
            BigDecimal price = new BigDecimal(props.getProperty("price"));
            Integer quantity = Integer.parseInt(props.getProperty("quantity"));
            String categoryName = props.getProperty("category");

            Category category = CategoryRepository.loadCategory(categoryName);

            return new Product(id, name, price, category, quantity);
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static Optional<String> findFileName(String productName)
    {
        try (Stream<Path> fileNameStream = Files.list(Paths.get("data/products"))) {
            return fileNameStream.map(file -> file.getFileName().toString()).filter(file -> {
                String onlyNameProduct = file.replaceAll("^\\d+\\s*-\\s*", "").replaceFirst("\\.properties$", "");
                return onlyNameProduct.trim().equalsIgnoreCase(productName.trim());
            }).findFirst();
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static List<Product> findProductByCategory(String categoryName)
    {
        List<Product> productsByCategory = new ArrayList<>();

        try (Stream<Path> fileNameStream = Files.list(Paths.get("data/products"))) {

            List<String> allFile = fileNameStream.map(file -> file.getFileName().toString()).toList();

            for (String file : allFile) {
                Properties props = new Properties();

                try (FileInputStream in = new FileInputStream("data/products/" + file)) {
                    props.load(in);
                    if (props.getProperty("category").equalsIgnoreCase(categoryName)) {
                        productsByCategory.add(loadProduct(props.getProperty("name")));
                    }
                }
                catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
            return productsByCategory;
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void updateProduct(Product product, String oldProductName)
    {
        Properties props = new Properties();
        Path oldPath = Paths.get("data/products/" + findFileName(oldProductName).get());
        Path newPath = Paths.get("data/products/" + product.getId() + " - " + product.getName() + ".properties");

        try {
            Files.move(oldPath, newPath, StandardCopyOption.REPLACE_EXISTING);

            try (FileOutputStream out = new FileOutputStream(String.valueOf(newPath))) {
                props.setProperty("id", product.getId());
                props.setProperty("name", product.getName());
                props.setProperty("price", String.valueOf(product.getPrice()));
                props.setProperty("quantity", String.valueOf(product.getQuantity()));
                props.setProperty("category", product.getCategory().name());

                props.store(out, "UPDATED IN:");
            }
        }
        catch (Exception e) {
            throw new RuntimeException("ERROR: updating product file: " + oldProductName, e);
        }
    }

    public static void deleteProduct(String productName)
    {
        String productFileName = findFileName(productName).get();

        try{
            Files.delete(Path.of("data/products/" + productFileName));
        }catch (Exception e) {
            throw new RuntimeException("ERROR: delete product file: " + productFileName, e);
        }
    }

    public static List<Product> listAllProducts()
    {
        List<Product> allProducts = new ArrayList<>();

        try (Stream<Path> fileNameStream = Files.list(Paths.get("data/products"))) {

            List<String> allFileProduct = fileNameStream.map(file -> file.getFileName().toString()).toList();

            for (String fileName : allFileProduct) {
                Product product = loadProduct(fileName);
                allProducts.add(product);
            }

            return allProducts;
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
