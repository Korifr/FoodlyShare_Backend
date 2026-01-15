package fr.foodlyshare.foodlyshare.dto.ingredient;

import fr.foodlyshare.foodlyshare.constant.entities.IngredientConstant;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.Set;

public record UpdateIngredientDTO(

    @Size(min = IngredientConstant.NAME_MIN_LENGTH, max = IngredientConstant.NAME_MAX_LENGTH, message = IngredientConstant.NAME_SIZE_MESSAGE)
    @NotBlank(message = IngredientConstant.NAME_NOT_BLANK_MESSAGE)
    String name,

    @Size(max = IngredientConstant.DESCRIPTION_MAX_LENGTH, message = IngredientConstant.DESCRIPTION_SIZE_MESSAGE)
    @NotBlank(message = IngredientConstant.DESCRIPTION_NOT_BLANK_MESSAGE)
    String description,

    Set<Long> measuringUnitId
) {}
