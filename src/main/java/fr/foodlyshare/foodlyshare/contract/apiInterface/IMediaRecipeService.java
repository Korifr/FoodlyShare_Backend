package fr.foodlyshare.foodlyshare.contract.apiInterface;

import fr.foodlyshare.foodlyshare.dto.mediaRecipe.CreateMediaRecipeDTO;
import fr.foodlyshare.foodlyshare.dto.mediaRecipe.UpdateMediaRecipeDTO;
import fr.foodlyshare.foodlyshare.model.MediaRecipe;

import java.util.List;
import java.util.Optional;

/**
 * The interface Category service.
 */
public interface IMediaRecipeService {


    MediaRecipe createMediaRecipe(Long recipeId, CreateMediaRecipeDTO createMediaRecipeDTO);

    List<MediaRecipe> getAllMediaRecipes();

    Optional<MediaRecipe> getMediaRecipeById(Long id);

    List<MediaRecipe> getMediaRecipeByName(String name);

    MediaRecipe updateMediaRecipe(Long recipeId, Long id, UpdateMediaRecipeDTO updateMediaRecipeDTO);

    Optional<MediaRecipe> deleteMediaRecipe(Long id);

    List<MediaRecipe> getAllMediaRecipesByRecipe(Long recipeId);
}
