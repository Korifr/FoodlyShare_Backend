package fr.foodlyshare.foodlyshare.contract.apiInterface;

import fr.foodlyshare.foodlyshare.dto.category.CreateCategoryDTO;
import fr.foodlyshare.foodlyshare.dto.category.UpdateCategoryDTO;
import fr.foodlyshare.foodlyshare.dto.recipe.UpdateRecipeDTO;
import fr.foodlyshare.foodlyshare.model.Category;
import fr.foodlyshare.foodlyshare.model.Recipe;

import java.util.List;
import java.util.Optional;

/**
 * The interface Category service.
 */
public interface ICategoryService {


    Category createCategory(CreateCategoryDTO createCategoryDTO);

    List<Category> getAllCategories();

    Optional<Category> getCategoryById(Long id);

    Optional<Category> getCategoryByName(String name);

    Category updateCategory(Long id, UpdateCategoryDTO updateCategoryDTO);

    Optional<Category> deleteCategory(Long id);
}
