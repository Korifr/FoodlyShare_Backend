package fr.foodlyshare.foodlyshare.dto.ingredient;

import fr.foodlyshare.foodlyshare.dto.measuringUnit.MeasuringUnitResponseDTO;
import fr.foodlyshare.foodlyshare.model.Ingredient;
import fr.foodlyshare.foodlyshare.model.MeasuringUnit;

import java.util.Set;
import java.util.stream.Collectors;


public record IngredientResponseDTO(
    Long id,
    String name,
    String description,
    Set<MeasuringUnitResponseDTO> measuringUnits
) {    public static IngredientResponseDTO fromIngredient(Ingredient ingredient) {
    return new IngredientResponseDTO(
        ingredient.getId(),
        ingredient.getName(),
        ingredient.getDescription(),
        ingredient.getMeasuringUnits().stream()
            .map(MeasuringUnitResponseDTO::fromMeasuringUnit)
            .collect(Collectors.toSet())
    );
}
}
