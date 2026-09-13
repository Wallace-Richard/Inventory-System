package inventory.system.service;

import inventory.system.model.Category;
import inventory.system.repository.CategoryRepository;
import inventory.system.util.Console;
import inventory.system.util.IdGenerator;

import java.util.List;

public class CategoryService
{
    public static void registerCategory()
    {
        String categoryName = Console.read("Category", String::toString, str -> CategoryRepository.findFileName(str).isEmpty(), "Category name cannot contain numbers.");
        Category category = new Category(IdGenerator.generateId("category"), categoryName);

        CategoryRepository.saveCategory(category);
        System.out.println("Category registered successfully!");
    }

    public static void showAllCategories()
    {
        List<Category> allCategories = CategoryRepository.listAllCategories();

        allCategories.forEach(System.out::println);
        System.out.println("Category list displayed successfully!");
    }
}
