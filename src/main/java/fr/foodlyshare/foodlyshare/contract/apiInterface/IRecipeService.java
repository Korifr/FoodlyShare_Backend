package fr.foodlyshare.foodlyshare.contract.apiInterface;

import fr.foodlyshare.foodlyshare.dto.recipe.CreateRecipeDTO;
import fr.foodlyshare.foodlyshare.dto.recipe.UpdateRecipeDTO;
import fr.foodlyshare.foodlyshare.model.Recipe;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

/**
 * The type Recipe service.
 */
public interface IRecipeService {

    /**
     * Create recipe recipe dto.
     *
     * @param createRecipeDTO the recipe dto
     * @return the recipe dto
     */
    Recipe createRecipe(CreateRecipeDTO createRecipeDTO, List<MultipartFile> mediaFiles);

    /**
     * Gets all recipes.
     *
     * @return the all recipes
     */
    List<Recipe> getAllRecipes();

    /**
     * Gets recipe by id.
     *
     * @param id the id
     * @return the recipe by id
     */
    Optional<Recipe> getRecipeById(Long id);

    /**
     * Gets recipe by name.
     *
     * @param name the name
     * @return the recipe by name
     */
    List<Recipe> getRecipeByName(String name);

    /**
     * Gets recipe by user id.
     *
     * @param userId the user id
     * @return the recipe by user id
     */
    List<Recipe> getRecipeByUserId(Long userId);

    /**
     * Gets recipe by category id.
     *
     * @param categoryId the category id
     * @return the recipe by category id
     */
    List<Recipe> getRecipeByCategoryId(Long categoryId);

    /**
     * Gets recipe by ingredient id.
     *
     * @param ingredientId the ingredient id
     * @return the recipe by ingredient id
     */
    List<Recipe> getRecipeByIngredientId(Long ingredientId);

    /**
     * Gets recipe by country id.
     *
     * @param countryId the country id
     * @return the recipe by country id
     */
    List<Recipe> getRecipeByCountryId(Long countryId);

    /**
     * Gets recipe by tag id.
     *
     * @param tagId the tag id
     * @return the recipe by tag id
     */
    List<Recipe> getRecipeByTagId(List<Long> tagId);

    /**
     * Update recipe recipe dto.
     *
     * @param id              the id
     * @param updateRecipeDTO the recipe dto
     * @return the recipe dto
     */
    Recipe updateRecipe(Long id, UpdateRecipeDTO updateRecipeDTO);


    /**
     * Delete recipe.
     *
     * @param id the id
     * @return the optional
     */
    Optional<Recipe> deleteRecipe(Long id);
}
