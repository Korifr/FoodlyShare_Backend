package fr.foodlyshare.foodlyshare.dto.recipe;

import fr.foodlyshare.foodlyshare.constant.entities.RecipeConstant;
import fr.foodlyshare.foodlyshare.dto.mediaRecipe.CreateMediaRecipeDTO;
import fr.foodlyshare.foodlyshare.dto.step.CreateStepDTO;
import jakarta.validation.constraints.*;

import java.util.List;
import java.util.Set;

public record CreateRecipeDTO(

    @Size(min = RecipeConstant.TITLE_MIN_LENGTH, max = RecipeConstant.TITLE_MAX_LENGTH, message = RecipeConstant.TITLE_SIZE_MESSAGE)
    @NotBlank(message = RecipeConstant.TITLE_NOT_BLANK_MESSAGE)
    String name,

    @Size(max = RecipeConstant.DESCRIPTION_MAX_LENGTH, message = RecipeConstant.DESCRIPTION_SIZE_MESSAGE)
    @NotBlank(message = RecipeConstant.DESCRIPTION_NOT_BLANK_MESSAGE)
    String description,

    @Min(RecipeConstant.QUANTITY_PORTION_MIN_LENGTH)
    @Max(RecipeConstant.QUANTITY_PORTION_MAX_LENGTH)
    @NotNull(message = RecipeConstant.QUANTITY_PORTION_SIZE_MESSAGE)
    Integer quantityPortion,

    @Min(RecipeConstant.PREPARATION_TIME_MIN_LENGTH)
    @Max(RecipeConstant.PREPARATION_TIME_MAX_LENGTH)
    @NotNull(message = RecipeConstant.PREPARATION_TIME_SIZE_MESSAGE)
    Integer preparationTime,

    @Min(RecipeConstant.COOKING_TIME_MIN_LENGTH)
    @Max(RecipeConstant.COOKING_TIME_MAX_LENGTH)
    @NotNull(message = RecipeConstant.COOKING_TIME_SIZE_MESSAGE)
    Integer cookingTime,

    Long userId,

    Set<Long> categoryId,

    Set<Long> ingredientId,

    Long countryId,

    Set<Long> tagId,

    List<CreateStepDTO> steps,

    List<CreateMediaRecipeDTO> mediaRecipes


    // TODO : Regarder pour le NotBlank
) {}
