package fr.foodlyshare.foodlyshare.dto.step;

import fr.foodlyshare.foodlyshare.model.Step;

public record StepResponseDTO(
    Long id,
    String name,
    String description,
    String recipe

) {
    public static StepResponseDTO fromStep(Step step){
        return new StepResponseDTO (
            step.getId(),
            step.getName(),
            step.getDescription(),
            step.getRecipe().getName()
        );
    }
}
