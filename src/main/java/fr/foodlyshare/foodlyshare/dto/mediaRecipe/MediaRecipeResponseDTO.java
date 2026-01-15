package fr.foodlyshare.foodlyshare.dto.mediaRecipe;

import fr.foodlyshare.foodlyshare.model.MediaRecipe;
import fr.foodlyshare.foodlyshare.model.Recipe;

public record MediaRecipeResponseDTO(

    Long id,
    String name,
    String description,
    String mediaPath,
    String cloudPath,
    String recipe
) {
    public static MediaRecipeResponseDTO fromMediaRecipe(MediaRecipe mediaRecipe) {
        return new MediaRecipeResponseDTO(
            mediaRecipe.getId(),
            mediaRecipe.getName(),
            mediaRecipe.getDescription(),
            mediaRecipe.getMediaPath(),
            mediaRecipe.getCloudPath(),
            mediaRecipe.getRecipe().getName()
        );
    }
}
