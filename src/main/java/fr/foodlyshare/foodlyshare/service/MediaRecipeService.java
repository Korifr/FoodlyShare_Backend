package fr.foodlyshare.foodlyshare.service;

import fr.foodlyshare.foodlyshare.contract.apiInterface.IMediaRecipeService;
import fr.foodlyshare.foodlyshare.dto.mediaRecipe.CreateMediaRecipeDTO;
import fr.foodlyshare.foodlyshare.dto.mediaRecipe.UpdateMediaRecipeDTO;
import fr.foodlyshare.foodlyshare.exception.category.CategoryNotFoundException;
import fr.foodlyshare.foodlyshare.exception.mediaRecipe.MediaRecipeNotFoundException;
import fr.foodlyshare.foodlyshare.exception.mediaRecipe.MediaRecipeValidationException;
import fr.foodlyshare.foodlyshare.exception.recipe.RecipeNotFoundException;
import fr.foodlyshare.foodlyshare.exception.step.StepNotFoundException;
import fr.foodlyshare.foodlyshare.model.MediaRecipe;
import fr.foodlyshare.foodlyshare.model.Recipe;
import fr.foodlyshare.foodlyshare.model.Step;
import fr.foodlyshare.foodlyshare.repository.MediaRecipeRepository;
import fr.foodlyshare.foodlyshare.repository.RecipeRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MediaRecipeService implements IMediaRecipeService {

    private final RecipeRepository recipeRepository;
    private final MediaRecipeRepository mediaRecipeRepository;

    public MediaRecipeService(RecipeRepository recipeRepository, MediaRecipeRepository mediaRecipeRepository) {
        this.recipeRepository = recipeRepository;
        this.mediaRecipeRepository = mediaRecipeRepository;
    }

    @Override
    public MediaRecipe createMediaRecipe(Long recipeId, CreateMediaRecipeDTO createMediaRecipeDTO) {
        Recipe existingRecipe = recipeRepository.findById(recipeId).orElseThrow(() -> new RecipeNotFoundException("Recipe not found"));

        MediaRecipe mediaRecipe = new MediaRecipe()
            .setName(createMediaRecipeDTO.name())
            .setDescription(createMediaRecipeDTO.description())
            .setMediaPath(createMediaRecipeDTO.mediaPath())
            .setCloudPath(createMediaRecipeDTO.cloudPath())
            .setRecipe(recipeRepository.findById(recipeId).orElseThrow(() -> new CategoryNotFoundException("Recipe not found")));

        return mediaRecipeRepository.save(mediaRecipe);
    } //OK

    @Override
    public MediaRecipe updateMediaRecipe(Long id, Long recipeId, UpdateMediaRecipeDTO updateMediaRecipeDTO) {

        MediaRecipe existingMediaRecipe = mediaRecipeRepository.findById(id).orElseThrow(() -> new MediaRecipeNotFoundException("MediaRecipe not found"));

        Recipe existingRecipe = recipeRepository.findById(recipeId).orElseThrow(() -> new RecipeNotFoundException("Recipe not found"));

        if (!existingMediaRecipe.getRecipe().getId().equals(existingRecipe.getId())) throw new MediaRecipeValidationException("MediaRecipe not found, recipe not found");

        if (updateMediaRecipeDTO.name() != null && !updateMediaRecipeDTO.name().equals(existingMediaRecipe.getName())) existingMediaRecipe.setName(updateMediaRecipeDTO.name() != null ? updateMediaRecipeDTO.name() : existingMediaRecipe.getName());

        if (updateMediaRecipeDTO.description() != null && !updateMediaRecipeDTO.description().equals(existingMediaRecipe.getDescription())) existingMediaRecipe.setDescription(updateMediaRecipeDTO.description() != null ? updateMediaRecipeDTO.description() : existingMediaRecipe.getDescription());

        if (updateMediaRecipeDTO.mediaPath() != null && !updateMediaRecipeDTO.mediaPath().equals(existingMediaRecipe.getMediaPath())) existingMediaRecipe.setMediaPath(updateMediaRecipeDTO.mediaPath() != null ? updateMediaRecipeDTO.mediaPath() : existingMediaRecipe.getMediaPath());

        return mediaRecipeRepository.save(existingMediaRecipe);
    } //OK

    @Override
    public List<MediaRecipe> getAllMediaRecipes() {
        return mediaRecipeRepository.findAll();
    } //OK


    @Override
    public Optional<MediaRecipe> getMediaRecipeById(Long id) {

        return mediaRecipeRepository.findById(id);
    } //OK


    public MediaRecipe findMediaRecipeById(Long id) {
        return getMediaRecipeById(id)
            .orElseThrow(() -> new MediaRecipeNotFoundException("MediaRecipe non trouvé avec l'ID : " + id));
    } //OK


    @Override
    public List<MediaRecipe> getMediaRecipeByName(String name) {
        return mediaRecipeRepository.findByName(name);
    }


    public List<MediaRecipe> findMediaRecipeByName(String name) {
        List<MediaRecipe> mediaRecipes = getMediaRecipeByName(name);

        if (mediaRecipes.isEmpty()) {
            throw new MediaRecipeNotFoundException("Aucun média trouvé pour le nom : " + name);
        }

        return mediaRecipes;
    }

    @Override
    public List<MediaRecipe> getAllMediaRecipesByRecipe(Long recipeId) {
        List<MediaRecipe> mediaRecipes = mediaRecipeRepository.findAllByRecipeId(recipeId);

        if (mediaRecipes.isEmpty()) {
            throw new MediaRecipeNotFoundException("Aucun média trouvé pour la recette : " + recipeId);
        }

        return mediaRecipes;
    }

    @Transactional
    @Override
    public Optional<MediaRecipe> deleteMediaRecipe(Long id) {

        MediaRecipe existingMediaRecipe = mediaRecipeRepository.findById(id)
            .orElseThrow(() -> new MediaRecipeNotFoundException("MediaRecipe not found"));

        mediaRecipeRepository.delete(existingMediaRecipe);

        return Optional.of(existingMediaRecipe);
    } //OK

    @Transactional
    public Optional<MediaRecipe> restoreMediaRecipe(Long id) {

        MediaRecipe existingMediaRecipe = mediaRecipeRepository.findByIdIncludingDeleted(id)
            .orElseThrow(() -> new MediaRecipeNotFoundException("MediaRecipe not found"));

        existingMediaRecipe.setDeleteAt(null);

        return Optional.of(existingMediaRecipe);
    }

}
