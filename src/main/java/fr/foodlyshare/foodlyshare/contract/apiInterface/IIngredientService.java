package fr.foodlyshare.foodlyshare.contract.apiInterface;

import fr.foodlyshare.foodlyshare.dto.ingredient.CreateIngredientDTO;
import fr.foodlyshare.foodlyshare.dto.ingredient.UpdateIngredientDTO;
import fr.foodlyshare.foodlyshare.model.Ingredient;

import java.util.List;
import java.util.Optional;

/**
 * The interface Category service.
 */
public interface IIngredientService {


    Ingredient createIngredient(CreateIngredientDTO createIngredientDTO);

    List<Ingredient> getAllIngredients();

    Optional<Ingredient> getIngredientById(Long id);

    Optional<Ingredient> getIngredientByName(String name);

    Ingredient updateIngredient(Long id, UpdateIngredientDTO updateIngredientDTO);

    Optional<Ingredient> deleteIngredient(Long id);
}
