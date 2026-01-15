package fr.foodlyshare.foodlyshare.dto.recipe;

import fr.foodlyshare.foodlyshare.dto.mediaRecipe.MediaRecipeResponseDTO;
import fr.foodlyshare.foodlyshare.dto.step.StepResponseDTO;
import fr.foodlyshare.foodlyshare.dto.user.UserResponseDTO;
import fr.foodlyshare.foodlyshare.model.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public record RecipeResponseDTO(

    Long id,
    UserResponseDTO user,
    String name,
    String description,
    int quantityPortion,
    int preparationTime,
    int cookingTime,
    LocalDateTime createdAt,
    Set<String> categories,
    Set<String> ingredients,
    String country,
    BigDecimal averageRating,
    boolean isActive,
    int ratingCount,
    Set<String> tags,
    List<MediaRecipeResponseDTO> mediaRecipes,
    List<StepResponseDTO> steps

) {
    public static RecipeResponseDTO fromRecipe(Recipe recipe) {
        List<Rating> ratings = recipe.getRating();

        int ratingCount = ratings != null ? ratings.size() : 0;

        BigDecimal averageRating = BigDecimal.ZERO;
        if (ratingCount > 0) {
            double avg = ratings.stream()
                .mapToInt(Rating::getRate)
                .average()
                .orElse(0.0);
            averageRating = BigDecimal.valueOf(avg).setScale(1, BigDecimal.ROUND_HALF_UP);
        }
        return new RecipeResponseDTO(
            recipe.getId(),
            UserResponseDTO.fromUser(recipe.getUser()),
            recipe.getName(),
            recipe.getDescription(),
            recipe.getQuantityPortion(),
            recipe.getPreparationTime(),
            recipe.getCookingTime(),
            recipe.getCreatedAt(),
            recipe.getCategories().stream().map(Category::getName).collect(Collectors.toSet()),
            recipe.getIngredients().stream().map(Ingredient::getName).collect(Collectors.toSet()),
            recipe.getCountries().stream().map(Country::getName).findFirst().orElse(""),
            averageRating,
            recipe.getIsActive(),
            ratingCount,
            recipe.getTags().stream().map(Tag::getName).collect(Collectors.toSet()),
            recipe.getMediaRecipe().stream().map(media -> new MediaRecipeResponseDTO(media.getId(), media.getName(), media.getDescription(), media.getMediaPath(), media.getCloudPath(), recipe.getName())).collect(Collectors.toList()),
            recipe.getStep().stream().map(step -> new StepResponseDTO(step.getId(), step.getName(), step.getDescription(), recipe.getName())).collect(Collectors.toList())
        );
    }
}
