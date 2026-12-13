package inventory.system.service;

import inventory.system.model.Category;
import inventory.system.repository.CategoryRepository;

import java.util.List;

public class CategoryService
{
    public static void registerCategory(String categoryName)
    {
        if (CategoryRepository.findByName(categoryName).isEmpty()){
            Category category = new Category(categoryName);
            CategoryRepository.save(category);
            System.out.println("Category registered successfully!");
        }
        else System.out.println("Category not registered successfully!");
    }

    public static void listAllCategories()
    {
        List<Category> allCategories = CategoryRepository.findAll();
        if (!allCategories.isEmpty()){
            allCategories.forEach(System.out::println);
        }
        else System.out.println("There are no categories");
    }
}
